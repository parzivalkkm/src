// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VarAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.*;

// Referenced classes of package soot.JastAddJ:
//            Access, VariableDeclaration, FieldDeclaration, SwitchStmt, 
//            ConstructorDecl, InstanceInitializer, StaticInitializer, Variable, 
//            Program, BodyDecl, ParameterDeclaration, AssignSimpleExpr, 
//            EnumConstant, ASTNode, TypeDecl, Body, 
//            SimpleSet, Expr, MethodDecl, Stmt, 
//            NameType, EnumDecl, Constant, TryStmt

public class VarAccess extends Access
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
        isDAafter_Variable_values = null;
        decls_computed = false;
        decls_value = null;
        decl_computed = false;
        decl_value = null;
        isFieldAccess_computed = false;
        type_computed = false;
        type_value = null;
        base_Body_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public VarAccess clone()
        throws CloneNotSupportedException
    {
        VarAccess node = (VarAccess)super.clone();
        node.isConstant_visited = -1;
        node.isConstant_computed = false;
        node.isConstant_initialized = false;
        node.isDAafter_Variable_values = null;
        node.decls_computed = false;
        node.decls_value = null;
        node.decl_computed = false;
        node.decl_value = null;
        node.isFieldAccess_computed = false;
        node.type_computed = false;
        node.type_value = null;
        node.base_Body_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public VarAccess copy()
    {
        try
        {
            VarAccess node = clone();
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

    public VarAccess fullCopy()
    {
        VarAccess tree = copy();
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

    public void definiteAssignment()
    {
        if(isSource())
            if(decl() instanceof VariableDeclaration)
            {
                VariableDeclaration v = (VariableDeclaration)decl();
                if(!v.isValue())
                    if(v.isBlankFinal())
                    {
                        if(!isDAbefore(v))
                            error((new StringBuilder()).append("Final variable ").append(v.name()).append(" is not assigned before used").toString());
                    } else
                    if(!isDAbefore(v))
                        error((new StringBuilder()).append("Local variable ").append(v.name()).append(" is not assigned before used").toString());
            } else
            if((decl() instanceof FieldDeclaration) && !isQualified())
            {
                FieldDeclaration f = (FieldDeclaration)decl();
                if(f.isFinal() && !f.hasInit() && !isDAbefore(f))
                    error((new StringBuilder()).append("Final field ").append(f).append(" is not assigned before used").toString());
            }
        if(isDest())
        {
            Variable v = decl();
            if(v.isFinal() && v.isBlank() && !hostType().instanceOf(v.hostType()))
                error("The final variable is not a blank final in this context, so it may not be assigned.");
            else
            if(v.isFinal() && isQualified() && (!qualifier().isThisAccess() || ((Access)qualifier()).isQualified()))
                error((new StringBuilder()).append("the blank final field ").append(v.name()).append(" may only be assigned by simple name").toString());
            else
            if(v instanceof VariableDeclaration)
            {
                VariableDeclaration var = (VariableDeclaration)v;
                if(!var.isValue() && (var.getParent().getParent().getParent() instanceof SwitchStmt) && var.isFinal())
                {
                    if(!isDUbefore(var))
                        error((new StringBuilder()).append("Final variable ").append(var.name()).append(" may only be assigned once").toString());
                } else
                if(var.isValue())
                {
                    if(var.hasInit() || !isDUbefore(var))
                        error((new StringBuilder()).append("Final variable ").append(var.name()).append(" may only be assigned once").toString());
                } else
                if(var.isBlankFinal() && (var.hasInit() || !isDUbefore(var)))
                    error((new StringBuilder()).append("Final variable ").append(var.name()).append(" may only be assigned once").toString());
                if(var.isFinal() && !var.hasInit())
                    if(isDUbefore(var));
            } else
            if(v instanceof FieldDeclaration)
            {
                FieldDeclaration f = (FieldDeclaration)v;
                if(f.isFinal())
                    if(f.hasInit())
                    {
                        error((new StringBuilder()).append("initialized field ").append(f.name()).append(" can not be assigned").toString());
                    } else
                    {
                        BodyDecl bodyDecl = enclosingBodyDecl();
                        if(!(bodyDecl instanceof ConstructorDecl) && !(bodyDecl instanceof InstanceInitializer) && !(bodyDecl instanceof StaticInitializer) && !(bodyDecl instanceof FieldDeclaration))
                            error((new StringBuilder()).append("final field ").append(f.name()).append(" may only be assigned in constructors and initializers").toString());
                        else
                        if(!isDUbefore(f))
                            error((new StringBuilder()).append("Final field ").append(f.name()).append(" may only be assigned once").toString());
                    }
            } else
            if(v.isParameter() && v.isFinal())
                error((new StringBuilder()).append("Final parameter ").append(v.name()).append(" may not be assigned").toString());
        }
    }

    protected boolean checkDUeverywhere(Variable v)
    {
        if(isDest() && decl() == v)
            return false;
        else
            return super.checkDUeverywhere(v);
    }

    public void nameCheck()
    {
        if(decls().isEmpty() && (!isQualified() || !qualifier().type().isUnknown() || qualifier().isPackageAccess()))
            error((new StringBuilder()).append("no field named ").append(name()).append(" is accessible").toString());
        if(decls().size() > 1)
        {
            StringBuffer s = new StringBuffer();
            s.append((new StringBuilder()).append("several fields named ").append(name()).toString());
            Variable v;
            for(Iterator iter = decls().iterator(); iter.hasNext(); s.append((new StringBuilder()).append("\n    ").append(v.type().typeName()).append(".").append(v.name()).append(" declared in ").append(v.hostType().typeName()).toString()))
                v = (Variable)iter.next();

            error(s.toString());
        }
        if(inExplicitConstructorInvocation() && !isQualified() && decl().isInstanceVariable() && hostType() == decl().hostType())
            error((new StringBuilder()).append("instance variable ").append(name()).append(" may not be accessed in an explicit constructor invocation").toString());
        Variable v = decl();
        if(!v.isFinal() && !v.isClassVariable() && !v.isInstanceVariable() && v.hostType() != hostType())
            error("A parameter/variable used but not declared in an inner class must be declared final");
        if((decl().isInstanceVariable() || decl().isClassVariable()) && !isQualified() && hostType() != null && !hostType().declaredBeforeUse(decl(), this) && inSameInitializer() && !simpleAssignment() && inDeclaringClass())
        {
            BodyDecl b = closestBodyDecl(hostType());
            error((new StringBuilder()).append("variable ").append(decl().name()).append(" is used in ").append(b).append(" before it is declared").toString());
        }
    }

    public BodyDecl closestBodyDecl(TypeDecl t)
    {
        ASTNode node;
        for(node = this; !(node.getParent().getParent() instanceof Program) && node.getParent().getParent() != t; node = node.getParent());
        if(node instanceof BodyDecl)
            return (BodyDecl)node;
        else
            return null;
    }

    public VarAccess(String name, int start, int end)
    {
        this(name);
        this.start = IDstart = start;
        this.end = IDend = end;
    }

    public void toString(StringBuffer s)
    {
        s.append(name());
    }

    public void checkModifiers()
    {
        if(decl() instanceof FieldDeclaration)
        {
            FieldDeclaration f = (FieldDeclaration)decl();
            if(f.isDeprecated() && !withinDeprecatedAnnotation() && hostType().topLevelType() != f.hostType().topLevelType() && !withinSuppressWarnings("deprecation"))
                warning((new StringBuilder()).append(f.name()).append(" in ").append(f.hostType().typeName()).append(" has been deprecated").toString());
        }
    }

    protected void checkEnum(EnumDecl enumDecl)
    {
        super.checkEnum(enumDecl);
        if(decl().isStatic() && decl().hostType() == enumDecl && !isConstant())
            error("may not reference a static field of an enum type from here");
    }

    private TypeDecl refined_InnerClasses_VarAccess_fieldQualifierType()
    {
        if(hasPrevExpr())
            return prevExpr().type();
        TypeDecl typeDecl;
        for(typeDecl = hostType(); typeDecl != null && !typeDecl.hasField(name()); typeDecl = typeDecl.enclosingType());
        if(typeDecl != null)
            return typeDecl;
        else
            return decl().hostType();
    }

    public void collectEnclosingVariables(HashSet set, TypeDecl typeDecl)
    {
        Variable v = decl();
        if(!v.isInstanceVariable() && !v.isClassVariable() && v.hostType() == typeDecl)
            set.add(v);
        super.collectEnclosingVariables(set, typeDecl);
    }

    public void transformation()
    {
        Variable v = decl();
        if(v instanceof FieldDeclaration)
        {
            FieldDeclaration f = (FieldDeclaration)v;
            if(requiresAccessor())
            {
                TypeDecl typeDecl = fieldQualifierType();
                if(isSource())
                    f.createAccessor(typeDecl);
                if(isDest())
                    f.createAccessorWrite(typeDecl);
            }
        }
        super.transformation();
    }

    public Value refined_Expressions_VarAccess_eval(Body b)
    {
        Variable v = decl();
        if(v instanceof VariableDeclaration)
        {
            VariableDeclaration decl = (VariableDeclaration)v;
            if(decl.hostType() == hostType())
                return decl.local;
            else
                return emitLoadLocalInNestedClass(b, decl);
        }
        if(v instanceof ParameterDeclaration)
        {
            ParameterDeclaration decl = (ParameterDeclaration)v;
            if(decl.hostType() == hostType())
                return decl.local;
            else
                return emitLoadLocalInNestedClass(b, decl);
        }
        if(v instanceof FieldDeclaration)
        {
            FieldDeclaration f = (FieldDeclaration)v;
            if(f.hostType().isArrayDecl() && f.name().equals("length"))
                return b.newLengthExpr(asImmediate(b, createLoadQualifier(b)), this);
            if(f.isStatic())
            {
                if(isQualified() && !qualifier().isTypeAccess())
                    b.newTemp(qualifier().eval(b));
                if(requiresAccessor())
                {
                    ArrayList list = new ArrayList();
                    return b.newStaticInvokeExpr(f.createAccessor(fieldQualifierType()).sootRef(), list, this);
                } else
                {
                    return b.newStaticFieldRef(sootRef(), this);
                }
            }
            if(requiresAccessor())
            {
                Local base = base(b);
                ArrayList list = new ArrayList();
                list.add(base);
                return b.newStaticInvokeExpr(f.createAccessor(fieldQualifierType()).sootRef(), list, this);
            } else
            {
                Local base = createLoadQualifier(b);
                return b.newInstanceFieldRef(base, sootRef(), this);
            }
        } else
        {
            return super.eval(b);
        }
    }

    public Value refined_Expressions_VarAccess_emitStore(Body b, Value lvalue, Value rvalue, ASTNode location)
    {
        Variable v = decl();
        if(v instanceof FieldDeclaration)
        {
            FieldDeclaration f = (FieldDeclaration)v;
            if(requiresAccessor())
                if(f.isStatic())
                {
                    ArrayList list = new ArrayList();
                    list.add(rvalue);
                    return asLocal(b, b.newStaticInvokeExpr(f.createAccessorWrite(fieldQualifierType()).sootRef(), list, location));
                } else
                {
                    Local base = base(b);
                    ArrayList list = new ArrayList();
                    list.add(base);
                    list.add(asLocal(b, rvalue, lvalue.getType()));
                    return asLocal(b, b.newStaticInvokeExpr(f.createAccessorWrite(fieldQualifierType()).sootRef(), list, location));
                }
        }
        return super.emitStore(b, lvalue, rvalue, location);
    }

    public void collectTypesToSignatures(Collection set)
    {
        super.collectTypesToSignatures(set);
        if(decl() instanceof FieldDeclaration)
            addDependencyIfNeeded(set, fieldQualifierType());
    }

    public VarAccess()
    {
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
        decls_computed = false;
        decl_computed = false;
        isFieldAccess_computed = false;
        type_computed = false;
    }

    public void init$Children()
    {
    }

    public VarAccess(String p0)
    {
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
        decls_computed = false;
        decl_computed = false;
        isFieldAccess_computed = false;
        type_computed = false;
        setID(p0);
    }

    public VarAccess(Symbol p0)
    {
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
        decls_computed = false;
        decl_computed = false;
        isFieldAccess_computed = false;
        type_computed = false;
        setID(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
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

    protected TypeDecl refined_GenericsCodegen_VarAccess_fieldQualifierType()
    {
        TypeDecl typeDecl = refined_InnerClasses_VarAccess_fieldQualifierType();
        return typeDecl != null ? typeDecl.erasure() : null;
    }

    public Value eval(Body b)
    {
        Variable v = decl();
        if(v instanceof FieldDeclaration)
        {
            FieldDeclaration f = ((FieldDeclaration)v).erasedField();
            if(f.hostType().isArrayDecl() && f.name().equals("length"))
                return b.newLengthExpr(asImmediate(b, createLoadQualifier(b)), this);
            Value result;
            if(f.isStatic())
            {
                if(isQualified() && !qualifier().isTypeAccess())
                    b.newTemp(qualifier().eval(b));
                if(requiresAccessor())
                {
                    ArrayList list = new ArrayList();
                    result = b.newStaticInvokeExpr(f.createAccessor(fieldQualifierType().erasure()).sootRef(), list, this);
                } else
                {
                    result = b.newStaticFieldRef(sootRef(), this);
                }
            } else
            if(requiresAccessor())
            {
                Local base = base(b);
                ArrayList list = new ArrayList();
                list.add(base);
                result = b.newStaticInvokeExpr(f.createAccessor(fieldQualifierType().erasure()).sootRef(), list, this);
            } else
            {
                Local base = createLoadQualifier(b);
                result = b.newInstanceFieldRef(base, sootRef(), this);
            }
            if(f.type() != v.type())
                result = f.type().emitCastTo(b, result, v.type(), this);
            return result;
        } else
        {
            return refined_Expressions_VarAccess_eval(b);
        }
    }

    private SootFieldRef sootRef()
    {
        FieldDeclaration decl = ((FieldDeclaration)decl()).erasedField();
        SootFieldRef ref = Scene.v().makeFieldRef(fieldQualifierType().getSootClassDecl(), decl.name(), decl.type().getSootType(), decl.isStatic());
        return ref;
    }

    public Value emitStore(Body b, Value lvalue, Value rvalue, ASTNode location)
    {
        Variable v = decl();
        if(v instanceof FieldDeclaration)
        {
            FieldDeclaration f = ((FieldDeclaration)v).erasedField();
            if(requiresAccessor())
                if(f.isStatic())
                {
                    ArrayList list = new ArrayList();
                    list.add(rvalue);
                    return asLocal(b, b.newStaticInvokeExpr(f.createAccessorWrite(fieldQualifierType().erasure()).sootRef(), list, this));
                } else
                {
                    Local base = base(b);
                    ArrayList list = new ArrayList();
                    list.add(base);
                    list.add(asLocal(b, rvalue, lvalue.getType()));
                    return asLocal(b, b.newStaticInvokeExpr(f.createAccessorWrite(fieldQualifierType().erasure()).sootRef(), list, this));
                }
        }
        return refined_Expressions_VarAccess_emitStore(b, lvalue, rvalue, location);
    }

    public Local createLoadQualifier(Body b)
    {
        Variable v = decl();
        if(v instanceof FieldDeclaration)
        {
            FieldDeclaration f = ((FieldDeclaration)v).erasedField();
            if(hasPrevExpr())
            {
                Local qualifier = asLocal(b, prevExpr().eval(b));
                return qualifier;
            }
            if(f.isInstanceVariable())
                return emitThis(b, fieldQualifierType().erasure());
        }
        throw new Error((new StringBuilder()).append("createLoadQualifier not supported for ").append(v.getClass().getName()).toString());
    }

    protected TypeDecl fieldQualifierType()
    {
        TypeDecl typeDecl = refined_GenericsCodegen_VarAccess_fieldQualifierType();
        if(typeDecl != null)
            return typeDecl;
        else
            return decl().hostType();
    }

    public Constant constant()
    {
        ASTNode.State state = state();
        return type().cast(decl().getInit().constant());
    }

    public boolean isConstant()
    {
        if(isConstant_computed)
            return isConstant_value;
        ASTNode.State state = state();
        if(!isConstant_initialized)
        {
            isConstant_initialized = true;
            isConstant_value = false;
        }
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            do
            {
                isConstant_visited = state.CIRCLE_INDEX;
                state.CHANGE = false;
                boolean new_isConstant_value = isConstant_compute();
                if(new_isConstant_value != isConstant_value)
                    state.CHANGE = true;
                isConstant_value = new_isConstant_value;
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                isConstant_computed = true;
            } else
            {
                state.RESET_CYCLE = true;
                isConstant_compute();
                state.RESET_CYCLE = false;
                isConstant_computed = false;
                isConstant_initialized = false;
            }
            state.IN_CIRCLE = false;
            return isConstant_value;
        }
        if(isConstant_visited != state.CIRCLE_INDEX)
        {
            isConstant_visited = state.CIRCLE_INDEX;
            if(state.RESET_CYCLE)
            {
                isConstant_computed = false;
                isConstant_initialized = false;
                isConstant_visited = -1;
                return isConstant_value;
            }
            boolean new_isConstant_value = isConstant_compute();
            if(new_isConstant_value != isConstant_value)
                state.CHANGE = true;
            isConstant_value = new_isConstant_value;
            return isConstant_value;
        } else
        {
            return isConstant_value;
        }
    }

    private boolean isConstant_compute()
    {
        Variable v = decl();
        if(v instanceof FieldDeclaration)
        {
            FieldDeclaration f = (FieldDeclaration)v;
            return f.isConstant() && (!isQualified() || isQualified() && qualifier().isTypeAccess());
        } else
        {
            boolean result = v.isFinal() && v.hasInit() && v.getInit().isConstant() && (v.type().isPrimitive() || v.type().isString());
            return result && (!isQualified() || isQualified() && qualifier().isTypeAccess());
        }
    }

    public Variable varDecl()
    {
        ASTNode.State state = state();
        return decl();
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
        return isDAbefore(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return isDUbefore(v);
    }

    public boolean unassignedEverywhere(Variable v, TryStmt stmt)
    {
        ASTNode.State state = state();
        if(isDest() && decl() == v && enclosingStmt().reachable())
            return false;
        else
            return super.unassignedEverywhere(v, stmt);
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
        SimpleSet set = lookupVariable(name());
        if(set.size() == 1)
        {
            Variable v = (Variable)set.iterator().next();
            if(!isQualified() && inStaticContext())
            {
                if(v.isInstanceVariable() && !hostType().memberFields(v.name()).isEmpty())
                    return SimpleSet.emptySet;
            } else
            if(isQualified() && qualifier().staticContextQualifier() && v.isInstanceVariable())
                return SimpleSet.emptySet;
        }
        return set;
    }

    public Variable decl()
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

    private Variable decl_compute()
    {
        SimpleSet decls = decls();
        if(decls.size() == 1)
            return (Variable)decls.iterator().next();
        else
            return unknownField();
    }

    public boolean inSameInitializer()
    {
        ASTNode.State state = state();
        BodyDecl b = closestBodyDecl(decl().hostType());
        if(b == null)
            return false;
        if((b instanceof FieldDeclaration) && ((FieldDeclaration)b).isStatic() == decl().isStatic())
            return true;
        if((b instanceof InstanceInitializer) && !decl().isStatic())
            return true;
        return (b instanceof StaticInitializer) && decl().isStatic();
    }

    public boolean simpleAssignment()
    {
        ASTNode.State state = state();
        return isDest() && (getParent() instanceof AssignSimpleExpr);
    }

    public boolean inDeclaringClass()
    {
        ASTNode.State state = state();
        return hostType() == decl().hostType();
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getID()).append("]").toString();
    }

    public String name()
    {
        ASTNode.State state = state();
        return getID();
    }

    public boolean isFieldAccess()
    {
        if(isFieldAccess_computed)
            return isFieldAccess_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isFieldAccess_value = isFieldAccess_compute();
        if(isFinal && num == state().boundariesCrossed)
            isFieldAccess_computed = true;
        return isFieldAccess_value;
    }

    private boolean isFieldAccess_compute()
    {
        return decl().isClassVariable() || decl().isInstanceVariable();
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.AMBIGUOUS_NAME;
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
        return decl().type();
    }

    public boolean isVariable()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isEnumConstant()
    {
        ASTNode.State state = state();
        return varDecl() instanceof EnumConstant;
    }

    public boolean requiresAccessor()
    {
        ASTNode.State state = state();
        Variable v = decl();
        if(!(v instanceof FieldDeclaration))
            return false;
        FieldDeclaration f = (FieldDeclaration)v;
        if(f.isPrivate() && !hostType().hasField(v.name()))
            return true;
        return f.isProtected() && !f.hostPackage().equals(hostPackage()) && !hostType().hasField(v.name());
    }

    public Local base(Body b)
    {
        Object _parameters = b;
        if(base_Body_values == null)
            base_Body_values = new HashMap(4);
        if(base_Body_values.containsKey(_parameters))
            return (Local)base_Body_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        Local base_Body_value = base_compute(b);
        if(isFinal && num == state().boundariesCrossed)
            base_Body_values.put(_parameters, base_Body_value);
        return base_Body_value;
    }

    private Local base_compute(Body b)
    {
        return asLocal(b, createLoadQualifier(b));
    }

    public Collection throwTypes()
    {
        ASTNode.State state = state();
        return decl().throwTypes();
    }

    public boolean isVariable(Variable var)
    {
        ASTNode.State state = state();
        return decl() == var;
    }

    public boolean inExplicitConstructorInvocation()
    {
        ASTNode.State state = state();
        boolean inExplicitConstructorInvocation_value = getParent().Define_boolean_inExplicitConstructorInvocation(this, null);
        return inExplicitConstructorInvocation_value;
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

    protected String tokenString_ID;
    public int IDstart;
    public int IDend;
    protected int isConstant_visited;
    protected boolean isConstant_computed;
    protected boolean isConstant_initialized;
    protected boolean isConstant_value;
    protected Map isDAafter_Variable_values;
    protected boolean decls_computed;
    protected SimpleSet decls_value;
    protected boolean decl_computed;
    protected Variable decl_value;
    protected boolean isFieldAccess_computed;
    protected boolean isFieldAccess_value;
    protected boolean type_computed;
    protected TypeDecl type_value;
    protected Map base_Body_values;
}
