// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassResolver.java

package soot.javaToJimple;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import polyglot.ast.ClassBody;
import polyglot.ast.ClassDecl;
import polyglot.ast.ClassLit;
import polyglot.ast.ConstructorDecl;
import polyglot.ast.Expr;
import polyglot.ast.FieldDecl;
import polyglot.ast.Formal;
import polyglot.ast.Initializer;
import polyglot.ast.LocalClassDecl;
import polyglot.ast.MethodDecl;
import polyglot.ast.New;
import polyglot.ast.Node;
import polyglot.ast.ProcedureDecl;
import polyglot.ast.SourceFile;
import polyglot.ast.TypeNode;
import polyglot.frontend.Source;
import polyglot.types.ClassType;
import polyglot.types.ConstructorInstance;
import polyglot.types.FieldInstance;
import polyglot.types.Flags;
import polyglot.types.LocalInstance;
import polyglot.types.ParsedClassType;
import polyglot.types.Type;
import polyglot.util.IdentityKey;
import polyglot.util.Position;
import soot.BooleanType;
import soot.Modifier;
import soot.RefType;
import soot.Scene;
import soot.SootClass;
import soot.SootField;
import soot.SootMethod;
import soot.VoidType;
import soot.options.Options;
import soot.tagkit.DoubleConstantValueTag;
import soot.tagkit.EnclosingTag;
import soot.tagkit.FloatConstantValueTag;
import soot.tagkit.IntegerConstantValueTag;
import soot.tagkit.LongConstantValueTag;
import soot.tagkit.QualifyingTag;
import soot.tagkit.SourceFileTag;
import soot.tagkit.StringConstantValueTag;
import soot.tagkit.SyntheticTag;

// Referenced classes of package soot.javaToJimple:
//            InnerClassInfo, PolyglotMethodSource, AnonLocalClassInfo, TypeListBuilder, 
//            LocalUsesChecker, AnonClassInitMethodSource, AssertStmtChecker, AssertClassMethodSource, 
//            ClassLiteralChecker, ClassLiteralMethodSource, NestedClassListBuilder, Util, 
//            InitialResolver, AbstractJBBFactory, BiMap

public class ClassResolver
{

    protected void addSourceFileTag(SootClass sc)
    {
        SourceFileTag tag = (SourceFileTag)sc.getTag("SourceFileTag");
        if(tag == null)
        {
            tag = new SourceFileTag();
            sc.addTag(tag);
        }
        String name = Util.getSourceFileOfClass(sc);
        if(InitialResolver.v().classToSourceMap() != null && InitialResolver.v().classToSourceMap().containsKey(name))
            name = (String)InitialResolver.v().classToSourceMap().get(name);
        int slashIndex = name.lastIndexOf('/');
        if(slashIndex != -1)
            name = name.substring(slashIndex + 1);
        tag.setSourceFile(name);
    }

    private void createClassDecl(ClassDecl cDecl)
    {
        if(!cDecl.type().isTopLevel())
        {
            SootClass outerClass = ((RefType)Util.getSootType(cDecl.type().outer())).getSootClass();
            if(InitialResolver.v().getInnerClassInfoMap() == null)
                InitialResolver.v().setInnerClassInfoMap(new HashMap());
            InitialResolver.v().getInnerClassInfoMap().put(sootClass, new InnerClassInfo(outerClass, cDecl.name(), 0));
            sootClass.setOuterClass(outerClass);
        }
        Flags flags = cDecl.flags();
        addModifiers(flags, cDecl);
        if(cDecl.superClass() == null)
        {
            SootClass superClass = Scene.v().getSootClass(Scene.v().getObjectType().toString());
            sootClass.setSuperclass(superClass);
        } else
        {
            sootClass.setSuperclass(((RefType)Util.getSootType(cDecl.superClass().type())).getSootClass());
            if(((ClassType)cDecl.superClass().type()).isNested())
            {
                ClassType superType = (ClassType)cDecl.superClass().type();
                Util.addInnerClassTag(sootClass, sootClass.getName(), ((RefType)Util.getSootType(superType.outer())).toString(), superType.name(), Util.getModifier(superType.flags()));
            }
        }
        TypeNode next;
        for(Iterator interfacesIt = cDecl.interfaces().iterator(); interfacesIt.hasNext(); sootClass.addInterface(((RefType)Util.getSootType(next.type())).getSootClass()))
            next = (TypeNode)interfacesIt.next();

        findReferences(cDecl);
        createClassBody(cDecl.body());
        handleFieldInits();
        if(staticFieldInits != null || staticInitializerBlocks != null)
        {
            SootMethod clinitMethod;
            if(!sootClass.declaresMethod("<clinit>", new ArrayList(), VoidType.v()))
            {
                clinitMethod = Scene.v().makeSootMethod("<clinit>", new ArrayList(), VoidType.v(), 8, new ArrayList());
                sootClass.addMethod(clinitMethod);
                PolyglotMethodSource mSource = new PolyglotMethodSource();
                mSource.setJBB(InitialResolver.v().getJBBFactory().createJimpleBodyBuilder());
                clinitMethod.setSource(mSource);
            } else
            {
                clinitMethod = sootClass.getMethod("<clinit>", new ArrayList(), VoidType.v());
            }
            ((PolyglotMethodSource)clinitMethod.getSource()).setStaticFieldInits(staticFieldInits);
            ((PolyglotMethodSource)clinitMethod.getSource()).setStaticInitializerBlocks(staticInitializerBlocks);
        }
        if(cDecl.type().isLocal())
        {
            AnonLocalClassInfo info = (AnonLocalClassInfo)InitialResolver.v().finalLocalInfo().get(new IdentityKey(cDecl.type()));
            ArrayList finalsList = addFinalLocals(cDecl.body(), info.finalLocalsAvail(), cDecl.type(), info);
            Iterator iterator = sootClass.getMethods().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootMethod meth = (SootMethod)iterator.next();
                if(meth.getName().equals("<init>"))
                    ((PolyglotMethodSource)meth.getSource()).setFinalsList(finalsList);
            } while(true);
            if(!info.inStaticMethod())
            {
                ClassType outerType = cDecl.type().outer();
                addOuterClassThisRefToInit(outerType);
                addOuterClassThisRefField(outerType);
            }
        } else
        if(cDecl.type().isNested() && !cDecl.flags().isStatic())
        {
            ClassType outerType = cDecl.type().outer();
            addOuterClassThisRefToInit(outerType);
            addOuterClassThisRefField(outerType);
        }
        Util.addLnPosTags(sootClass, cDecl.position());
    }

    private void findReferences(Node node)
    {
        TypeListBuilder typeListBuilder = new TypeListBuilder();
        node.visit(typeListBuilder);
        Iterator iterator = typeListBuilder.getList().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Type type = (Type)iterator.next();
            if(!type.isPrimitive() && type.isClass())
            {
                ClassType classType = (ClassType)type;
                soot.Type sootClassType = Util.getSootType(classType);
                references.add(sootClassType);
            }
        } while(true);
    }

    private void createClassBody(ClassBody classBody)
    {
        staticFieldInits = null;
        fieldInits = null;
        initializerBlocks = null;
        staticInitializerBlocks = null;
        Iterator it = classBody.members().iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object next = it.next();
            if(next instanceof MethodDecl)
                createMethodDecl((MethodDecl)next);
            else
            if(next instanceof FieldDecl)
                createFieldDecl((FieldDecl)next);
            else
            if(next instanceof ConstructorDecl)
                createConstructorDecl((ConstructorDecl)next);
            else
            if(next instanceof ClassDecl)
                Util.addInnerClassTag(sootClass, Util.getSootType(((ClassDecl)next).type()).toString(), sootClass.getName(), ((ClassDecl)next).name().toString(), Util.getModifier(((ClassDecl)next).flags()));
            else
            if(next instanceof Initializer)
                createInitializer((Initializer)next);
            else
            if(Options.v().verbose())
                logger.debug((new StringBuilder()).append("Class Body Member not implemented for type ").append(next.getClass().getName()).toString());
        } while(true);
        handleInnerClassTags(classBody);
        handleClassLiteral(classBody);
        handleAssert(classBody);
    }

    private void addOuterClassThisRefField(Type outerType)
    {
        soot.Type outerSootType = Util.getSootType(outerType);
        SootField field = Scene.v().makeSootField("this$0", outerSootType, 18);
        sootClass.addField(field);
        field.addTag(new SyntheticTag());
    }

    private void addOuterClassThisRefToInit(Type outerType)
    {
        soot.Type outerSootType = Util.getSootType(outerType);
        Iterator iterator = sootClass.getMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod meth = (SootMethod)iterator.next();
            if(meth.getName().equals("<init>"))
            {
                List newParams = new ArrayList();
                newParams.add(outerSootType);
                newParams.addAll(meth.getParameterTypes());
                meth.setParameterTypes(newParams);
                meth.addTag(new EnclosingTag());
                if(InitialResolver.v().getHasOuterRefInInit() == null)
                    InitialResolver.v().setHasOuterRefInInit(new ArrayList());
                InitialResolver.v().getHasOuterRefInInit().add(meth.getDeclaringClass().getType());
            }
        } while(true);
    }

    private void addFinals(LocalInstance li, ArrayList finalFields)
    {
        SootField sf = sootClass.getMethods().iterator();
        do
        {
            if(!sf.hasNext())
                break;
            SootMethod meth = (SootMethod)sf.next();
            if(meth.getName().equals("<init>"))
            {
                List newParams = new ArrayList();
                newParams.addAll(meth.getParameterTypes());
                newParams.add(Util.getSootType(li.type()));
                meth.setParameterTypes(newParams);
            }
        } while(true);
        sf = Scene.v().makeSootField((new StringBuilder()).append("val$").append(li.name()).toString(), Util.getSootType(li.type()), 18);
        sootClass.addField(sf);
        finalFields.add(sf);
        sf.addTag(new SyntheticTag());
    }

    private ArrayList addFinalLocals(ClassBody cBody, ArrayList finalLocalsAvail, ClassType nodeKeyType, AnonLocalClassInfo info)
    {
        ArrayList finalFields = new ArrayList();
        LocalUsesChecker luc = new LocalUsesChecker();
        cBody.visit(luc);
        ArrayList localsUsed = new ArrayList();
        Iterator iterator = finalLocalsAvail.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IdentityKey next = (IdentityKey)iterator.next();
            LocalInstance li = (LocalInstance)next.object();
            if(!luc.getLocalDecls().contains(new IdentityKey(li)))
            {
                localsUsed.add(new IdentityKey(li));
                addFinals(li, finalFields);
            }
        } while(true);
        for(Iterator iterator1 = luc.getNews().iterator(); iterator1.hasNext();)
        {
            Node next = (Node)iterator1.next();
            New tempNew = (New)next;
            ClassType tempNewType = (ClassType)tempNew.objectType().type();
            if(InitialResolver.v().finalLocalInfo().containsKey(new IdentityKey(tempNewType)))
            {
                AnonLocalClassInfo lInfo = (AnonLocalClassInfo)InitialResolver.v().finalLocalInfo().get(new IdentityKey(tempNewType));
                Iterator it = lInfo.finalLocalsAvail().iterator();
                while(it.hasNext()) 
                {
                    LocalInstance li2 = (LocalInstance)((IdentityKey)it.next()).object();
                    if(!sootClass.declaresField((new StringBuilder()).append("val$").append(li2.name()).toString(), Util.getSootType(li2.type())) && !luc.getLocalDecls().contains(new IdentityKey(li2)))
                    {
                        addFinals(li2, finalFields);
                        localsUsed.add(new IdentityKey(li2));
                    }
                }
            }
        }

label0:
        for(ClassType superType = (ClassType)nodeKeyType.superType(); !Util.getSootType(superType).equals(Scene.v().getSootClass(Scene.v().getObjectType().toString()).getType()); superType = (ClassType)superType.superType())
        {
            if(!InitialResolver.v().finalLocalInfo().containsKey(new IdentityKey(superType)))
                continue;
            AnonLocalClassInfo lInfo = (AnonLocalClassInfo)InitialResolver.v().finalLocalInfo().get(new IdentityKey(superType));
            Iterator iterator2 = lInfo.finalLocalsAvail().iterator();
            do
            {
                LocalInstance li2;
                do
                {
                    if(!iterator2.hasNext())
                        continue label0;
                    IdentityKey next = (IdentityKey)iterator2.next();
                    li2 = (LocalInstance)next.object();
                } while(sootClass.declaresField((new StringBuilder()).append("val$").append(li2.name()).toString(), Util.getSootType(li2.type())) || luc.getLocalDecls().contains(new IdentityKey(li2)));
                addFinals(li2, finalFields);
                localsUsed.add(new IdentityKey(li2));
            } while(true);
        }

        info.finalLocalsUsed(localsUsed);
        InitialResolver.v().finalLocalInfo().put(new IdentityKey(nodeKeyType), info);
        return finalFields;
    }

    private void createAnonClassDecl(New aNew)
    {
        SootClass outerClass = ((RefType)Util.getSootType(aNew.anonType().outer())).getSootClass();
        if(InitialResolver.v().getInnerClassInfoMap() == null)
            InitialResolver.v().setInnerClassInfoMap(new HashMap());
        InitialResolver.v().getInnerClassInfoMap().put(sootClass, new InnerClassInfo(outerClass, "0", 3));
        sootClass.setOuterClass(outerClass);
        SootClass typeClass = ((RefType)Util.getSootType(aNew.objectType().type())).getSootClass();
        if(((ClassType)aNew.objectType().type()).flags().isInterface())
        {
            sootClass.addInterface(typeClass);
            sootClass.setSuperclass(Scene.v().getSootClass(Scene.v().getObjectType().toString()));
        } else
        {
            sootClass.setSuperclass(typeClass);
            if(((ClassType)aNew.objectType().type()).isNested())
            {
                ClassType superType = (ClassType)aNew.objectType().type();
                Util.addInnerClassTag(sootClass, typeClass.getName(), ((RefType)Util.getSootType(superType.outer())).toString(), superType.name(), Util.getModifier(superType.flags()));
            }
        }
        ArrayList params = new ArrayList();
        SootMethod method;
        if(((ClassType)aNew.objectType().type()).flags().isInterface())
        {
            method = Scene.v().makeSootMethod("<init>", params, VoidType.v());
        } else
        {
            if(!aNew.arguments().isEmpty())
            {
                ConstructorInstance ci = InitialResolver.v().getConstructorForAnon(aNew);
                Type pType;
                for(Iterator aIt = ci.formalTypes().iterator(); aIt.hasNext(); params.add(Util.getSootType(pType)))
                    pType = (Type)aIt.next();

            }
            method = Scene.v().makeSootMethod("<init>", params, VoidType.v());
        }
        AnonClassInitMethodSource src = new AnonClassInitMethodSource();
        method.setSource(src);
        sootClass.addMethod(method);
        AnonLocalClassInfo info = (AnonLocalClassInfo)InitialResolver.v().finalLocalInfo().get(new IdentityKey(aNew.anonType()));
        if(aNew.qualifier() != null)
        {
            addQualifierRefToInit(aNew.qualifier().type());
            src.hasQualifier(true);
        }
        if(info != null)
        {
            src.inStaticMethod(info.inStaticMethod());
            if(!info.inStaticMethod() && !InitialResolver.v().isAnonInCCall(aNew.anonType()))
            {
                addOuterClassThisRefToInit(aNew.anonType().outer());
                addOuterClassThisRefField(aNew.anonType().outer());
                src.thisOuterType(Util.getSootType(aNew.anonType().outer()));
                src.hasOuterRef(true);
            }
        }
        src.polyglotType((ClassType)aNew.anonType().superType());
        src.anonType(aNew.anonType());
        if(info != null)
            src.setFinalsList(addFinalLocals(aNew.body(), info.finalLocalsAvail(), aNew.anonType(), info));
        src.outerClassType(Util.getSootType(aNew.anonType().outer()));
        if(((ClassType)aNew.objectType().type()).isNested())
        {
            src.superOuterType(Util.getSootType(((ClassType)aNew.objectType().type()).outer()));
            src.isSubType(Util.isSubType(aNew.anonType().outer(), ((ClassType)aNew.objectType().type()).outer()));
        }
        Util.addLnPosTags(sootClass, aNew.position().line(), aNew.body().position().endLine(), aNew.position().column(), aNew.body().position().endColumn());
    }

    public int getModifiers(Flags flags)
    {
        return Util.getModifier(flags);
    }

    private void addModifiers(Flags flags, ClassDecl cDecl)
    {
        int modifiers = 0;
        if(cDecl.type().isNested())
        {
            if(flags.isPublic() || flags.isProtected() || flags.isPrivate())
                modifiers = 1;
            if(flags.isInterface())
                modifiers |= 0x200;
            if(flags.isAbstract())
                modifiers |= 0x400;
            if(cDecl.type().outer().flags().isInterface())
                modifiers |= 1;
        } else
        {
            modifiers = getModifiers(flags);
        }
        sootClass.setModifiers(modifiers);
    }

    private SootClass getSpecialInterfaceAnonClass(SootClass addToClass)
    {
        if(InitialResolver.v().specialAnonMap() != null && InitialResolver.v().specialAnonMap().containsKey(addToClass))
            return (SootClass)InitialResolver.v().specialAnonMap().get(addToClass);
        String specialClassName = (new StringBuilder()).append(addToClass.getName()).append("$").append(InitialResolver.v().getNextAnonNum()).toString();
        SootClass specialClass = new SootClass(specialClassName);
        Scene.v().addClass(specialClass);
        specialClass.setApplicationClass();
        specialClass.addTag(new SyntheticTag());
        specialClass.setSuperclass(Scene.v().getSootClass(Scene.v().getObjectType().toString()));
        Util.addInnerClassTag(addToClass, specialClass.getName(), addToClass.getName(), null, 8);
        Util.addInnerClassTag(specialClass, specialClass.getName(), addToClass.getName(), null, 8);
        InitialResolver.v().addNameToAST(specialClassName);
        references.add(RefType.v(specialClassName));
        if(InitialResolver.v().specialAnonMap() == null)
            InitialResolver.v().setSpecialAnonMap(new HashMap());
        InitialResolver.v().specialAnonMap().put(addToClass, specialClass);
        return specialClass;
    }

    private void handleAssert(ClassBody cBody)
    {
        AssertStmtChecker asc = new AssertStmtChecker();
        cBody.visit(asc);
        if(!asc.isHasAssert())
            return;
        String fieldName = "$assertionsDisabled";
        soot.Type fieldType = BooleanType.v();
        if(!sootClass.declaresField(fieldName, fieldType))
        {
            SootField assertionsDisabledField = Scene.v().makeSootField(fieldName, fieldType, 24);
            sootClass.addField(assertionsDisabledField);
            assertionsDisabledField.addTag(new SyntheticTag());
        }
        SootClass addToClass;
        for(addToClass = sootClass; InitialResolver.v().getInnerClassInfoMap() != null && InitialResolver.v().getInnerClassInfoMap().containsKey(addToClass); addToClass = ((InnerClassInfo)InitialResolver.v().getInnerClassInfoMap().get(addToClass)).getOuterClass());
        fieldName = (new StringBuilder()).append("class$").append(addToClass.getName().replaceAll(".", "$")).toString();
        if(InitialResolver.v().getInterfacesList() != null && InitialResolver.v().getInterfacesList().contains(addToClass.getName()))
            addToClass = getSpecialInterfaceAnonClass(addToClass);
        fieldType = RefType.v("java.lang.Class");
        if(!addToClass.declaresField(fieldName, fieldType))
        {
            SootField classField = Scene.v().makeSootField(fieldName, fieldType, 8);
            addToClass.addField(classField);
            classField.addTag(new SyntheticTag());
        }
        String methodName = "class$";
        soot.Type methodRetType = RefType.v("java.lang.Class");
        ArrayList paramTypes = new ArrayList();
        paramTypes.add(RefType.v("java.lang.String"));
        SootMethod sootMethod = Scene.v().makeSootMethod(methodName, paramTypes, methodRetType, 8);
        AssertClassMethodSource assertMSrc = new AssertClassMethodSource();
        sootMethod.setSource(assertMSrc);
        if(!addToClass.declaresMethod(methodName, paramTypes, methodRetType))
        {
            addToClass.addMethod(sootMethod);
            sootMethod.addTag(new SyntheticTag());
        }
        methodName = "<clinit>";
        methodRetType = VoidType.v();
        paramTypes = new ArrayList();
        sootMethod = Scene.v().makeSootMethod(methodName, paramTypes, methodRetType, 8);
        PolyglotMethodSource mSrc = new PolyglotMethodSource();
        mSrc.setJBB(InitialResolver.v().getJBBFactory().createJimpleBodyBuilder());
        mSrc.hasAssert(true);
        sootMethod.setSource(mSrc);
        if(!sootClass.declaresMethod(methodName, paramTypes, methodRetType))
            sootClass.addMethod(sootMethod);
        else
            ((PolyglotMethodSource)sootClass.getMethod(methodName, paramTypes, methodRetType).getSource()).hasAssert(true);
    }

    private void createConstructorDecl(ConstructorDecl constructor)
    {
        String name = "<init>";
        ArrayList parameters = createParameters(constructor);
        ArrayList exceptions = createExceptions(constructor);
        SootMethod sootMethod = createSootConstructor(name, constructor.flags(), parameters, exceptions);
        finishProcedure(constructor, sootMethod);
    }

    private void createMethodDecl(MethodDecl method)
    {
        String name = createName(method);
        ArrayList parameters = createParameters(method);
        ArrayList exceptions = createExceptions(method);
        SootMethod sootMethod = createSootMethod(name, method.flags(), method.returnType().type(), parameters, exceptions);
        finishProcedure(method, sootMethod);
    }

    private void finishProcedure(ProcedureDecl procedure, SootMethod sootMethod)
    {
        addProcedureToClass(sootMethod);
        if(procedure.position() != null)
            Util.addLnPosTags(sootMethod, procedure.position());
        PolyglotMethodSource mSrc = new PolyglotMethodSource(procedure.body(), procedure.formals());
        mSrc.setJBB(InitialResolver.v().getJBBFactory().createJimpleBodyBuilder());
        sootMethod.setSource(mSrc);
    }

    private void handleFieldInits()
    {
        if(fieldInits != null || initializerBlocks != null)
        {
            Iterator iterator = sootClass.getMethods().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootMethod next = (SootMethod)iterator.next();
                if(next.getName().equals("<init>"))
                {
                    PolyglotMethodSource src = (PolyglotMethodSource)next.getSource();
                    src.setInitializerBlocks(initializerBlocks);
                    src.setFieldInits(fieldInits);
                }
            } while(true);
        }
    }

    private void handleClassLiteral(ClassBody cBody)
    {
        ClassLiteralChecker classLitChecker = new ClassLiteralChecker();
        cBody.visit(classLitChecker);
        ArrayList classLitList = classLitChecker.getList();
        if(!classLitList.isEmpty())
        {
            SootClass addToClass = sootClass;
            if(addToClass.isInterface())
                addToClass = getSpecialInterfaceAnonClass(addToClass);
            String methodName = "class$";
            soot.Type methodRetType = RefType.v("java.lang.Class");
            ArrayList paramTypes = new ArrayList();
            paramTypes.add(RefType.v("java.lang.String"));
            SootMethod sootMethod = Scene.v().makeSootMethod(methodName, paramTypes, methodRetType, 8);
            ClassLiteralMethodSource mSrc = new ClassLiteralMethodSource();
            sootMethod.setSource(mSrc);
            if(!addToClass.declaresMethod(methodName, paramTypes, methodRetType))
            {
                addToClass.addMethod(sootMethod);
                sootMethod.addTag(new SyntheticTag());
            }
            Iterator classLitIt = classLitList.iterator();
            do
            {
                if(!classLitIt.hasNext())
                    break;
                ClassLit classLit = (ClassLit)classLitIt.next();
                String fieldName = Util.getFieldNameForClassLit(classLit.typeNode().type());
                soot.Type fieldType = RefType.v("java.lang.Class");
                SootField sootField = Scene.v().makeSootField(fieldName, fieldType, 8);
                if(!addToClass.declaresField(fieldName, fieldType))
                {
                    addToClass.addField(sootField);
                    sootField.addTag(new SyntheticTag());
                }
            } while(true);
        }
    }

    protected void createSource(SourceFile source)
    {
        SourceFileTag t = (SourceFileTag)sootClass.getTag("SourceFileTag");
        if(t != null)
        {
            t.setAbsolutePath(source.source().path());
        } else
        {
            t = new SourceFileTag();
            t.setAbsolutePath(source.source().path());
            sootClass.addTag(t);
        }
        String simpleName = sootClass.getName();
        boolean found = false;
        Iterator declsIt = source.decls().iterator();
        do
        {
            if(!declsIt.hasNext())
                break;
            Object next = declsIt.next();
            if(next instanceof ClassDecl)
            {
                ClassType nextType = ((ClassDecl)next).type();
                if(Util.getSootType(nextType).equals(sootClass.getType()))
                {
                    createClassDecl((ClassDecl)next);
                    found = true;
                }
            }
        } while(true);
        if(!found)
        {
            NestedClassListBuilder nestedClassBuilder = new NestedClassListBuilder();
            source.visit(nestedClassBuilder);
            Iterator nestedDeclsIt = nestedClassBuilder.getClassDeclsList().iterator();
            do
            {
                if(!nestedDeclsIt.hasNext() || found)
                    break;
                ClassDecl nextDecl = (ClassDecl)nestedDeclsIt.next();
                ClassType type = nextDecl.type();
                if(type.isLocal() && !type.isAnonymous())
                {
                    if(InitialResolver.v().getLocalClassMap().containsVal(simpleName))
                    {
                        createClassDecl(((LocalClassDecl)InitialResolver.v().getLocalClassMap().getKey(simpleName)).decl());
                        found = true;
                    }
                } else
                if(Util.getSootType(type).equals(sootClass.getType()))
                {
                    createClassDecl(nextDecl);
                    found = true;
                }
            } while(true);
            if(!found && InitialResolver.v().getAnonClassMap() != null && InitialResolver.v().getAnonClassMap().containsVal(simpleName))
            {
                New aNew = (New)InitialResolver.v().getAnonClassMap().getKey(simpleName);
                if(aNew == null)
                    throw new RuntimeException((new StringBuilder()).append("Could resolve class: ").append(simpleName).toString());
                createAnonClassDecl(aNew);
                findReferences(aNew.body());
                createClassBody(aNew.body());
                handleFieldInits();
            }
        }
    }

    private void handleInnerClassTags(ClassBody classBody)
    {
        if(InitialResolver.v().getInnerClassInfoMap() != null && InitialResolver.v().getInnerClassInfoMap().containsKey(sootClass))
        {
            InnerClassInfo tag = (InnerClassInfo)InitialResolver.v().getInnerClassInfoMap().get(sootClass);
            Util.addInnerClassTag(sootClass, sootClass.getName(), tag.getInnerType() != 3 ? tag.getOuterClass().getName() : null, tag.getInnerType() != 3 ? tag.getSimpleName() : null, Modifier.isInterface(tag.getOuterClass().getModifiers()) ? 9 : sootClass.getModifiers());
            InnerClassInfo tag2;
            for(SootClass outerClass = tag.getOuterClass(); InitialResolver.v().getInnerClassInfoMap().containsKey(outerClass); outerClass = tag2.getOuterClass())
            {
                tag2 = (InnerClassInfo)InitialResolver.v().getInnerClassInfoMap().get(outerClass);
                Util.addInnerClassTag(sootClass, outerClass.getName(), tag2.getInnerType() != 3 ? tag2.getOuterClass().getName() : null, tag2.getInnerType() != 3 ? tag2.getSimpleName() : null, tag2.getInnerType() != 3 || !Modifier.isInterface(tag2.getOuterClass().getModifiers()) ? outerClass.getModifiers() : 9);
            }

        }
    }

    private void addQualifierRefToInit(Type type)
    {
        soot.Type sootType = Util.getSootType(type);
        Iterator iterator = sootClass.getMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod meth = (SootMethod)iterator.next();
            if(meth.getName().equals("<init>"))
            {
                List newParams = new ArrayList();
                newParams.add(sootType);
                newParams.addAll(meth.getParameterTypes());
                meth.setParameterTypes(newParams);
                meth.addTag(new QualifyingTag());
            }
        } while(true);
    }

    private void addProcedureToClass(SootMethod method)
    {
        sootClass.addMethod(method);
    }

    private void addConstValTag(FieldDecl field, SootField sootField)
    {
        if(field.fieldInstance().constantValue() instanceof Integer)
            sootField.addTag(new IntegerConstantValueTag(((Integer)field.fieldInstance().constantValue()).intValue()));
        else
        if(field.fieldInstance().constantValue() instanceof Character)
            sootField.addTag(new IntegerConstantValueTag(((Character)field.fieldInstance().constantValue()).charValue()));
        else
        if(field.fieldInstance().constantValue() instanceof Short)
            sootField.addTag(new IntegerConstantValueTag(((Short)field.fieldInstance().constantValue()).shortValue()));
        else
        if(field.fieldInstance().constantValue() instanceof Byte)
            sootField.addTag(new IntegerConstantValueTag(((Byte)field.fieldInstance().constantValue()).byteValue()));
        else
        if(field.fieldInstance().constantValue() instanceof Boolean)
        {
            boolean b = ((Boolean)field.fieldInstance().constantValue()).booleanValue();
            sootField.addTag(new IntegerConstantValueTag(b ? 1 : 0));
        } else
        if(field.fieldInstance().constantValue() instanceof Long)
            sootField.addTag(new LongConstantValueTag(((Long)field.fieldInstance().constantValue()).longValue()));
        else
        if(field.fieldInstance().constantValue() instanceof Double)
        {
            sootField.addTag(new DoubleConstantValueTag((long)((Double)field.fieldInstance().constantValue()).doubleValue()));
            DoubleConstantValueTag doubleconstantvaluetag = (DoubleConstantValueTag)sootField.getTag("DoubleConstantValueTag");
        } else
        if(field.fieldInstance().constantValue() instanceof Float)
            sootField.addTag(new FloatConstantValueTag(((Float)field.fieldInstance().constantValue()).floatValue()));
        else
        if(field.fieldInstance().constantValue() instanceof String)
            sootField.addTag(new StringConstantValueTag((String)field.fieldInstance().constantValue()));
        else
            throw new RuntimeException((new StringBuilder()).append("Expecting static final field to have a constant value! For field: ").append(field).append(" of type: ").append(field.fieldInstance().constantValue().getClass()).toString());
    }

    private void createFieldDecl(FieldDecl field)
    {
        int modifiers = Util.getModifier(field.fieldInstance().flags());
        String name = field.fieldInstance().name();
        soot.Type sootType = Util.getSootType(field.fieldInstance().type());
        SootField sootField = Scene.v().makeSootField(name, sootType, modifiers);
        sootClass.addField(sootField);
        if(field.fieldInstance().flags().isStatic())
        {
            if(field.init() != null)
                if(field.flags().isFinal() && (field.type().type().isPrimitive() || field.type().type().toString().equals("java.lang.String")) && field.fieldInstance().isConstant())
                {
                    addConstValTag(field, sootField);
                } else
                {
                    if(staticFieldInits == null)
                        staticFieldInits = new ArrayList();
                    staticFieldInits.add(field);
                }
        } else
        if(field.init() != null)
        {
            if(fieldInits == null)
                fieldInits = new ArrayList();
            fieldInits.add(field);
        }
        Util.addLnPosTags(sootField, field.position());
    }

    public ClassResolver(SootClass sootClass, Set set)
    {
        this.sootClass = sootClass;
        references = set;
    }

    private String createName(ProcedureDecl procedure)
    {
        return procedure.name();
    }

    private ArrayList createParameters(ProcedureDecl procedure)
    {
        ArrayList parameters = new ArrayList();
        Formal next;
        for(Iterator formalsIt = procedure.formals().iterator(); formalsIt.hasNext(); parameters.add(Util.getSootType(next.type().type())))
            next = (Formal)formalsIt.next();

        return parameters;
    }

    private ArrayList createExceptions(ProcedureDecl procedure)
    {
        ArrayList exceptions = new ArrayList();
        Type throwType;
        for(Iterator throwsIt = procedure.throwTypes().iterator(); throwsIt.hasNext(); exceptions.add(((RefType)Util.getSootType(throwType)).getSootClass()))
            throwType = ((TypeNode)throwsIt.next()).type();

        return exceptions;
    }

    private SootMethod createSootMethod(String name, Flags flags, Type returnType, ArrayList parameters, ArrayList exceptions)
    {
        int modifier = Util.getModifier(flags);
        soot.Type sootReturnType = Util.getSootType(returnType);
        return Scene.v().makeSootMethod(name, parameters, sootReturnType, modifier, exceptions);
    }

    private void createInitializer(Initializer initializer)
    {
        if(initializer.flags().isStatic())
        {
            if(staticInitializerBlocks == null)
                staticInitializerBlocks = new ArrayList();
            staticInitializerBlocks.add(initializer.body());
        } else
        {
            if(initializerBlocks == null)
                initializerBlocks = new ArrayList();
            initializerBlocks.add(initializer.body());
        }
    }

    private SootMethod createSootConstructor(String name, Flags flags, ArrayList parameters, ArrayList exceptions)
    {
        int modifier = Util.getModifier(flags);
        return Scene.v().makeSootMethod(name, parameters, VoidType.v(), modifier, exceptions);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/javaToJimple/ClassResolver);
    private ArrayList staticFieldInits;
    private ArrayList fieldInits;
    private ArrayList initializerBlocks;
    private ArrayList staticInitializerBlocks;
    private final SootClass sootClass;
    private final Collection references;

}
