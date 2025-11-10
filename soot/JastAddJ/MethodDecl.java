// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodDecl.java

package soot.JastAddJ;

import beaver.Symbol;
import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.coffi.CoffiMethodSource;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.tagkit.*;

// Referenced classes of package soot.JastAddJ:
//            MemberDecl, BoundMethodAccess, MethodDeclSubstituted, Opt, 
//            List, ParameterDeclaration, Access, Modifiers, 
//            Modifier, Block, VarAccess, ThisAccess, 
//            ExprStmt, ReturnStmt, SuperAccess, MethodAccess, 
//            Annotation, CastExpr, BridgeMethodDecl, ASTNode, 
//            Body, VoidType, SimpleSet, TypeDecl, 
//            Stmt, Variable, NameType, Parameterization, 
//            BodyDecl

public class MethodDecl extends MemberDecl
    implements Cloneable, SimpleSet, Iterator
{

    public void flushCache()
    {
        super.flushCache();
        accessibleFrom_TypeDecl_values = null;
        throwsException_TypeDecl_values = null;
        signature_computed = false;
        signature_value = null;
        moreSpecificThan_MethodDecl_values = null;
        overrides_MethodDecl_values = null;
        hides_MethodDecl_values = null;
        parameterDeclaration_String_values = null;
        type_computed = false;
        type_value = null;
        usesTypeVariable_computed = false;
        sourceMethodDecl_computed = false;
        sourceMethodDecl_value = null;
        sootMethod_computed = false;
        sootMethod_value = null;
        sootRef_computed = false;
        sootRef_value = null;
        offsetBeforeParameters_computed = false;
        offsetAfterParameters_computed = false;
        handlesException_TypeDecl_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public MethodDecl clone()
        throws CloneNotSupportedException
    {
        MethodDecl node = (MethodDecl)super.clone();
        node.accessibleFrom_TypeDecl_values = null;
        node.throwsException_TypeDecl_values = null;
        node.signature_computed = false;
        node.signature_value = null;
        node.moreSpecificThan_MethodDecl_values = null;
        node.overrides_MethodDecl_values = null;
        node.hides_MethodDecl_values = null;
        node.parameterDeclaration_String_values = null;
        node.type_computed = false;
        node.type_value = null;
        node.usesTypeVariable_computed = false;
        node.sourceMethodDecl_computed = false;
        node.sourceMethodDecl_value = null;
        node.sootMethod_computed = false;
        node.sootMethod_value = null;
        node.sootRef_computed = false;
        node.sootRef_value = null;
        node.offsetBeforeParameters_computed = false;
        node.offsetAfterParameters_computed = false;
        node.handlesException_TypeDecl_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public MethodDecl copy()
    {
        try
        {
            MethodDecl node = clone();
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

    public MethodDecl fullCopy()
    {
        MethodDecl tree = copy();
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

    public Access createBoundAccess(List args)
    {
        if(isStatic())
            return hostType().createQualifiedAccess().qualifiesAccess(new BoundMethodAccess(name(), args, this));
        else
            return new BoundMethodAccess(name(), args, this);
    }

    public SimpleSet add(Object o)
    {
        return (new SimpleSet.SimpleSetImpl()).add(this).add(o);
    }

    public boolean isSingleton()
    {
        return true;
    }

    public boolean isSingleton(Object o)
    {
        return contains(o);
    }

    public Iterator iterator()
    {
        iterElem = this;
        return this;
    }

    public boolean hasNext()
    {
        return iterElem != null;
    }

    public Object next()
    {
        Object o = iterElem;
        iterElem = null;
        return o;
    }

    public void remove()
    {
        throw new UnsupportedOperationException();
    }

    public void nameCheck()
    {
        if(!hostType().methodsSignature(signature()).contains(this))
            error((new StringBuilder()).append("method with signature ").append(signature()).append(" is multiply declared in type ").append(hostType().typeName()).toString());
        if(isNative() && hasBlock())
            error("native methods must have an empty semicolon body");
        if(isAbstract() && hasBlock())
            error("abstract methods must have an empty semicolon body");
        if(!hasBlock() && !isNative() && !isAbstract())
            error("only abstract and native methods may have an empty semicolon body");
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        getModifiers().toString(s);
        getTypeAccess().toString(s);
        s.append((new StringBuilder()).append(" ").append(name()).append("(").toString());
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
        if(hasBlock())
        {
            s.append(" ");
            getBlock().toString(s);
        } else
        {
            s.append(";");
        }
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

        if(!isVoid() && hasBlock() && getBlock().canCompleteNormally())
            error("the body of a non void method may not complete normally");
    }

    public BodyDecl substitutedBodyDecl(Parameterization parTypeDecl)
    {
        MethodDecl m = new MethodDeclSubstituted(getModifiers().fullCopy(), getTypeAccess().type().substituteReturnType(parTypeDecl), getID(), getParameterList().substitute(parTypeDecl), getExceptionList().substitute(parTypeDecl), substituteBody(parTypeDecl), this);
        return m;
    }

    public Opt substituteBody(Parameterization parTypeDecl)
    {
        return new Opt();
    }

    public MethodDecl createAccessor(TypeDecl methodQualifier)
    {
        MethodDecl m = (MethodDecl)methodQualifier.getAccessor(this, "method");
        if(m != null)
            return m;
        int accessorIndex = methodQualifier.accessorCounter++;
        List parameterList = new List();
        for(int i = 0; i < getNumParameter(); i++)
            parameterList.add(new ParameterDeclaration(getParameter(i).type().createQualifiedAccess(), getParameter(i).name()));

        List exceptionList = new List();
        for(int i = 0; i < getNumException(); i++)
            exceptionList.add((Access)getException(i).fullCopy());

        Modifiers modifiers = new Modifiers(new List());
        if(getModifiers().isStatic())
            modifiers.addModifier(new soot.JastAddJ.Modifier("static"));
        modifiers.addModifier(new soot.JastAddJ.Modifier("synthetic"));
        modifiers.addModifier(new soot.JastAddJ.Modifier("public"));
        m = new MethodDecl(modifiers, getTypeAccess().type().createQualifiedAccess(), (new StringBuilder()).append(name()).append("$access$").append(accessorIndex).toString(), parameterList, exceptionList, new Opt(new Block((new List()).add(createAccessorStmt()))));
        m = methodQualifier.addMemberMethod(m);
        methodQualifier.addAccessor(this, "method", m);
        return m;
    }

    private Stmt createAccessorStmt()
    {
        List argumentList = new List();
        for(int i = 0; i < getNumParameter(); i++)
            argumentList.add(new VarAccess(getParameter(i).name()));

        Access access = new BoundMethodAccess(name(), argumentList, this);
        if(!isStatic())
            access = (new ThisAccess("this")).qualifiesAccess(access);
        return ((Stmt) (isVoid() ? new ExprStmt(access) : new ReturnStmt(new Opt(access))));
    }

    public MethodDecl createSuperAccessor(TypeDecl methodQualifier)
    {
        MethodDecl m = (MethodDecl)methodQualifier.getAccessor(this, "method_super");
        if(m != null)
            return m;
        int accessorIndex = methodQualifier.accessorCounter++;
        List parameters = new List();
        List args = new List();
        for(int i = 0; i < getNumParameter(); i++)
        {
            parameters.add(new ParameterDeclaration(getParameter(i).type(), getParameter(i).name()));
            args.add(new VarAccess(getParameter(i).name()));
        }

        Stmt stmt;
        if(type().isVoid())
            stmt = new ExprStmt((new SuperAccess("super")).qualifiesAccess(new MethodAccess(name(), args)));
        else
            stmt = new ReturnStmt(new Opt((new SuperAccess("super")).qualifiesAccess(new MethodAccess(name(), args))));
        m = new MethodDecl(new Modifiers((new List()).add(new soot.JastAddJ.Modifier("synthetic"))), type().createQualifiedAccess(), (new StringBuilder()).append(name()).append("$access$").append(accessorIndex).toString(), parameters, new List(), new Opt(new Block((new List()).add(stmt))));
        m = methodQualifier.addMemberMethod(m);
        methodQualifier.addAccessor(this, "method_super", m);
        return m;
    }

    public void jimplify1phase2()
    {
        String name = name();
        ArrayList parameters = new ArrayList();
        ArrayList paramnames = new ArrayList();
        for(int i = 0; i < getNumParameter(); i++)
        {
            parameters.add(getParameter(i).type().getSootType());
            paramnames.add(getParameter(i).name());
        }

        Type returnType = type().getSootType();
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

    public void transformation()
    {
        super.transformation();
        HashSet processed = new HashSet();
        Iterator iter = hostType().bridgeCandidates(signature()).iterator();
        do
        {
            if(!iter.hasNext())
                break;
            MethodDecl m = (MethodDecl)iter.next();
            if(overrides(m))
            {
                MethodDecl erased = m.erasedMethod();
                if(!erased.signature().equals(signature()) || erased.type().erasure() != type().erasure())
                {
                    StringBuffer keyBuffer = new StringBuffer();
                    for(int i = 0; i < getNumParameter(); i++)
                        keyBuffer.append(erased.getParameter(i).type().erasure().fullName());

                    keyBuffer.append(erased.type().erasure().fullName());
                    String key = keyBuffer.toString();
                    if(!processed.contains(key))
                    {
                        processed.add(key);
                        List args = new List();
                        List parameters = new List();
                        for(int i = 0; i < getNumParameter(); i++)
                        {
                            args.add(new CastExpr(getParameter(i).type().erasure().createBoundAccess(), new VarAccess((new StringBuilder()).append("p").append(i).toString())));
                            parameters.add(new ParameterDeclaration(erased.getParameter(i).type().erasure(), (new StringBuilder()).append("p").append(i).toString()));
                        }

                        Stmt stmt;
                        if(type().isVoid())
                            stmt = new ExprStmt(createBoundAccess(args));
                        else
                            stmt = new ReturnStmt(createBoundAccess(args));
                        List modifiersList = new List();
                        if(isPublic())
                            modifiersList.add(new soot.JastAddJ.Modifier("public"));
                        else
                        if(isProtected())
                            modifiersList.add(new soot.JastAddJ.Modifier("protected"));
                        else
                        if(isPrivate())
                            modifiersList.add(new soot.JastAddJ.Modifier("private"));
                        MethodDecl bridge = new BridgeMethodDecl(new Modifiers(modifiersList), erased.type().erasure().createBoundAccess(), erased.name(), parameters, getExceptionList().fullCopy(), new Opt(new Block((new List()).add(stmt))));
                        hostType().addBodyDecl(bridge);
                    }
                }
            }
        } while(true);
    }

    public void checkWarnings()
    {
        super.checkWarnings();
        if(!suppressWarnings("unchecked") && !hasAnnotationSafeVarargs() && isVariableArity() && !getParameter(getNumParameter() - 1).type().isReifiable())
            warning("possible heap pollution for variable arity parameter");
    }

    public MethodDecl()
    {
        signature_computed = false;
        type_computed = false;
        usesTypeVariable_computed = false;
        sourceMethodDecl_computed = false;
        sootMethod_computed = false;
        sootRef_computed = false;
        offsetBeforeParameters_computed = false;
        offsetAfterParameters_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[5];
        setChild(new List(), 2);
        setChild(new List(), 3);
        setChild(new Opt(), 4);
    }

    public MethodDecl(Modifiers p0, Access p1, String p2, List p3, List p4, Opt p5)
    {
        signature_computed = false;
        type_computed = false;
        usesTypeVariable_computed = false;
        sourceMethodDecl_computed = false;
        sootMethod_computed = false;
        sootRef_computed = false;
        offsetBeforeParameters_computed = false;
        offsetAfterParameters_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
        setChild(p3, 2);
        setChild(p4, 3);
        setChild(p5, 4);
    }

    public MethodDecl(Modifiers p0, Access p1, Symbol p2, List p3, List p4, Opt p5)
    {
        signature_computed = false;
        type_computed = false;
        usesTypeVariable_computed = false;
        sourceMethodDecl_computed = false;
        sootMethod_computed = false;
        sootRef_computed = false;
        offsetBeforeParameters_computed = false;
        offsetAfterParameters_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setID(p2);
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
        return false;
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

    public void setTypeAccess(Access node)
    {
        setChild(node, 1);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(1);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(1);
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
        setChild(list, 2);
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
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getParameterListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public void setExceptionList(List list)
    {
        setChild(list, 3);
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
        List list = (List)getChild(3);
        list.getNumChild();
        return list;
    }

    public List getExceptionListNoTransform()
    {
        return (List)getChildNoTransform(3);
    }

    public void setBlockOpt(Opt opt)
    {
        setChild(opt, 4);
    }

    public boolean hasBlock()
    {
        return getBlockOpt().getNumChild() != 0;
    }

    public Block getBlock()
    {
        return (Block)getBlockOpt().getChild(0);
    }

    public void setBlock(Block node)
    {
        getBlockOpt().setChild(node, 0);
    }

    public Opt getBlockOpt()
    {
        return (Opt)getChild(4);
    }

    public Opt getBlockOptNoTransform()
    {
        return (Opt)getChildNoTransform(4);
    }

    public void checkModifiers()
    {
        super.checkModifiers();
        if(hostType().isClassDecl())
        {
            if(!hostType().isEnumDecl() && isAbstract() && !hostType().isAbstract())
                error("class must be abstract to include abstract methods");
            if(isAbstract() && isPrivate())
                error("method may not be abstract and private");
            if(isAbstract() && isStatic())
                error("method may not be abstract and static");
            if(isAbstract() && isSynchronized())
                error("method may not be abstract and synchronized");
            if(isAbstract() && isNative())
                error("method may not be abstract and native");
            if(isAbstract() && isStrictfp())
                error("method may not be abstract and strictfp");
            if(isNative() && isStrictfp())
                error("method may not be native and strictfp");
        }
        if(hostType().isInterfaceDecl())
        {
            if(isStatic())
                error((new StringBuilder()).append("interface method ").append(signature()).append(" in ").append(hostType().typeName()).append(" may not be static").toString());
            if(isStrictfp())
                error((new StringBuilder()).append("interface method ").append(signature()).append(" in ").append(hostType().typeName()).append(" may not be strictfp").toString());
            if(isNative())
                error((new StringBuilder()).append("interface method ").append(signature()).append(" in ").append(hostType().typeName()).append(" may not be native").toString());
            if(isSynchronized())
                error((new StringBuilder()).append("interface method ").append(signature()).append(" in ").append(hostType().typeName()).append(" may not be synchronized").toString());
            if(isProtected())
                error((new StringBuilder()).append("interface method ").append(signature()).append(" in ").append(hostType().typeName()).append(" may not be protected").toString());
            if(isPrivate())
                error((new StringBuilder()).append("interface method ").append(signature()).append(" in ").append(hostType().typeName()).append(" may not be private").toString());
            else
            if(isFinal())
                error((new StringBuilder()).append("interface method ").append(signature()).append(" in ").append(hostType().typeName()).append(" may not be final").toString());
        }
    }

    public void jimplify2()
    {
        if(!generate() || sootMethod().hasActiveBody() || sootMethod().getSource() != null && (sootMethod().getSource() instanceof CoffiMethodSource))
            return;
        try
        {
            if(hasBlock() && !hostType().isInterfaceDecl())
            {
                JimpleBody body = Jimple.v().newBody(sootMethod());
                sootMethod().setActiveBody(body);
                Body b = new Body(hostType(), body, this);
                b.setLine(this);
                for(int i = 0; i < getNumParameter(); i++)
                    getParameter(i).jimplify2(b);

                getBlock().jimplify2(b);
                if(type() instanceof VoidType)
                    b.add(Jimple.v().newReturnVoidStmt());
            }
        }
        catch(RuntimeException e)
        {
            System.err.println((new StringBuilder()).append("Error generating ").append(hostType().typeName()).append(": ").append(this).toString());
            throw e;
        }
    }

    private boolean refined_MethodDecl_MethodDecl_moreSpecificThan_MethodDecl(MethodDecl m)
    {
        if(getNumParameter() == 0)
            return false;
        for(int i = 0; i < getNumParameter(); i++)
            if(!getParameter(i).type().instanceOf(m.getParameter(i).type()))
                return false;

        return true;
    }

    private int refined_EmitJimple_MethodDecl_sootTypeModifiers()
    {
        int result = 0;
        if(isPublic())
            result |= 1;
        if(isProtected())
            result |= 4;
        if(isPrivate())
            result |= 2;
        if(isFinal())
            result |= 0x10;
        if(isStatic())
            result |= 8;
        if(isAbstract())
            result |= 0x400;
        if(isSynchronized())
            result |= 0x20;
        if(isStrictfp())
            result |= 0x800;
        if(isNative())
            result |= 0x100;
        return result;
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
        if(isPublic())
            return true;
        if(isProtected())
        {
            if(hostPackage().equals(type.hostPackage()))
                return true;
            return type.withinBodyThatSubclasses(hostType()) != null;
        }
        if(isPrivate())
            return hostType().topLevelType() == type.topLevelType();
        else
            return hostPackage().equals(type.hostPackage());
    }

    public int size()
    {
        ASTNode.State state = state();
        return 1;
    }

    public boolean isEmpty()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean contains(Object o)
    {
        ASTNode.State state = state();
        return this == o;
    }

    public int lineNumber()
    {
        ASTNode.State state = state();
        return getLine(IDstart);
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
        ASTNode.State state = state();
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
            if(i != 0)
                s.append(", ");
            s.append(getParameter(i).type().erasure().typeName());
        }

        s.append(")");
        return s.toString();
    }

    public boolean sameSignature(MethodDecl m)
    {
        ASTNode.State state = state();
        return signature().equals(m.signature());
    }

    public boolean moreSpecificThan(MethodDecl m)
    {
        Object _parameters = m;
        if(moreSpecificThan_MethodDecl_values == null)
            moreSpecificThan_MethodDecl_values = new HashMap(4);
        if(moreSpecificThan_MethodDecl_values.containsKey(_parameters))
            return ((Boolean)moreSpecificThan_MethodDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean moreSpecificThan_MethodDecl_value = moreSpecificThan_compute(m);
        if(isFinal && num == state().boundariesCrossed)
            moreSpecificThan_MethodDecl_values.put(_parameters, Boolean.valueOf(moreSpecificThan_MethodDecl_value));
        return moreSpecificThan_MethodDecl_value;
    }

    private boolean moreSpecificThan_compute(MethodDecl m)
    {
        if(!isVariableArity() && !m.isVariableArity())
            return refined_MethodDecl_MethodDecl_moreSpecificThan_MethodDecl(m);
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

    public boolean overrides(MethodDecl m)
    {
        Object _parameters = m;
        if(overrides_MethodDecl_values == null)
            overrides_MethodDecl_values = new HashMap(4);
        if(overrides_MethodDecl_values.containsKey(_parameters))
            return ((Boolean)overrides_MethodDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean overrides_MethodDecl_value = overrides_compute(m);
        if(isFinal && num == state().boundariesCrossed)
            overrides_MethodDecl_values.put(_parameters, Boolean.valueOf(overrides_MethodDecl_value));
        return overrides_MethodDecl_value;
    }

    private boolean overrides_compute(MethodDecl m)
    {
        return !isStatic() && !m.isPrivate() && m.accessibleFrom(hostType()) && hostType().instanceOf(m.hostType()) && m.signature().equals(signature());
    }

    public boolean hides(MethodDecl m)
    {
        Object _parameters = m;
        if(hides_MethodDecl_values == null)
            hides_MethodDecl_values = new HashMap(4);
        if(hides_MethodDecl_values.containsKey(_parameters))
            return ((Boolean)hides_MethodDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean hides_MethodDecl_value = hides_compute(m);
        if(isFinal && num == state().boundariesCrossed)
            hides_MethodDecl_values.put(_parameters, Boolean.valueOf(hides_MethodDecl_value));
        return hides_MethodDecl_value;
    }

    private boolean hides_compute(MethodDecl m)
    {
        return isStatic() && !m.isPrivate() && m.accessibleFrom(hostType()) && hostType().instanceOf(m.hostType()) && m.signature().equals(signature());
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
        return getModifiers().isPublic() || hostType().isInterfaceDecl();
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

    public boolean isAbstract()
    {
        ASTNode.State state = state();
        return getModifiers().isAbstract() || hostType().isInterfaceDecl();
    }

    public boolean isStatic()
    {
        ASTNode.State state = state();
        return getModifiers().isStatic();
    }

    public boolean isFinal()
    {
        ASTNode.State state = state();
        return getModifiers().isFinal() || hostType().isFinal() || isPrivate();
    }

    public boolean isSynchronized()
    {
        ASTNode.State state = state();
        return getModifiers().isSynchronized();
    }

    public boolean isNative()
    {
        ASTNode.State state = state();
        return getModifiers().isNative();
    }

    public boolean isStrictfp()
    {
        ASTNode.State state = state();
        return getModifiers().isStrictfp();
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getID()).append("]").toString();
    }

    public TypeDecl type()
    {
        if(type_computed)
            return type_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        type_value = type_compute();
        if(isFinal && num == state().boundariesCrossed)
            type_computed = true;
        return type_value;
    }

    private TypeDecl type_compute()
    {
        return getTypeAccess().type();
    }

    public boolean isVoid()
    {
        ASTNode.State state = state();
        return type().isVoid();
    }

    public boolean mayOverrideReturn(MethodDecl m)
    {
        ASTNode.State state = state();
        return type().instanceOf(m.type());
    }

    public boolean annotationMethodOverride()
    {
        ASTNode.State state = state();
        return !hostType().ancestorMethods(signature()).isEmpty();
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

    public boolean usesTypeVariable()
    {
        if(usesTypeVariable_computed)
            return usesTypeVariable_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        usesTypeVariable_value = usesTypeVariable_compute();
        if(isFinal && num == state().boundariesCrossed)
            usesTypeVariable_computed = true;
        return usesTypeVariable_value;
    }

    private boolean usesTypeVariable_compute()
    {
        return getModifiers().usesTypeVariable() || getTypeAccess().usesTypeVariable() || getParameterList().usesTypeVariable() || getExceptionList().usesTypeVariable();
    }

    public MethodDecl sourceMethodDecl()
    {
        if(sourceMethodDecl_computed)
            return sourceMethodDecl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        sourceMethodDecl_value = sourceMethodDecl_compute();
        if(isFinal && num == state().boundariesCrossed)
            sourceMethodDecl_computed = true;
        return sourceMethodDecl_value;
    }

    private MethodDecl sourceMethodDecl_compute()
    {
        return this;
    }

    public boolean visibleTypeParameters()
    {
        ASTNode.State state = state();
        return !isStatic();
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

    public int sootTypeModifiers()
    {
        ASTNode.State state = state();
        int res = refined_EmitJimple_MethodDecl_sootTypeModifiers();
        if(isVariableArity())
            res |= 0x80;
        return res;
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
        for(int i = 0; i < getNumParameter(); i++)
            list.add(getParameter(i).type().getSootType());

        if(hostType().isArrayDecl())
            return typeObject().getSootClassDecl().getMethod(name(), list, type().getSootType());
        else
            return hostType().getSootClassDecl().getMethod(name(), list, type().getSootType());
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
        for(int i = 0; i < getNumParameter(); i++)
            parameters.add(getParameter(i).type().getSootType());

        SootMethodRef ref = Scene.v().makeMethodRef(hostType().getSootClassDecl(), name(), parameters, type().getSootType(), isStatic());
        return ref;
    }

    public int offsetBeforeParameters()
    {
        if(offsetBeforeParameters_computed)
            return offsetBeforeParameters_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        offsetBeforeParameters_value = offsetBeforeParameters_compute();
        if(isFinal && num == state().boundariesCrossed)
            offsetBeforeParameters_computed = true;
        return offsetBeforeParameters_value;
    }

    private int offsetBeforeParameters_compute()
    {
        return 0;
    }

    public int offsetAfterParameters()
    {
        if(offsetAfterParameters_computed)
            return offsetAfterParameters_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        offsetAfterParameters_value = offsetAfterParameters_compute();
        if(isFinal && num == state().boundariesCrossed)
            offsetAfterParameters_computed = true;
        return offsetAfterParameters_value;
    }

    private int offsetAfterParameters_compute()
    {
        if(getNumParameter() == 0)
            return offsetBeforeParameters();
        else
            return getParameter(getNumParameter() - 1).localNum() + getParameter(getNumParameter() - 1).type().variableSize();
    }

    public MethodDecl erasedMethod()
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
        return hasAnnotationSafeVarargs() && (!isVariableArity() || !isFinal() && !isStatic());
    }

    public boolean suppressWarnings(String type)
    {
        ASTNode.State state = state();
        return hasAnnotationSuppressWarnings(type) || withinSuppressWarnings(type);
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

    public MethodDecl unknownMethod()
    {
        ASTNode.State state = state();
        MethodDecl unknownMethod_value = getParent().Define_MethodDecl_unknownMethod(this, null);
        return unknownMethod_value;
    }

    public TypeDecl typeObject()
    {
        ASTNode.State state = state();
        TypeDecl typeObject_value = getParent().Define_TypeDecl_typeObject(this, null);
        return typeObject_value;
    }

    public boolean withinSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        boolean withinSuppressWarnings_String_value = getParent().Define_boolean_withinSuppressWarnings(this, null, s);
        return withinSuppressWarnings_String_value;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBlockOptNoTransform())
            return !v.isFinal() || !v.isClassVariable() && !v.isInstanceVariable() ? isDAbefore(v) : true;
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBlockOptNoTransform())
            return !v.isFinal() || !v.isClassVariable() && !v.isInstanceVariable();
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public boolean Define_boolean_handlesException(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        if(caller == getBlockOptNoTransform())
            return throwsException(exceptionType) || handlesException(exceptionType);
        else
            return getParent().Define_boolean_handlesException(this, caller, exceptionType);
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return parameterDeclaration(name);
        }
        if(caller == getBlockOptNoTransform())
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

    public boolean Define_boolean_mayBeAbstract(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeAbstract(this, caller);
    }

    public boolean Define_boolean_mayBeStatic(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeStatic(this, caller);
    }

    public boolean Define_boolean_mayBeFinal(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeFinal(this, caller);
    }

    public boolean Define_boolean_mayBeSynchronized(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeSynchronized(this, caller);
    }

    public boolean Define_boolean_mayBeNative(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeNative(this, caller);
    }

    public boolean Define_boolean_mayBeStrictfp(ASTNode caller, ASTNode child)
    {
        if(caller == getModifiersNoTransform())
            return true;
        else
            return getParent().Define_boolean_mayBeStrictfp(this, caller);
    }

    public ASTNode Define_ASTNode_enclosingBlock(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockOptNoTransform())
            return this;
        else
            return getParent().Define_ASTNode_enclosingBlock(this, caller);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getExceptionListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        }
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.TYPE_NAME;
        }
        if(caller == getTypeAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public TypeDecl Define_TypeDecl_returnType(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockOptNoTransform())
            return type();
        else
            return getParent().Define_TypeDecl_returnType(this, caller);
    }

    public boolean Define_boolean_inStaticContext(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockOptNoTransform())
            return isStatic();
        else
            return getParent().Define_boolean_inStaticContext(this, caller);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockOptNoTransform())
            return true;
        else
            return getParent().Define_boolean_reachable(this, caller);
    }

    public boolean Define_boolean_isMethodParameter(ASTNode caller, ASTNode child)
    {
        if(caller == getParameterListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return true;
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
            return false;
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
            return name.equals("METHOD");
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
                return offsetBeforeParameters();
            else
                return getParameter(index - 1).localNum() + getParameter(index - 1).type().variableSize();
        } else
        {
            return getParent().Define_int_localNum(this, caller);
        }
    }

    public boolean Define_boolean_enclosedByExceptionHandler(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockOptNoTransform())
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
        return super.rewriteTo();
    }

    public volatile MemberDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    private MethodDecl iterElem;
    public SootMethod sootMethod;
    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected Map accessibleFrom_TypeDecl_values;
    protected Map throwsException_TypeDecl_values;
    protected boolean signature_computed;
    protected String signature_value;
    protected Map moreSpecificThan_MethodDecl_values;
    protected Map overrides_MethodDecl_values;
    protected Map hides_MethodDecl_values;
    protected Map parameterDeclaration_String_values;
    protected boolean type_computed;
    protected TypeDecl type_value;
    protected boolean usesTypeVariable_computed;
    protected boolean usesTypeVariable_value;
    protected boolean sourceMethodDecl_computed;
    protected MethodDecl sourceMethodDecl_value;
    protected boolean sootMethod_computed;
    protected SootMethod sootMethod_value;
    protected boolean sootRef_computed;
    protected SootMethodRef sootRef_value;
    protected boolean offsetBeforeParameters_computed;
    protected int offsetBeforeParameters_value;
    protected boolean offsetAfterParameters_computed;
    protected int offsetAfterParameters_value;
    protected Map handlesException_TypeDecl_values;
}
