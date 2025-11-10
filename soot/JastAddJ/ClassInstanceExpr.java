// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassInstanceExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.*;
import soot.jimple.NullConstant;

// Referenced classes of package soot.JastAddJ:
//            Access, TypeDecl, ConstructorDecl, Opt, 
//            ClassDecl, Variable, VarAccess, ASTNode, 
//            List, Expr, ArrayTypeAccess, ArrayCreationExpr, 
//            ArrayInit, SimpleSet, BodyDecl, Body, 
//            ParameterDeclaration, NameType

public class ClassInstanceExpr extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isDAafterInstance_Variable_values = null;
        computeDAbefore_int_Variable_values = null;
        computeDUbefore_int_Variable_values = null;
        decls_computed = false;
        decls_value = null;
        decl_computed = false;
        decl_value = null;
        localLookupType_String_values = null;
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ClassInstanceExpr clone()
        throws CloneNotSupportedException
    {
        ClassInstanceExpr node = (ClassInstanceExpr)super.clone();
        node.isDAafterInstance_Variable_values = null;
        node.computeDAbefore_int_Variable_values = null;
        node.computeDUbefore_int_Variable_values = null;
        node.decls_computed = false;
        node.decls_value = null;
        node.decl_computed = false;
        node.decl_value = null;
        node.localLookupType_String_values = null;
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ClassInstanceExpr copy()
    {
        try
        {
            ClassInstanceExpr node = clone();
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

    public ClassInstanceExpr fullCopy()
    {
        ClassInstanceExpr tree = copy();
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

    public void accessControl()
    {
        super.accessControl();
        if(type().isAbstract())
            error((new StringBuilder()).append("Can not instantiate abstract class ").append(type().fullName()).toString());
        if(!decl().accessibleFrom(hostType()))
            error((new StringBuilder()).append("constructor ").append(decl().signature()).append(" is not accessible").toString());
    }

    public void exceptionHandling()
    {
        Iterator iterator = decl().getExceptionList().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Access exception = (Access)iterator.next();
            TypeDecl exceptionType = exception.type();
            if(!handlesException(exceptionType))
                error((new StringBuilder()).append("").append(this).append(" may throw uncaught exception ").append(exceptionType.fullName()).append("; it must be caught or declared as being thrown").toString());
        } while(true);
    }

    protected boolean reachedException(TypeDecl catchType)
    {
        ConstructorDecl decl = decl();
        for(int i = 0; i < decl.getNumException(); i++)
        {
            TypeDecl exceptionType = decl.getException(i).type();
            if(catchType.mayCatch(exceptionType))
                return true;
        }

        for(int i = 0; i < getNumArg(); i++)
            if(getArg(i).reachedException(catchType))
                return true;

        return false;
    }

    public SimpleSet keepInnerClasses(SimpleSet c)
    {
        SimpleSet newSet = SimpleSet.emptySet;
        Iterator iter = c.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            TypeDecl t = (TypeDecl)iter.next();
            if(t.isInnerType() && t.isClassDecl())
                newSet = newSet.add(c);
        } while(true);
        return newSet;
    }

    public void refined_NameCheck_ClassInstanceExpr_nameCheck()
    {
        super.nameCheck();
        if(decls().isEmpty())
            error((new StringBuilder()).append("can not instantiate ").append(type().typeName()).append(" no matching constructor found in ").append(type().typeName()).toString());
        else
        if(decls().size() > 1 && validArgs())
        {
            error("several most specific constructors found");
            for(Iterator iter = decls().iterator(); iter.hasNext(); error((new StringBuilder()).append("         ").append(((ConstructorDecl)iter.next()).signature()).toString()));
        }
    }

    public ClassInstanceExpr(Access type, soot.JastAddJ.List args)
    {
        this(type, args, new Opt());
    }

    public void toString(StringBuffer s)
    {
        s.append("new ");
        getAccess().toString(s);
        s.append("(");
        if(getNumArg() > 0)
        {
            getArg(0).toString(s);
            for(int i = 1; i < getNumArg(); i++)
            {
                s.append(", ");
                getArg(i).toString(s);
            }

        }
        s.append(")");
        if(hasTypeDecl())
        {
            TypeDecl decl = getTypeDecl();
            s.append(" {");
            for(int i = 0; i < decl.getNumBodyDecl(); i++)
                if(!(decl.getBodyDecl(i) instanceof ConstructorDecl))
                    decl.getBodyDecl(i).toString(s);

            s.append(typeDeclIndent());
            s.append("}");
        }
    }

    public void typeCheck()
    {
        if(isQualified() && qualifier().isTypeAccess() && !qualifier().type().isUnknown())
            error("*** The expression in a qualified class instance expr must not be a type name");
        if(isQualified() && !type().isInnerClass() && !((ClassDecl)type()).superclass().isInnerClass() && !type().isUnknown())
            error("*** Qualified class instance creation can only instantiate inner classes and their anonymous subclasses");
        if(!type().isClassDecl())
            error((new StringBuilder()).append("*** Can only instantiate classes, which ").append(type().typeName()).append(" is not").toString());
        typeCheckEnclosingInstance();
        typeCheckAnonymousSuperclassEnclosingInstance();
    }

    public void typeCheckEnclosingInstance()
    {
        TypeDecl C = type();
        if(!C.isInnerClass())
            return;
        TypeDecl enclosing = null;
        if(C.isAnonymous())
        {
            if(noEnclosingInstance())
                enclosing = null;
            else
                enclosing = hostType();
        } else
        if(C.isLocalClass())
        {
            if(C.inStaticContext())
                enclosing = null;
            else
            if(noEnclosingInstance())
            {
                enclosing = unknownType();
            } else
            {
                TypeDecl nest;
                for(nest = hostType(); nest != null && !nest.instanceOf(C.enclosingType()); nest = nest.enclosingType());
                enclosing = nest;
            }
        } else
        if(C.isMemberType())
            if(!isQualified())
            {
                if(noEnclosingInstance())
                {
                    error((new StringBuilder()).append("No enclosing instance to initialize ").append(C.typeName()).append(" with").toString());
                    enclosing = unknownType();
                } else
                {
                    TypeDecl nest;
                    for(nest = hostType(); nest != null && !nest.instanceOf(C.enclosingType()); nest = nest.enclosingType());
                    enclosing = nest != null ? nest : unknownType();
                }
            } else
            {
                enclosing = enclosingInstance();
            }
        if(enclosing != null && !enclosing.instanceOf(type().enclosingType()))
        {
            String msg = enclosing != null ? enclosing.typeName() : "None";
            error((new StringBuilder()).append("*** Can not instantiate ").append(type().typeName()).append(" with the enclosing instance ").append(msg).append(" due to incorrect enclosing instance").toString());
        } else
        if(!isQualified() && C.isMemberType() && inExplicitConstructorInvocation() && enclosing == hostType())
            error((new StringBuilder()).append("*** The innermost enclosing instance of type ").append(enclosing.typeName()).append(" is this which is not yet initialized here.").toString());
    }

    public void typeCheckAnonymousSuperclassEnclosingInstance()
    {
        if(type().isAnonymous() && ((ClassDecl)type()).superclass().isInnerType())
        {
            TypeDecl S = ((ClassDecl)type()).superclass();
            if(S.isLocalClass())
            {
                if(!S.inStaticContext())
                    if(noEnclosingInstance())
                        error((new StringBuilder()).append("*** No enclosing instance to class ").append(type().typeName()).append(" due to static context").toString());
                    else
                    if(inExplicitConstructorInvocation())
                        error((new StringBuilder()).append("*** No enclosing instance to superclass ").append(S.typeName()).append(" of ").append(type().typeName()).append(" since this is not initialized yet").toString());
            } else
            if(S.isMemberType() && !isQualified())
                if(noEnclosingInstance())
                {
                    error((new StringBuilder()).append("*** No enclosing instance to class ").append(type().typeName()).append(" due to static context").toString());
                } else
                {
                    TypeDecl nest;
                    for(nest = hostType(); nest != null && !nest.instanceOf(S.enclosingType()); nest = nest.enclosingType());
                    if(nest == null)
                        error((new StringBuilder()).append("*** No enclosing instance to superclass ").append(S.typeName()).append(" of ").append(type().typeName()).toString());
                    else
                    if(inExplicitConstructorInvocation())
                        error((new StringBuilder()).append("*** No enclosing instance to superclass ").append(S.typeName()).append(" of ").append(type().typeName()).append(" since this is not initialized yet").toString());
                }
        }
    }

    public void checkModifiers()
    {
        if(decl().isDeprecated() && !withinDeprecatedAnnotation() && hostType().topLevelType() != decl().hostType().topLevelType() && !withinSuppressWarnings("deprecation"))
            warning((new StringBuilder()).append(decl().signature()).append(" in ").append(decl().hostType().typeName()).append(" has been deprecated").toString());
    }

    public void addEnclosingVariables()
    {
        if(!addEnclosingVariables)
            return;
        addEnclosingVariables = false;
        decl().addEnclosingVariables();
        Variable v;
        for(Iterator iter = decl().hostType().enclosingVariables().iterator(); iter.hasNext(); getArgList().add(new VarAccess(v.name())))
            v = (Variable)iter.next();

    }

    public void refined_Transformations_ClassInstanceExpr_transformation()
    {
        addEnclosingVariables();
        if(decl().isPrivate() && type() != hostType())
            decl().createAccessor();
        super.transformation();
    }

    private Value emitLocalEnclosing(Body b, TypeDecl localClass)
    {
        if(!localClass.inStaticContext())
            return emitThis(b, localClass.enclosingType());
        else
            throw new Error("Not implemented");
    }

    private Value emitInnerMemberEnclosing(Body b, TypeDecl innerClass)
    {
        if(hasPrevExpr())
        {
            Local base = asLocal(b, prevExpr().eval(b));
            b.setLine(this);
            b.add(b.newInvokeStmt(b.newVirtualInvokeExpr(base, Scene.v().getMethod("<java.lang.Object: java.lang.Class getClass()>").makeRef(), this), this));
            return base;
        }
        TypeDecl enclosing;
        for(enclosing = hostType(); !enclosing.hasType(innerClass.name()); enclosing = enclosing.enclosingType());
        return emitThis(b, enclosing);
    }

    public Value eval(Body b)
    {
        Local local = asLocal(b, b.newNewExpr(type().sootRef(), this));
        ArrayList list = new ArrayList();
        if(type().isAnonymous())
        {
            if(type().isAnonymousInNonStaticContext())
                list.add(asImmediate(b, b.emitThis(hostType())));
            ClassDecl C = (ClassDecl)type();
            TypeDecl S = C.superclass();
            if(S.isLocalClass())
            {
                if(!type().inStaticContext())
                    list.add(asImmediate(b, emitLocalEnclosing(b, S)));
            } else
            if(S.isInnerType())
                list.add(asImmediate(b, emitInnerMemberEnclosing(b, S)));
        } else
        if(type().isLocalClass())
        {
            if(!type().inStaticContext())
                list.add(asImmediate(b, emitLocalEnclosing(b, type())));
        } else
        if(type().isInnerType())
            list.add(asImmediate(b, emitInnerMemberEnclosing(b, type())));
        for(int i = 0; i < getNumArg(); i++)
            list.add(asImmediate(b, getArg(i).type().emitCastTo(b, getArg(i), decl().getParameter(i).type())));

        if(decl().isPrivate() && type() != hostType())
        {
            list.add(asImmediate(b, NullConstant.v()));
            b.setLine(this);
            b.add(b.newInvokeStmt(b.newSpecialInvokeExpr(local, decl().createAccessor().sootRef(), list, this), this));
            return local;
        } else
        {
            b.setLine(this);
            b.add(b.newInvokeStmt(b.newSpecialInvokeExpr(local, decl().sootRef(), list, this), this));
            return local;
        }
    }

    public void collectTypesToSignatures(Collection set)
    {
        super.collectTypesToSignatures(set);
        addDependencyIfNeeded(set, decl().erasedConstructor().hostType());
    }

    public ClassInstanceExpr()
    {
        addEnclosingVariables = true;
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new soot.JastAddJ.List(), 1);
        setChild(new Opt(), 2);
    }

    public ClassInstanceExpr(Access p0, soot.JastAddJ.List p1, Opt p2)
    {
        addEnclosingVariables = true;
        decls_computed = false;
        decl_computed = false;
        type_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setChild(p2, 2);
    }

    protected int numChildren()
    {
        return 3;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setAccess(Access node)
    {
        setChild(node, 0);
    }

    public Access getAccess()
    {
        return (Access)getChild(0);
    }

    public Access getAccessNoTransform()
    {
        return (Access)getChildNoTransform(0);
    }

    public void setArgList(soot.JastAddJ.List list)
    {
        setChild(list, 1);
    }

    public int getNumArg()
    {
        return getArgList().getNumChild();
    }

    public int getNumArgNoTransform()
    {
        return getArgListNoTransform().getNumChildNoTransform();
    }

    public Expr getArg(int i)
    {
        return (Expr)getArgList().getChild(i);
    }

    public void addArg(Expr node)
    {
        soot.JastAddJ.List list = parent != null && state != null ? getArgList() : getArgListNoTransform();
        list.addChild(node);
    }

    public void addArgNoTransform(Expr node)
    {
        soot.JastAddJ.List list = getArgListNoTransform();
        list.addChild(node);
    }

    public void setArg(Expr node, int i)
    {
        soot.JastAddJ.List list = getArgList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getArgs()
    {
        return getArgList();
    }

    public soot.JastAddJ.List getArgsNoTransform()
    {
        return getArgListNoTransform();
    }

    public soot.JastAddJ.List getArgList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(1);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getArgListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(1);
    }

    public void setTypeDeclOpt(Opt opt)
    {
        setChild(opt, 2);
    }

    public boolean hasTypeDecl()
    {
        return getTypeDeclOpt().getNumChild() != 0;
    }

    public TypeDecl getTypeDecl()
    {
        return (TypeDecl)getTypeDeclOpt().getChild(0);
    }

    public void setTypeDecl(TypeDecl node)
    {
        getTypeDeclOpt().setChild(node, 0);
    }

    public Opt getTypeDeclOpt()
    {
        return (Opt)getChild(2);
    }

    public Opt getTypeDeclOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
    }

    public void nameCheck()
    {
        if(getAccess().type().isEnumDecl() && !enclosingBodyDecl().isEnumConstant())
            error("enum types may not be instantiated explicitly");
        else
            refined_NameCheck_ClassInstanceExpr_nameCheck();
    }

    public void transformation()
    {
        if(decl().isVariableArity() && !invokesVariableArityAsArray())
        {
            soot.JastAddJ.List list = new soot.JastAddJ.List();
            for(int i = 0; i < decl().getNumParameter() - 1; i++)
                list.add(getArg(i).fullCopy());

            soot.JastAddJ.List last = new soot.JastAddJ.List();
            for(int i = decl().getNumParameter() - 1; i < getNumArg(); i++)
                last.add(getArg(i).fullCopy());

            Access typeAccess = decl().lastParameter().type().elementType().createQualifiedAccess();
            for(int i = 0; i < decl().lastParameter().type().dimension(); i++)
                typeAccess = new ArrayTypeAccess(typeAccess);

            list.add(new ArrayCreationExpr(typeAccess, new Opt(new ArrayInit(last))));
            setArgList(list);
        }
        refined_Transformations_ClassInstanceExpr_transformation();
    }

    public boolean isDAafterInstance(Variable v)
    {
        Object _parameters = v;
        if(isDAafterInstance_Variable_values == null)
            isDAafterInstance_Variable_values = new HashMap(4);
        if(isDAafterInstance_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafterInstance_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafterInstance_Variable_value = isDAafterInstance_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafterInstance_Variable_values.put(_parameters, Boolean.valueOf(isDAafterInstance_Variable_value));
        return isDAafterInstance_Variable_value;
    }

    private boolean isDAafterInstance_compute(Variable v)
    {
        if(getNumArg() == 0)
            return isDAbefore(v);
        else
            return getArg(getNumArg() - 1).isDAafter(v);
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return isDAafterInstance(v);
    }

    public boolean computeDAbefore(int i, Variable v)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(Integer.valueOf(i));
        _parameters.add(v);
        if(computeDAbefore_int_Variable_values == null)
            computeDAbefore_int_Variable_values = new HashMap(4);
        if(computeDAbefore_int_Variable_values.containsKey(_parameters))
            return ((Boolean)computeDAbefore_int_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean computeDAbefore_int_Variable_value = computeDAbefore_compute(i, v);
        if(isFinal && num == state().boundariesCrossed)
            computeDAbefore_int_Variable_values.put(_parameters, Boolean.valueOf(computeDAbefore_int_Variable_value));
        return computeDAbefore_int_Variable_value;
    }

    private boolean computeDAbefore_compute(int i, Variable v)
    {
        return i != 0 ? getArg(i - 1).isDAafter(v) : isDAbefore(v);
    }

    public boolean isDUafterInstance(Variable v)
    {
        ASTNode.State state = state();
        if(getNumArg() == 0)
            return isDUbefore(v);
        else
            return getArg(getNumArg() - 1).isDUafter(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return isDUafterInstance(v);
    }

    public boolean computeDUbefore(int i, Variable v)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(Integer.valueOf(i));
        _parameters.add(v);
        if(computeDUbefore_int_Variable_values == null)
            computeDUbefore_int_Variable_values = new HashMap(4);
        if(computeDUbefore_int_Variable_values.containsKey(_parameters))
            return ((Boolean)computeDUbefore_int_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean computeDUbefore_int_Variable_value = computeDUbefore_compute(i, v);
        if(isFinal && num == state().boundariesCrossed)
            computeDUbefore_int_Variable_values.put(_parameters, Boolean.valueOf(computeDUbefore_int_Variable_value));
        return computeDUbefore_int_Variable_value;
    }

    private boolean computeDUbefore_compute(int i, Variable v)
    {
        return i != 0 ? getArg(i - 1).isDUafter(v) : isDUbefore(v);
    }

    public boolean applicableAndAccessible(ConstructorDecl decl)
    {
        ASTNode.State state = state();
        return decl.applicable(getArgList()) && decl.accessibleFrom(hostType()) && (!decl.isProtected() || hasTypeDecl() || decl.hostPackage().equals(hostPackage()));
    }

    public SimpleSet decls()
    {
        if(decls_computed)
            return decls_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decls_value = decls_compute();
        if(isFinal && num == state().boundariesCrossed)
            decls_computed = true;
        return decls_value;
    }

    private SimpleSet decls_compute()
    {
        TypeDecl typeDecl = hasTypeDecl() ? getTypeDecl() : getAccess().type();
        return chooseConstructor(typeDecl.constructors(), getArgList());
    }

    public ConstructorDecl decl()
    {
        if(decl_computed)
            return decl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decl_value = decl_compute();
        if(isFinal && num == state().boundariesCrossed)
            decl_computed = true;
        return decl_value;
    }

    private ConstructorDecl decl_compute()
    {
        SimpleSet decls = decls();
        if(decls.size() == 1)
            return (ConstructorDecl)decls.iterator().next();
        else
            return unknownConstructor();
    }

    public SimpleSet qualifiedLookupType(String name)
    {
        ASTNode.State state = state();
        SimpleSet c = keepAccessibleTypes(type().memberTypes(name));
        if(!c.isEmpty())
            return c;
        if(type().name().equals(name))
            return SimpleSet.emptySet.add(type());
        else
            return SimpleSet.emptySet;
    }

    public SimpleSet localLookupType(String name)
    {
        Object _parameters = name;
        if(localLookupType_String_values == null)
            localLookupType_String_values = new HashMap(4);
        if(localLookupType_String_values.containsKey(_parameters))
            return (SimpleSet)localLookupType_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet localLookupType_String_value = localLookupType_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            localLookupType_String_values.put(_parameters, localLookupType_String_value);
        return localLookupType_String_value;
    }

    private SimpleSet localLookupType_compute(String name)
    {
        if(hasTypeDecl() && getTypeDecl().name().equals(name))
            return SimpleSet.emptySet.add(getTypeDecl());
        else
            return SimpleSet.emptySet;
    }

    public boolean validArgs()
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumArg(); i++)
            if(getArg(i).type().isUnknown())
                return false;

        return true;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.EXPRESSION_NAME;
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
        return hasTypeDecl() ? getTypeDecl() : getAccess().type();
    }

    public boolean noEnclosingInstance()
    {
        ASTNode.State state = state();
        return isQualified() ? qualifier().staticContextQualifier() : inStaticContext();
    }

    public int arity()
    {
        ASTNode.State state = state();
        return getNumArg();
    }

    public boolean invokesVariableArityAsArray()
    {
        ASTNode.State state = state();
        if(!decl().isVariableArity())
            return false;
        if(arity() != decl().arity())
            return false;
        else
            return getArg(getNumArg() - 1).type().methodInvocationConversionTo(decl().lastParameter().type());
    }

    public boolean handlesException(TypeDecl exceptionType)
    {
        ASTNode.State state = state();
        boolean handlesException_TypeDecl_value = getParent().Define_boolean_handlesException(this, null, exceptionType);
        return handlesException_TypeDecl_value;
    }

    public TypeDecl typeObject()
    {
        ASTNode.State state = state();
        TypeDecl typeObject_value = getParent().Define_TypeDecl_typeObject(this, null);
        return typeObject_value;
    }

    public ConstructorDecl unknownConstructor()
    {
        ASTNode.State state = state();
        ConstructorDecl unknownConstructor_value = getParent().Define_ConstructorDecl_unknownConstructor(this, null);
        return unknownConstructor_value;
    }

    public String typeDeclIndent()
    {
        ASTNode.State state = state();
        String typeDeclIndent_value = getParent().Define_String_typeDeclIndent(this, null);
        return typeDeclIndent_value;
    }

    public TypeDecl enclosingInstance()
    {
        ASTNode.State state = state();
        TypeDecl enclosingInstance_value = getParent().Define_TypeDecl_enclosingInstance(this, null);
        return enclosingInstance_value;
    }

    public boolean inExplicitConstructorInvocation()
    {
        ASTNode.State state = state();
        boolean inExplicitConstructorInvocation_value = getParent().Define_boolean_inExplicitConstructorInvocation(this, null);
        return inExplicitConstructorInvocation_value;
    }

    public TypeDecl Define_TypeDecl_superType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeDeclOptNoTransform())
            return getAccess().type();
        else
            return getParent().Define_TypeDecl_superType(this, caller);
    }

    public ConstructorDecl Define_ConstructorDecl_constructorDecl(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeDeclOptNoTransform())
        {
            Collection c = getAccess().type().constructors();
            SimpleSet maxSpecific = chooseConstructor(c, getArgList());
            if(maxSpecific.size() == 1)
                return (ConstructorDecl)maxSpecific.iterator().next();
            else
                return unknownConstructor();
        } else
        {
            return getParent().Define_ConstructorDecl_constructorDecl(this, caller);
        }
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getTypeDeclOptNoTransform())
            return isDAafterInstance(v);
        if(caller == getArgListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return computeDAbefore(i, v);
        } else
        {
            return getParent().Define_boolean_isDAbefore(this, caller, v);
        }
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getArgListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            return computeDUbefore(i, v);
        } else
        {
            return getParent().Define_boolean_isDUbefore(this, caller, v);
        }
    }

    public boolean Define_boolean_hasPackage(ASTNode caller, ASTNode child, String packageName)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().hasPackage(packageName);
        } else
        {
            return getParent().Define_boolean_hasPackage(this, caller, packageName);
        }
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getTypeDeclOptNoTransform())
        {
            SimpleSet c = localLookupType(name);
            if(!c.isEmpty())
                return c;
            c = lookupType(name);
            if(!c.isEmpty())
                return c;
            else
                return unqualifiedScope().lookupType(name);
        }
        if(caller == getAccessNoTransform())
        {
            SimpleSet c = lookupType(name);
            if(c.size() == 1 && isQualified())
                c = keepInnerClasses(c);
            return c;
        }
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupType(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupType(this, caller, name);
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return unqualifiedScope().lookupVariable(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
        }
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getArgListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.EXPRESSION_NAME;
        }
        if(caller == getTypeDeclOptNoTransform())
            return NameType.TYPE_NAME;
        if(caller == getAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public boolean Define_boolean_isAnonymous(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeDeclOptNoTransform())
            return true;
        else
            return getParent().Define_boolean_isAnonymous(this, caller);
    }

    public boolean Define_boolean_isMemberType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeDeclOptNoTransform())
            return false;
        else
            return getParent().Define_boolean_isMemberType(this, caller);
    }

    public TypeDecl Define_TypeDecl_hostType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeDeclOptNoTransform())
            return hostType();
        else
            return getParent().Define_TypeDecl_hostType(this, caller);
    }

    public boolean Define_boolean_inStaticContext(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeDeclOptNoTransform())
            return isQualified() ? qualifier().staticContextQualifier() : inStaticContext();
        else
            return getParent().Define_boolean_inStaticContext(this, caller);
    }

    public ClassInstanceExpr Define_ClassInstanceExpr_getClassInstanceExpr(ASTNode caller, ASTNode child)
    {
        if(caller == getAccessNoTransform())
            return this;
        else
            return getParent().Define_ClassInstanceExpr_getClassInstanceExpr(this, caller);
    }

    public boolean Define_boolean_isAnonymousDecl(ASTNode caller, ASTNode child)
    {
        if(caller == getAccessNoTransform())
            return hasTypeDecl();
        else
            return getParent().Define_boolean_isAnonymousDecl(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Access clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Expr clone()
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

    protected boolean addEnclosingVariables;
    protected Map isDAafterInstance_Variable_values;
    protected Map computeDAbefore_int_Variable_values;
    protected Map computeDUbefore_int_Variable_values;
    protected boolean decls_computed;
    protected SimpleSet decls_value;
    protected boolean decl_computed;
    protected ConstructorDecl decl_value;
    protected Map localLookupType_String_values;
    protected boolean type_computed;
    protected TypeDecl type_value;
}
