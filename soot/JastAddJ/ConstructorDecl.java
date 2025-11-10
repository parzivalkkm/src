// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.*;
import soot.coffi.CoffiMethodSource;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.tagkit.*;

// Referenced classes of package soot.JastAddJ:
//            BodyDecl, Expr, Modifiers, List, 
//            Modifier, ExprStmt, SuperConstructorAccess, ParameterDeclaration, 
//            TypeAccess, ConstructorDeclSubstituted, Opt, Block, 
//            Variable, VarAccess, ConstructorAccess, ReturnStmt, 
//            ClassDecl, Annotation, ASTNode, Access, 
//            Stmt, Body, FieldDeclaration, InstanceInitializer, 
//            SimpleSet, MethodDecl, TypeDecl, NameType, 
//            Parameterization

public class ConstructorDecl extends BodyDecl
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        accessibleFrom_TypeDecl_values = null;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        throwsException_TypeDecl_values = null;
        name_computed = false;
        name_value = null;
        signature_computed = false;
        signature_value = null;
        sameSignature_ConstructorDecl_values = null;
        moreSpecificThan_ConstructorDecl_values = null;
        parameterDeclaration_String_values = null;
        circularThisInvocation_ConstructorDecl_values = null;
        sourceConstructorDecl_computed = false;
        sourceConstructorDecl_value = null;
        sootMethod_computed = false;
        sootMethod_value = null;
        sootRef_computed = false;
        sootRef_value = null;
        localNumOfFirstParameter_computed = false;
        offsetFirstEnclosingVariable_computed = false;
        handlesException_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ConstructorDecl clone()
        throws CloneNotSupportedException
    {
        ConstructorDecl node = (ConstructorDecl)super.clone();
        node.accessibleFrom_TypeDecl_values = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.throwsException_TypeDecl_values = null;
        node.name_computed = false;
        node.name_value = null;
        node.signature_computed = false;
        node.signature_value = null;
        node.sameSignature_ConstructorDecl_values = null;
        node.moreSpecificThan_ConstructorDecl_values = null;
        node.parameterDeclaration_String_values = null;
        node.circularThisInvocation_ConstructorDecl_values = null;
        node.sourceConstructorDecl_computed = false;
        node.sourceConstructorDecl_value = null;
        node.sootMethod_computed = false;
        node.sootMethod_value = null;
        node.sootRef_computed = false;
        node.sootRef_value = null;
        node.localNumOfFirstParameter_computed = false;
        node.offsetFirstEnclosingVariable_computed = false;
        node.handlesException_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ConstructorDecl copy()
    {
        try
        {
            ConstructorDecl node = clone();
            node.parent = null;
            if(children != null)
                node.children = (ASTNode[])(ASTNode[])children.clone();
            return node;
        }
        catch(CloneNotSupportedException e)
        {
            throw new Error((new StringBuilder()).append("Error: clone not supported for ").append(getClass().getName()).toString());
        }
    }

    public ConstructorDecl fullCopy()
    {
        ConstructorDecl tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
            {
                ASTNode child = children[i];
                if(child != null)
                {
                    child = child.fullCopy();
                    tree.setChild(child, i);
                }
            }

        }
        return tree;
    }

    public boolean applicable(List argList)
    {
        if(getNumParameter() != argList.getNumChild())
            return false;
        for(int i = 0; i < getNumParameter(); i++)
        {
            TypeDecl arg = ((Expr)argList.getChild(i)).type();
            TypeDecl parameter = getParameter(i).type();
            if(!arg.instanceOf(parameter))
                return false;
        }

        return true;
    }

    public void setDefaultConstructor()
    {
        isDefaultConstructor = true;
    }

    public void checkModifiers()
    {
        super.checkModifiers();
    }

    public void nameCheck()
    {
        super.nameCheck();
        if(!hostType().name().equals(name()))
            error((new StringBuilder()).append("constructor ").append(name()).append(" does not have the same name as the simple name of the host class ").append(hostType().name()).toString());
        if(hostType().lookupConstructor(this) != this)
            error((new StringBuilder()).append("constructor with signature ").append(signature()).append(" is multiply declared in type ").append(hostType().typeName()).toString());
        if(circularThisInvocation(this))
            error((new StringBuilder()).append("The constructor ").append(signature()).append(" may not directly or indirectly invoke itself").toString());
    }

    public void toString(StringBuffer s)
    {
        if(isDefaultConstructor())
            return;
        s.append(indent());
        getModifiers().toString(s);
        s.append((new StringBuilder()).append(name()).append("(").toString());
        if(getNumParameter() > 0)
        {
            getParameter(0).toString(s);
            for(int i = 1; i < getNumParameter(); i++)
            {
                s.append(", ");
                getParameter(i).toString(s);
            }

        }
        s.append(")");
        if(getNumException() > 0)
        {
            s.append(" throws ");
            getException(0).toString(s);
            for(int i = 1; i < getNumException(); i++)
            {
                s.append(", ");
                getException(i).toString(s);
            }

        }
        s.append(" {");
        if(hasConstructorInvocation())
            getConstructorInvocation().toString(s);
        for(int i = 0; i < getBlock().getNumStmt(); i++)
            getBlock().getStmt(i).toString(s);

        s.append(indent());
        s.append("}");
    }

    public void typeCheck()
    {
        TypeDecl exceptionType = typeThrowable();
        for(int i = 0; i < getNumException(); i++)
        {
            TypeDecl typeDecl = getException(i).type();
            if(!typeDecl.instanceOf(exceptionType))
                error((new StringBuilder()).append(signature()).append(" throws non throwable type ").append(typeDecl.fullName()).toString());
        }

    }

    protected void transformEnumConstructors()
    {
        Modifiers newModifiers = new Modifiers(new List());
        for(int i = 0; i < getModifiers().getNumModifier(); i++)
        {
            String modifier = getModifiers().getModifier(i).getID();
            if(!modifier.equals("public") && !modifier.equals("private") && !modifier.equals("protected"))
                newModifiers.addModifier(new soot.JastAddJ.Modifier(modifier));
        }

        newModifiers.addModifier(new soot.JastAddJ.Modifier("private"));
        setModifiers(newModifiers);
        if(!hasConstructorInvocation())
            setConstructorInvocation(new ExprStmt(new SuperConstructorAccess("super", new List())));
        super.transformEnumConstructors();
        getParameterList().insertChild(new ParameterDeclaration(new TypeAccess("java.lang", "String"), "@p0"), 0);
        getParameterList().insertChild(new ParameterDeclaration(new TypeAccess("int"), "@p1"), 1);
    }

    public BodyDecl substitutedBodyDecl(Parameterization parTypeDecl)
    {
        ConstructorDecl c = new ConstructorDeclSubstituted(getModifiers().fullCopy(), getID(), getParameterList().substitute(parTypeDecl), getExceptionList().substitute(parTypeDecl), new Opt(), new Block(), this);
        return c;
    }

    public void addEnclosingVariables()
    {
        if(!addEnclosingVariables)
            return;
        addEnclosingVariables = false;
        hostType().addEnclosingVariables();
        Variable v;
        for(Iterator iter = hostType().enclosingVariables().iterator(); iter.hasNext(); getParameterList().add(new ParameterDeclaration(v.type(), (new StringBuilder()).append("val$").append(v.name()).toString())))
            v = (Variable)iter.next();

    }

    public ConstructorDecl createAccessor()
    {
        ConstructorDecl c = (ConstructorDecl)hostType().getAccessor(this, "constructor");
        if(c != null)
            return c;
        addEnclosingVariables();
        Modifiers modifiers = new Modifiers(new List());
        modifiers.addModifier(new soot.JastAddJ.Modifier("synthetic"));
        modifiers.addModifier(new soot.JastAddJ.Modifier("public"));
        List parameters = createAccessorParameters();
        List exceptionList = new List();
        for(int i = 0; i < getNumException(); i++)
            exceptionList.add(getException(i).type().createQualifiedAccess());

        List args = new List();
        for(int i = 0; i < parameters.getNumChildNoTransform() - 1; i++)
            args.add(new VarAccess(((ParameterDeclaration)parameters.getChildNoTransform(i)).name()));

        ConstructorAccess access = new ConstructorAccess("this", args);
        access.addEnclosingVariables = false;
        c = new ConstructorDecl(modifiers, name(), parameters, exceptionList, new Opt(new ExprStmt(access)), new Block((new List()).add(new ReturnStmt(new Opt()))));
        c = hostType().addConstructor(c);
        c.addEnclosingVariables = false;
        hostType().addAccessor(this, "constructor", c);
        return c;
    }

    protected List createAccessorParameters()
    {
        List parameters = new List();
        for(int i = 0; i < getNumParameter(); i++)
            parameters.add(new ParameterDeclaration(getParameter(i).type(), getParameter(i).name()));

        parameters.add(new ParameterDeclaration(createAnonymousJavaTypeDecl().createBoundAccess(), (new StringBuilder()).append("p").append(getNumParameter()).toString()));
        return parameters;
    }

    protected TypeDecl createAnonymousJavaTypeDecl()
    {
        ClassDecl classDecl = new ClassDecl(new Modifiers((new List()).add(new soot.JastAddJ.Modifier("synthetic"))), (new StringBuilder()).append("").append(hostType().nextAnonymousIndex()).toString(), new Opt(), new List(), new List());
        classDecl = hostType().addMemberClass(classDecl);
        hostType().addNestedType(classDecl);
        return classDecl;
    }

    public void transformation()
    {
        addEnclosingVariables();
        super.transformation();
    }

    public void jimplify1phase2()
    {
        String name = "<init>";
        ArrayList parameters = new ArrayList();
        ArrayList paramnames = new ArrayList();
        TypeDecl typeDecl = hostType();
        if(typeDecl.needsEnclosing())
            parameters.add(typeDecl.enclosingType().getSootType());
        if(typeDecl.needsSuperEnclosing())
        {
            TypeDecl superClass = ((ClassDecl)typeDecl).superclass();
            parameters.add(superClass.enclosingType().getSootType());
        }
        for(int i = 0; i < getNumParameter(); i++)
        {
            parameters.add(getParameter(i).type().getSootType());
            paramnames.add(getParameter(i).name());
        }

        Type returnType = VoidType.v();
        int modifiers = sootTypeModifiers();
        ArrayList throwtypes = new ArrayList();
        for(int i = 0; i < getNumException(); i++)
            throwtypes.add(getException(i).type().getSootClassDecl());

        String signature = SootMethod.getSubSignature(name, parameters, returnType);
        if(!hostType().getSootClassDecl().declaresMethod(signature))
        {
            SootMethod m = Scene.v().makeSootMethod(name, parameters, returnType, modifiers, throwtypes);
            hostType().getSootClassDecl().addMethod(m);
            m.addTag(new ParamNamesTag(paramnames));
            sootMethod = m;
        } else
        {
            sootMethod = hostType().getSootClassDecl().getMethod(signature);
        }
        addAttributes();
    }

    public void addAttributes()
    {
        super.addAttributes();
        ArrayList c = new ArrayList();
        getModifiers().addRuntimeVisibleAnnotationsAttribute(c);
        getModifiers().addRuntimeInvisibleAnnotationsAttribute(c);
        addRuntimeVisibleParameterAnnotationsAttribute(c);
        addRuntimeInvisibleParameterAnnotationsAttribute(c);
        addSourceLevelParameterAnnotationsAttribute(c);
        getModifiers().addSourceOnlyAnnotations(c);
        Tag tag;
        for(Iterator iter = c.iterator(); iter.hasNext(); sootMethod.addTag(tag))
            tag = (Tag)iter.next();

    }

    public void addRuntimeVisibleParameterAnnotationsAttribute(Collection c)
    {
        boolean foundVisibleAnnotations = false;
        Collection annotations = new ArrayList(getNumParameter());
        for(int i = 0; i < getNumParameter(); i++)
        {
            Collection a = getParameter(i).getModifiers().runtimeVisibleAnnotations();
            if(!a.isEmpty())
                foundVisibleAnnotations = true;
            VisibilityAnnotationTag tag = new VisibilityAnnotationTag(0);
            ArrayList elements;
            for(Iterator iter = a.iterator(); iter.hasNext(); tag.addAnnotation((AnnotationTag)elements.get(0)))
            {
                Annotation annotation = (Annotation)iter.next();
                elements = new ArrayList(1);
                annotation.appendAsAttributeTo(elements);
            }

            annotations.add(tag);
        }

        if(foundVisibleAnnotations)
        {
            VisibilityParameterAnnotationTag tag = new VisibilityParameterAnnotationTag(annotations.size(), 0);
            for(Iterator iter = annotations.iterator(); iter.hasNext(); tag.addVisibilityAnnotation((VisibilityAnnotationTag)iter.next()));
            c.add(tag);
        }
    }

    public void addRuntimeInvisibleParameterAnnotationsAttribute(Collection c)
    {
        boolean foundVisibleAnnotations = false;
        Collection annotations = new ArrayList(getNumParameter());
        for(int i = 0; i < getNumParameter(); i++)
        {
            Collection a = getParameter(i).getModifiers().runtimeInvisibleAnnotations();
            if(!a.isEmpty())
                foundVisibleAnnotations = true;
            VisibilityAnnotationTag tag = new VisibilityAnnotationTag(1);
            ArrayList elements;
            for(Iterator iter = a.iterator(); iter.hasNext(); tag.addAnnotation((AnnotationTag)elements.get(0)))
            {
                Annotation annotation = (Annotation)iter.next();
                elements = new ArrayList(1);
                annotation.appendAsAttributeTo(elements);
            }

            annotations.add(tag);
        }

        if(foundVisibleAnnotations)
        {
            VisibilityParameterAnnotationTag tag = new VisibilityParameterAnnotationTag(annotations.size(), 1);
            for(Iterator iter = annotations.iterator(); iter.hasNext(); tag.addVisibilityAnnotation((VisibilityAnnotationTag)iter.next()));
            c.add(tag);
        }
    }

    public void addSourceLevelParameterAnnotationsAttribute(Collection c)
    {
        boolean foundVisibleAnnotations = false;
        Collection annotations = new ArrayList(getNumParameter());
        for(int i = 0; i < getNumParameter(); i++)
            getParameter(i).getModifiers().addSourceOnlyAnnotations(c);

    }

    public ConstructorDecl()
    {
        isDefaultConstructor = false;
        addEnclosingVariables = true;
        name_computed = false;
        signature_computed = false;
        sourceConstructorDecl_computed = false;
        sootMethod_computed = false;
        sootRef_computed = false;
        localNumOfFirstParameter_computed = false;
        offsetFirstEnclosingVariable_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[5];
        setChild(new List(), 1);
        setChild(new List(), 2);
        setChild(new Opt(), 3);
    }

    public ConstructorDecl(Modifiers p0, String p1, List p2, List p3, Opt p4, Block p5)
    {
        isDefaultConstructor = false;
        addEnclosingVariables = true;
        name_computed = false;
        signature_computed = false;
        sourceConstructorDecl_computed = false;
        sootMethod_computed = false;
        sootRef_computed = false;
        localNumOfFirstParameter_computed = false;
        offsetFirstEnclosingVariable_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
    }

    public ConstructorDecl(Modifiers p0, Symbol p1, List p2, List p3, Opt p4, Block p5)
    {
        isDefaultConstructor = false;
        addEnclosingVariables = true;
        name_computed = false;
        signature_computed = false;
        sourceConstructorDecl_computed = false;
        sootMethod_computed = false;
        sootRef_computed = false;
        localNumOfFirstParameter_computed = false;
        offsetFirstEnclosingVariable_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
    }

    protected int numChildren()
    {
        return 5;
    }

    public boolean mayHaveRewrite()
    {
        return true;
    }

    public void setModifiers(Modifiers node)
    {
        setChild(node, 0);
    }

    public Modifiers getModifiers()
    {
        return (Modifiers)getChild(0);
    }

    public Modifiers getModifiersNoTransform()
    {
        return (Modifiers)getChildNoTransform(0);
    }

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public void setID(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setID is only valid for String lexemes");
        } else
        {
            tokenString_ID = (String)symbol.value;
            IDstart = symbol.getStart();
            IDend = symbol.getEnd();
            return;
        }
    }

    public String getID()
    {
        return tokenString_ID == null ? "" : tokenString_ID;
    }

    public void setParameterList(List list)
    {
        setChild(list, 1);
    }

    public int getNumParameter()
    {
        return getParameterList().getNumChild();
    }

    public int getNumParameterNoTransform()
    {
        return getParameterListNoTransform().getNumChildNoTransform();
    }

    public ParameterDeclaration getParameter(int i)
    {
        return (ParameterDeclaration)getParameterList().getChild(i);
    }

    public void addParameter(ParameterDeclaration node)
    {
        List list = parent != null && state != null ? getParameterList() : getParameterListNoTransform();
        list.addChild(node);
    }

    public void addParameterNoTransform(ParameterDeclaration node)
    {
        List list = getParameterListNoTransform();
        list.addChild(node);
    }

    public void setParameter(ParameterDeclaration node, int i)
    {
        List list = getParameterList();
        list.setChild(node, i);
    }

    public List getParameters()
    {
        return getParameterList();
    }

    public List getParametersNoTransform()
    {
        return getParameterListNoTransform();
    }

    public List getParameterList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getParameterListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setExceptionList(List list)
    {
        setChild(list, 2);
    }

    public int getNumException()
    {
        return getExceptionList().getNumChild();
    }

    public int getNumExceptionNoTransform()
    {
        return getExceptionListNoTransform().getNumChildNoTransform();
    }

    public Access getException(int i)
    {
        return (Access)getExceptionList().getChild(i);
    }

    public void addException(Access node)
    {
        List list = parent != null && state != null ? getExceptionList() : getExceptionListNoTransform();
        list.addChild(node);
    }

    public void addExceptionNoTransform(Access node)
    {
        List list = getExceptionListNoTransform();
        list.addChild(node);
    }

    public void setException(Access node, int i)
    {
        List list = getExceptionList();
        list.setChild(node, i);
    }

    public List getExceptions()
    {
        return getExceptionList();
    }

    public List getExceptionsNoTransform()
    {
        return getExceptionListNoTransform();
    }

    public List getExceptionList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getExceptionListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public void setConstructorInvocationOpt(Opt opt)
    {
        setChild(opt, 3);
    }

    public boolean hasConstructorInvocation()
    {
        return getConstructorInvocationOpt().getNumChild() != 0;
    }

    public Stmt getConstructorInvocation()
    {
        return (Stmt)getConstructorInvocationOpt().getChild(0);
    }

    public void setConstructorInvocation(Stmt node)
    {
        getConstructorInvocationOpt().setChild(node, 0);
    }

    public Opt getConstructorInvocationOpt()
    {
        return (Opt)getChild(3);
    }

    public Opt getConstructorInvocationOptNoTransform()
    {
        return (Opt)getChildNoTransform(3);
    }

    public void setBlock(Block node)
    {
        setChild(node, 4);
    }

    public Block getBlock()
    {
        return (Block)getChild(4);
    }

    public Block getBlockNoTransform()
    {
        return (Block)getChildNoTransform(4);
    }

    public void jimplify2()
    {
        if(!generate() || sootMethod().hasActiveBody() || sootMethod().getSource() != null && (sootMethod().getSource() instanceof CoffiMethodSource))
            return;
        JimpleBody body = Jimple.v().newBody(sootMethod());
        sootMethod().setActiveBody(body);
        Body b = new Body(hostType(), body, this);
        b.setLine(this);
        for(int i = 0; i < getNumParameter(); i++)
            getParameter(i).jimplify2(b);

        boolean needsInit = true;
        if(hasConstructorInvocation())
        {
            getConstructorInvocation().jimplify2(b);
            Stmt stmt = getConstructorInvocation();
            if(stmt instanceof ExprStmt)
            {
                ExprStmt exprStmt = (ExprStmt)stmt;
                Expr expr = exprStmt.getExpr();
                if(!expr.isSuperConstructorAccess())
                    needsInit = false;
            }
        }
        if(hostType().needsEnclosing())
        {
            TypeDecl type = hostType().enclosingType();
            b.add(Jimple.v().newAssignStmt(Jimple.v().newInstanceFieldRef(b.emitThis(hostType()), hostType().getSootField("this$0", type).makeRef()), asLocal(b, Jimple.v().newParameterRef(type.getSootType(), 0))));
        }
        Variable v;
        ParameterDeclaration p;
        for(Iterator iter = hostType().enclosingVariables().iterator(); iter.hasNext(); b.add(Jimple.v().newAssignStmt(Jimple.v().newInstanceFieldRef(b.emitThis(hostType()), Scene.v().makeFieldRef(hostType().getSootClassDecl(), (new StringBuilder()).append("val$").append(v.name()).toString(), v.type().getSootType(), false)), p.local)))
        {
            v = (Variable)iter.next();
            p = (ParameterDeclaration)parameterDeclaration((new StringBuilder()).append("val$").append(v.name()).toString()).iterator().next();
        }

        if(needsInit)
        {
            TypeDecl typeDecl = hostType();
            for(int i = 0; i < typeDecl.getNumBodyDecl(); i++)
            {
                BodyDecl bodyDecl = typeDecl.getBodyDecl(i);
                if((bodyDecl instanceof FieldDeclaration) && bodyDecl.generate())
                {
                    FieldDeclaration f = (FieldDeclaration)bodyDecl;
                    if(!f.isStatic() && f.hasInit())
                    {
                        soot.Local base = b.emitThis(hostType());
                        soot.Local l = asLocal(b, f.getInit().type().emitCastTo(b, f.getInit(), f.type()), f.type().getSootType());
                        b.setLine(f);
                        b.add(Jimple.v().newAssignStmt(Jimple.v().newInstanceFieldRef(base, f.sootRef()), l));
                    }
                    continue;
                }
                if((bodyDecl instanceof InstanceInitializer) && bodyDecl.generate())
                    bodyDecl.jimplify2(b);
            }

        }
        getBlock().jimplify2(b);
        b.add(Jimple.v().newReturnVoidStmt());
    }

    private boolean refined_ConstructorDecl_ConstructorDecl_moreSpecificThan_ConstructorDecl(ConstructorDecl m)
    {
        for(int i = 0; i < getNumParameter(); i++)
            if(!getParameter(i).type().instanceOf(m.getParameter(i).type()))
                return false;

        return true;
    }

    public boolean accessibleFrom(TypeDecl type)
    {
        Object _parameters = type;
        if(accessibleFrom_TypeDecl_values == null)
            accessibleFrom_TypeDecl_values = new HashMap(4);
        if(accessibleFrom_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)accessibleFrom_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean accessibleFrom_TypeDecl_value = accessibleFrom_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            accessibleFrom_TypeDecl_values.put(_parameters, Boolean.valueOf(accessibleFrom_TypeDecl_value));
        return accessibleFrom_TypeDecl_value;
    }

    private boolean accessibleFrom_compute(TypeDecl type)
    {
        if(!hostType().accessibleFrom(type))
            return false;
        if(isPublic())
            return true;
        if(isProtected())
            return true;
        if(isPrivate())
            return hostType().topLevelType() == type.topLevelType();
        else
            return hostPackage().equals(type.hostPackage());
    }

    public boolean isDAafter(Variable v)
    {
        Object _parameters = v;
        if(isDAafter_Variable_values == null)
            isDAafter_Variable_values = new HashMap(4);
        if(isDAafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafter_Variable_value = isDAafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafter_Variable_values.put(_parameters, Boolean.valueOf(isDAafter_Variable_value));
        return isDAafter_Variable_value;
    }

    private boolean isDAafter_compute(Variable v)
    {
        return getBlock().isDAafter(v) && getBlock().checkReturnDA(v);
    }

    public boolean isDUafter(Variable v)
    {
        Object _parameters = v;
        if(isDUafter_Variable_values == null)
            isDUafter_Variable_values = new HashMap(4);
        if(isDUafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUafter_Variable_value = isDUafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDUafter_Variable_values.put(_parameters, Boolean.valueOf(isDUafter_Variable_value));
        return isDUafter_Variable_value;
    }

    private boolean isDUafter_compute(Variable v)
    {
        return getBlock().isDUafter(v) && getBlock().checkReturnDU(v);
    }

    public boolean throwsException(TypeDecl exceptionType)
    {
        Object _parameters = exceptionType;
        if(throwsException_TypeDecl_values == null)
            throwsException_TypeDecl_values = new HashMap(4);
        if(throwsException_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)throwsException_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean throwsException_TypeDecl_value = throwsException_compute(exceptionType);
        if(isFinal && num == state().boundariesCrossed)
            throwsException_TypeDecl_values.put(_parameters, Boolean.valueOf(throwsException_TypeDecl_value));
        return throwsException_TypeDecl_value;
    }

    private boolean throwsException_compute(TypeDecl exceptionType)
    {
        for(int i = 0; i < getNumException(); i++)
            if(exceptionType.instanceOf(getException(i).type()))
                return true;

        return false;
    }

    public String name()
    {
        if(name_computed)
            return name_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        name_value = name_compute();
        if(isFinal && num == state().boundariesCrossed)
            name_computed = true;
        return name_value;
    }

    private String name_compute()
    {
        return getID();
    }

    public String signature()
    {
        if(signature_computed)
            return signature_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        signature_value = signature_compute();
        if(isFinal && num == state().boundariesCrossed)
            signature_computed = true;
        return signature_value;
    }

    private String signature_compute()
    {
        StringBuffer s = new StringBuffer();
        s.append((new StringBuilder()).append(name()).append("(").toString());
        for(int i = 0; i < getNumParameter(); i++)
        {
            s.append(getParameter(i));
            if(i != getNumParameter() - 1)
                s.append(", ");
        }

        s.append(")");
        return s.toString();
    }

    public boolean sameSignature(ConstructorDecl c)
    {
        Object _parameters = c;
        if(sameSignature_ConstructorDecl_values == null)
            sameSignature_ConstructorDecl_values = new HashMap(4);
        if(sameSignature_ConstructorDecl_values.containsKey(_parameters))
            return ((Boolean)sameSignature_ConstructorDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean sameSignature_ConstructorDecl_value = sameSignature_compute(c);
        if(isFinal && num == state().boundariesCrossed)
            sameSignature_ConstructorDecl_values.put(_parameters, Boolean.valueOf(sameSignature_ConstructorDecl_value));
        return sameSignature_ConstructorDecl_value;
    }

    private boolean sameSignature_compute(ConstructorDecl c)
    {
        if(!name().equals(c.name()))
            return false;
        if(c.getNumParameter() != getNumParameter())
            return false;
        for(int i = 0; i < getNumParameter(); i++)
            if(!c.getParameter(i).type().equals(getParameter(i).type()))
                return false;

        return true;
    }

    public boolean moreSpecificThan(ConstructorDecl m)
    {
        Object _parameters = m;
        if(moreSpecificThan_ConstructorDecl_values == null)
            moreSpecificThan_ConstructorDecl_values = new HashMap(4);
        if(moreSpecificThan_ConstructorDecl_values.containsKey(_parameters))
            return ((Boolean)moreSpecificThan_ConstructorDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean moreSpecificThan_ConstructorDecl_value = moreSpecificThan_compute(m);
        if(isFinal && num == state().boundariesCrossed)
            moreSpecificThan_ConstructorDecl_values.put(_parameters, Boolean.valueOf(moreSpecificThan_ConstructorDecl_value));
        return moreSpecificThan_ConstructorDecl_value;
    }

    private boolean moreSpecificThan_compute(ConstructorDecl m)
    {
        if(!isVariableArity() && !m.isVariableArity())
            return refined_ConstructorDecl_ConstructorDecl_moreSpecificThan_ConstructorDecl(m);
        int num = Math.max(getNumParameter(), m.getNumParameter());
        for(int i = 0; i < num; i++)
        {
            TypeDecl t1 = i >= getNumParameter() - 1 ? getParameter(getNumParameter() - 1).type().componentType() : getParameter(i).type();
            TypeDecl t2 = i >= m.getNumParameter() - 1 ? m.getParameter(m.getNumParameter() - 1).type().componentType() : m.getParameter(i).type();
            if(!t1.instanceOf(t2))
                return false;
        }

        return true;
    }

    public boolean isDefaultConstructor()
    {
        ASTNode.State state = state();
        return isDefaultConstructor;
    }

    public SimpleSet parameterDeclaration(String name)
    {
        Object _parameters = name;
        if(parameterDeclaration_String_values == null)
            parameterDeclaration_String_values = new HashMap(4);
        if(parameterDeclaration_String_values.containsKey(_parameters))
            return (SimpleSet)parameterDeclaration_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet parameterDeclaration_String_value = parameterDeclaration_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            parameterDeclaration_String_values.put(_parameters, parameterDeclaration_String_value);
        return parameterDeclaration_String_value;
    }

    private SimpleSet parameterDeclaration_compute(String name)
    {
        for(int i = 0; i < getNumParameter(); i++)
            if(getParameter(i).name().equals(name))
                return getParameter(i);

        return SimpleSet.emptySet;
    }

    public boolean isSynthetic()
    {
        ASTNode.State state = state();
        return getModifiers().isSynthetic();
    }

    public boolean isPublic()
    {
        ASTNode.State state = state();
        return getModifiers().isPublic();
    }

    public boolean isPrivate()
    {
        ASTNode.State state = state();
        return getModifiers().isPrivate();
    }

    public boolean isProtected()
    {
        ASTNode.State state = state();
        return getModifiers().isProtected();
    }

    public boolean circularThisInvocation(ConstructorDecl decl)
    {
        Object _parameters = decl;
        if(circularThisInvocation_ConstructorDecl_values == null)
            circularThisInvocation_ConstructorDecl_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(circularThisInvocation_ConstructorDecl_values.containsKey(_parameters))
        {
            Object _o = circularThisInvocation_ConstructorDecl_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            circularThisInvocation_ConstructorDecl_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(true);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_circularThisInvocation_ConstructorDecl_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_circularThisInvocation_ConstructorDecl_value = circularThisInvocation_compute(decl);
                if(new_circularThisInvocation_ConstructorDecl_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_circularThisInvocation_ConstructorDecl_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                circularThisInvocation_ConstructorDecl_values.put(_parameters, Boolean.valueOf(new_circularThisInvocation_ConstructorDecl_value));
            } else
            {
                circularThisInvocation_ConstructorDecl_values.remove(_parameters);
                state.RESET_CYCLE = true;
                circularThisInvocation_compute(decl);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_circularThisInvocation_ConstructorDecl_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_circularThisInvocation_ConstructorDecl_value = circularThisInvocation_compute(decl);
            if(state.RESET_CYCLE)
                circularThisInvocation_ConstructorDecl_values.remove(_parameters);
            else
            if(new_circularThisInvocation_ConstructorDecl_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_circularThisInvocation_ConstructorDecl_value);
            }
            return new_circularThisInvocation_ConstructorDecl_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean circularThisInvocation_compute(ConstructorDecl decl)
    {
        if(hasConstructorInvocation())
        {
            Expr e = ((ExprStmt)getConstructorInvocation()).getExpr();
            if(e instanceof ConstructorAccess)
            {
                ConstructorDecl constructorDecl = ((ConstructorAccess)e).decl();
                if(constructorDecl == decl)
                    return true;
                else
                    return constructorDecl.circularThisInvocation(decl);
            }
        }
        return false;
    }

    public TypeDecl type()
    {
        ASTNode.State state = state();
        return unknownType();
    }

    public boolean isVoid()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean hasAnnotationSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        return getModifiers().hasAnnotationSuppressWarnings(s);
    }

    public boolean isDeprecated()
    {
        ASTNode.State state = state();
        return getModifiers().hasDeprecatedAnnotation();
    }

    public ConstructorDecl sourceConstructorDecl()
    {
        if(sourceConstructorDecl_computed)
            return sourceConstructorDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sourceConstructorDecl_value = sourceConstructorDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            sourceConstructorDecl_computed = true;
        return sourceConstructorDecl_value;
    }

    private ConstructorDecl sourceConstructorDecl_compute()
    {
        return this;
    }

    public boolean applicableBySubtyping(List argList)
    {
        ASTNode.State state = state();
        if(getNumParameter() != argList.getNumChild())
            return false;
        for(int i = 0; i < getNumParameter(); i++)
        {
            TypeDecl arg = ((Expr)argList.getChild(i)).type();
            if(!arg.instanceOf(getParameter(i).type()))
                return false;
        }

        return true;
    }

    public boolean applicableByMethodInvocationConversion(List argList)
    {
        ASTNode.State state = state();
        if(getNumParameter() != argList.getNumChild())
            return false;
        for(int i = 0; i < getNumParameter(); i++)
        {
            TypeDecl arg = ((Expr)argList.getChild(i)).type();
            if(!arg.methodInvocationConversionTo(getParameter(i).type()))
                return false;
        }

        return true;
    }

    public boolean applicableVariableArity(List argList)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumParameter() - 1; i++)
        {
            TypeDecl arg = ((Expr)argList.getChild(i)).type();
            if(!arg.methodInvocationConversionTo(getParameter(i).type()))
                return false;
        }

        for(int i = getNumParameter() - 1; i < argList.getNumChild(); i++)
        {
            TypeDecl arg = ((Expr)argList.getChild(i)).type();
            if(!arg.methodInvocationConversionTo(lastParameter().type().componentType()))
                return false;
        }

        return true;
    }

    public boolean potentiallyApplicable(List argList)
    {
        ASTNode.State state = state();
        if(isVariableArity() && argList.getNumChild() < arity() - 1)
            return false;
        return isVariableArity() || arity() == argList.getNumChild();
    }

    public int arity()
    {
        ASTNode.State state = state();
        return getNumParameter();
    }

    public boolean isVariableArity()
    {
        ASTNode.State state = state();
        return getNumParameter() != 0 ? getParameter(getNumParameter() - 1).isVariableArity() : false;
    }

    public ParameterDeclaration lastParameter()
    {
        ASTNode.State state = state();
        return getParameter(getNumParameter() - 1);
    }

    public boolean needsEnclosing()
    {
        ASTNode.State state = state();
        return hostType().needsEnclosing();
    }

    public boolean needsSuperEnclosing()
    {
        ASTNode.State state = state();
        return hostType().needsSuperEnclosing();
    }

    public TypeDecl enclosing()
    {
        ASTNode.State state = state();
        return hostType().enclosing();
    }

    public TypeDecl superEnclosing()
    {
        ASTNode.State state = state();
        return hostType().superEnclosing();
    }

    public int sootTypeModifiers()
    {
        ASTNode.State state = state();
        int result = 0;
        if(isPublic())
            result |= 1;
        if(isProtected())
            result |= 4;
        if(isPrivate())
            result |= 2;
        return result;
    }

    public SootMethod sootMethod()
    {
        if(sootMethod_computed)
            return sootMethod_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sootMethod_value = sootMethod_compute();
        if(isFinal && num == state().boundariesCrossed)
            sootMethod_computed = true;
        return sootMethod_value;
    }

    private SootMethod sootMethod_compute()
    {
        ArrayList list = new ArrayList();
        TypeDecl typeDecl = hostType();
        if(typeDecl.needsEnclosing())
            list.add(typeDecl.enclosingType().getSootType());
        if(typeDecl.needsSuperEnclosing())
        {
            TypeDecl superClass = ((ClassDecl)typeDecl).superclass();
            list.add(superClass.enclosingType().getSootType());
        }
        for(int i = 0; i < getNumParameter(); i++)
            list.add(getParameter(i).type().getSootType());

        return hostType().getSootClassDecl().getMethod("<init>", list, VoidType.v());
    }

    public SootMethodRef sootRef()
    {
        if(sootRef_computed)
            return sootRef_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sootRef_value = sootRef_compute();
        if(isFinal && num == state().boundariesCrossed)
            sootRef_computed = true;
        return sootRef_value;
    }

    private SootMethodRef sootRef_compute()
    {
        ArrayList parameters = new ArrayList();
        TypeDecl typeDecl = hostType();
        if(typeDecl.needsEnclosing())
            parameters.add(typeDecl.enclosingType().getSootType());
        if(typeDecl.needsSuperEnclosing())
        {
            TypeDecl superClass = ((ClassDecl)typeDecl).superclass();
            parameters.add(superClass.enclosingType().getSootType());
        }
        for(int i = 0; i < getNumParameter(); i++)
            parameters.add(getParameter(i).type().getSootType());

        SootMethodRef ref = Scene.v().makeConstructorRef(hostType().getSootClassDecl(), parameters);
        return ref;
    }

    public int localNumOfFirstParameter()
    {
        if(localNumOfFirstParameter_computed)
            return localNumOfFirstParameter_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        localNumOfFirstParameter_value = localNumOfFirstParameter_compute();
        if(isFinal && num == state().boundariesCrossed)
            localNumOfFirstParameter_computed = true;
        return localNumOfFirstParameter_value;
    }

    private int localNumOfFirstParameter_compute()
    {
        int i = 0;
        if(hostType().needsEnclosing())
            i++;
        if(hostType().needsSuperEnclosing())
            i++;
        return i;
    }

    public int offsetFirstEnclosingVariable()
    {
        if(offsetFirstEnclosingVariable_computed)
            return offsetFirstEnclosingVariable_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        offsetFirstEnclosingVariable_value = offsetFirstEnclosingVariable_compute();
        if(isFinal && num == state().boundariesCrossed)
            offsetFirstEnclosingVariable_computed = true;
        return offsetFirstEnclosingVariable_value;
    }

    private int offsetFirstEnclosingVariable_compute()
    {
        return getNumParameter() != 0 ? getParameter(getNumParameter() - 1).localNum() + getParameter(getNumParameter() - 1).type().variableSize() : localNumOfFirstParameter();
    }

    public ConstructorDecl erasedConstructor()
    {
        ASTNode.State state = state();
        return this;
    }

    public boolean hasAnnotationSafeVarargs()
    {
        ASTNode.State state = state();
        return getModifiers().hasAnnotationSafeVarargs();
    }

    public boolean hasIllegalAnnotationSafeVarargs()
    {
        ASTNode.State state = state();
        return hasAnnotationSafeVarargs() && !isVariableArity();
    }

    public boolean handlesException(TypeDecl exceptionType)
    {
        Object _parameters = exceptionType;
        if(handlesException_TypeDecl_values == null)
            handlesException_TypeDecl_values = new HashMap(4);
        if(handlesException_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)handlesException_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean handlesException_TypeDecl_value = getParent().Define_boolean_handlesException(this, null, exceptionType);
        if(isFinal && num == state().boundariesCrossed)
            handlesException_TypeDecl_values.put(_parameters, Boolean.valueOf(handlesException_TypeDecl_value));
        return handlesException_TypeDecl_value;
    }

    public TypeDecl unknownType()
    {
        ASTNode.State state = state();
        TypeDecl unknownType_value = getParent().Define_TypeDecl_unknownType(this, null);
        return unknownType_value;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBlockNoTransform())
            return hasConstructorInvocation() ? getConstructorInvocation().isDAafter(v) : isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBlockNoTransform())
            return hasConstructorInvocation() ? getConstructorInvocation().isDUafter(v) : isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public boolean Define_boolean_handlesException(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        if(caller == getConstructorInvocationOptNoTransform())
            return throwsException(exceptionType) || handlesException(exceptionType);
        if(caller == getBlockNoTransform())
            return throwsException(exceptionType) || handlesException(exceptionType);
        else
            return getParent().Define_boolean_handlesException(this, caller, exceptionType);
    }

    public Collection Define_Collection_lookupMethod(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getConstructorInvocationOptNoTransform())
        {
            Collection c = new ArrayList();
            Iterator iter = lookupMethod(name).iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                MethodDecl m = (MethodDecl)iter.next();
                if(!hostType().memberMethods(name).contains(m) || m.isStatic())
                    c.add(m);
            } while(true);
            return c;
        } else
        {
            return getParent().Define_Collection_lookupMethod(this, caller, name);
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return parameterDeclaration(name);
        }
        if(caller == getConstructorInvocationOptNoTransform())
        {
            SimpleSet set = parameterDeclaration(name);
            if(!set.isEmpty())
                return set;
            Iterator iter = lookupVariable(name).iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                Variable v = (Variable)iter.next();
                if(!hostType().memberFields(name).contains(v) || v.isStatic())
                    set = set.add(v);
            } while(true);
            return set;
        }
        if(caller == getBlockNoTransform())
        {
            SimpleSet set = parameterDeclaration(name);
            if(!set.isEmpty())
                return set;
            else
                return lookupVariable(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
        }
    }

    public boolean Define_boolean_mayBePublic(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBePublic(this, caller);
    }

    public boolean Define_boolean_mayBeProtected(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeProtected(this, caller);
    }

    public boolean Define_boolean_mayBePrivate(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBePrivate(this, caller);
    }

    public ASTNode Define_ASTNode_enclosingBlock(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return this;
        else
            return getParent().Define_ASTNode_enclosingBlock(this, caller);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getConstructorInvocationOptNoTransform())
            return NameType.EXPRESSION_NAME;
        if(caller == getExceptionListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        }
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        } else
        {
            return getParent().Define_NameType_nameType(this, caller);
        }
    }

    public TypeDecl Define_TypeDecl_enclosingInstance(ASTNode caller, ASTNode child)
    {
        if(caller == getConstructorInvocationOptNoTransform())
            return unknownType();
        else
            return getParent().Define_TypeDecl_enclosingInstance(this, caller);
    }

    public boolean Define_boolean_inExplicitConstructorInvocation(ASTNode caller, ASTNode child)
    {
        if(caller == getConstructorInvocationOptNoTransform())
            return true;
        else
            return getParent().Define_boolean_inExplicitConstructorInvocation(this, caller);
    }

    public boolean Define_boolean_inStaticContext(ASTNode caller, ASTNode child)
    {
        if(caller == getConstructorInvocationOptNoTransform())
            return false;
        if(caller == getBlockNoTransform())
            return false;
        else
            return getParent().Define_boolean_inStaticContext(this, caller);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return hasConstructorInvocation() ? getConstructorInvocation().canCompleteNormally() : true;
        if(caller == getConstructorInvocationOptNoTransform())
            return true;
        else
            return getParent().Define_boolean_reachable(this, caller);
    }

    public boolean Define_boolean_isMethodParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_isMethodParameter(this, caller);
        }
    }

    public boolean Define_boolean_isConstructorParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return true;
        } else
        {
            return getParent().Define_boolean_isConstructorParameter(this, caller);
        }
    }

    public boolean Define_boolean_isExceptionHandlerParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_isExceptionHandlerParameter(this, caller);
        }
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getModifiersNoTransform())
            return name.equals("CONSTRUCTOR");
        else
            return getParent().Define_boolean_mayUseAnnotationTarget(this, caller, name);
    }

    public boolean Define_boolean_variableArityValid(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return i == getNumParameter() - 1;
        } else
        {
            return getParent().Define_boolean_variableArityValid(this, caller);
        }
    }

    public int Define_int_localNum(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            if(index == 0)
                return localNumOfFirstParameter();
            else
                return getParameter(index - 1).localNum() + getParameter(index - 1).type().variableSize();
        } else
        {
            return getParent().Define_int_localNum(this, caller);
        }
    }

    public boolean Define_boolean_enclosedByExceptionHandler(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return getNumException() != 0;
        else
            return getParent().Define_boolean_enclosedByExceptionHandler(this, caller);
    }

    public boolean Define_boolean_inhModifiedInScope(ASTNode caller, ASTNode child, Variable var)
    {
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return getBlock().modifiedInScope(var);
        } else
        {
            return getParent().Define_boolean_inhModifiedInScope(this, caller, var);
        }
    }

    public boolean Define_boolean_isCatchParam(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_isCatchParam(this, caller);
        }
    }

    public ASTNode rewriteTo()
    {
        if(!hasConstructorInvocation() && !hostType().isObject())
        {
            state().duringImplicitConstructor++;
            ASTNode result = rewriteRule0();
            state().duringImplicitConstructor--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private ConstructorDecl rewriteRule0()
    {
        setConstructorInvocation(new ExprStmt(new SuperConstructorAccess("super", new List())));
        return this;
    }

    public volatile BodyDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ASTNode fullCopy()
    {
        return fullCopy();
    }

    public volatile ASTNode copy()
    {
        return copy();
    }

    public volatile ASTNode clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Symbol clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    private boolean isDefaultConstructor;
    protected boolean addEnclosingVariables;
    public SootMethod sootMethod;
    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected Map accessibleFrom_TypeDecl_values;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected Map throwsException_TypeDecl_values;
    protected boolean name_computed;
    protected String name_value;
    protected boolean signature_computed;
    protected String signature_value;
    protected Map sameSignature_ConstructorDecl_values;
    protected Map moreSpecificThan_ConstructorDecl_values;
    protected Map parameterDeclaration_String_values;
    protected Map circularThisInvocation_ConstructorDecl_values;
    protected boolean sourceConstructorDecl_computed;
    protected ConstructorDecl sourceConstructorDecl_value;
    protected boolean sootMethod_computed;
    protected SootMethod sootMethod_value;
    protected boolean sootRef_computed;
    protected SootMethodRef sootRef_value;
    protected boolean localNumOfFirstParameter_computed;
    protected int localNumOfFirstParameter_value;
    protected boolean offsetFirstEnclosingVariable_computed;
    protected int offsetFirstEnclosingVariable_value;
    protected Map handlesException_TypeDecl_values;
}
