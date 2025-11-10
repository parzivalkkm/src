// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssignExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Local;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Expr, ExprStmt, AssignSimpleExpr, ASTNode, 
//            TypeDecl, Body, NameType, Variable, 
//            Stmt

public abstract class AssignExpr extends Expr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public AssignExpr clone()
        throws CloneNotSupportedException
    {
        AssignExpr node = (AssignExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    protected boolean checkDUeverywhere(Variable v)
    {
        if(getDest().isVariable() && getDest().varDecl() == v && !getSource().isDAafter(v))
            return false;
        else
            return super.checkDUeverywhere(v);
    }

    public static Stmt asStmt(Expr left, Expr right)
    {
        return new ExprStmt(new AssignSimpleExpr(left, right));
    }

    public void toString(StringBuffer s)
    {
        getDest().toString(s);
        s.append(printOp());
        getSource().toString(s);
    }

    public void typeCheck()
    {
        if(!getDest().isVariable())
        {
            error("left hand side is not a variable");
        } else
        {
            TypeDecl source = sourceType();
            TypeDecl dest = getDest().type();
            if(getSource().type().isPrimitive() && getDest().type().isPrimitive())
                return;
            error((new StringBuilder()).append("can not assign ").append(getDest()).append(" of type ").append(getDest().type().typeName()).append(" a value of type ").append(sourceType().typeName()).toString());
        }
    }

    public Value eval(Body b)
    {
        TypeDecl dest = getDest().type();
        TypeDecl source = getSource().type();
        TypeDecl type;
        if(dest.isNumericType() && source.isNumericType())
            type = dest.binaryNumericPromotion(source);
        else
            type = dest;
        Value lvalue = getDest().eval(b);
        Value v = (lvalue instanceof Local) ? lvalue : (Value)lvalue.clone();
        Value value = b.newTemp(dest.emitCastTo(b, v, type, this));
        Value rvalue = source.emitCastTo(b, getSource(), type);
        Value result = asImmediate(b, type.emitCastTo(b, createAssignOp(b, value, rvalue), dest, getDest()));
        getDest().emitStore(b, lvalue, result, this);
        return result;
    }

    public Value emitShiftExpr(Body b)
    {
        TypeDecl dest = getDest().type();
        TypeDecl source = getSource().type();
        TypeDecl type = dest.unaryNumericPromotion();
        Value lvalue = getDest().eval(b);
        Value v = (lvalue instanceof Local) ? lvalue : (Value)lvalue.clone();
        Value value = b.newTemp(dest.emitCastTo(b, v, type, getDest()));
        Value rvalue = source.emitCastTo(b, getSource(), typeInt());
        Value result = asImmediate(b, type.emitCastTo(b, createAssignOp(b, value, rvalue), dest, getDest()));
        getDest().emitStore(b, lvalue, result, this);
        return result;
    }

    public Value createAssignOp(Body b, Value fst, Value snd)
    {
        throw new Error((new StringBuilder()).append("Operation createAssignOp is not implemented for ").append(getClass().getName()).toString());
    }

    public AssignExpr()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public AssignExpr(Expr p0, Expr p1)
    {
        type_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
    }

    protected int numChildren()
    {
        return 2;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setDest(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getDest()
    {
        return (Expr)getChild(0);
    }

    public Expr getDestNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setSource(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getSource()
    {
        return (Expr)getChild(1);
    }

    public Expr getSourceNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return getDest().isVariable() && getDest().varDecl() == v || getSource().isDAafter(v);
    }

    public boolean isDAafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return isDAafter(v) || isFalse();
    }

    public boolean isDAafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return isDAafter(v) || isTrue();
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return getSource().isDUafter(v);
    }

    public boolean isDUafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return isDUafter(v);
    }

    public boolean isDUafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return isDUafter(v);
    }

    public String printOp()
    {
        ASTNode.State state = state();
        return " = ";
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
        return getDest().type();
    }

    public TypeDecl sourceType()
    {
        ASTNode.State state = state();
        return getSource().type().isPrimitive() ? getSource().type() : unknownType();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return getDest().isVariable(var);
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        if(caller == getSourceNoTransform())
            return false;
        if(caller == getDestNoTransform())
            return true;
        else
            return getParent().Define_boolean_isDest(this, caller);
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getSourceNoTransform())
            return true;
        if(caller == getDestNoTransform())
            return true;
        else
            return getParent().Define_boolean_isSource(this, caller);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getDestNoTransform())
            return isDAbefore(v);
        if(caller == getSourceNoTransform())
            return getDest().isDAafter(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getDestNoTransform())
            return isDUbefore(v);
        if(caller == getSourceNoTransform())
            return getDest().isDUafter(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getDestNoTransform())
            return NameType.EXPRESSION_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Expr clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected boolean type_computed;
    protected TypeDecl type_value;
}
