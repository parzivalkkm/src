// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unary.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Local;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Expr, ASTNode, TypeDecl, Body, 
//            IntType, Variable

public abstract class Unary extends Expr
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

    public Unary clone()
        throws CloneNotSupportedException
    {
        Unary node = (Unary)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void toString(StringBuffer s)
    {
        s.append(printPreOp());
        getOperand().toString(s);
        s.append(printPostOp());
    }

    public Value eval(Body b)
    {
        return super.eval(b);
    }

    public Value emitPostfix(Body b, int constant)
    {
        Value lvalue = getOperand().eval(b);
        Value v = (lvalue instanceof Local) ? lvalue : (Value)lvalue.clone();
        TypeDecl type = getOperand().type().binaryNumericPromotion(typeInt());
        Value value = b.newTemp(getOperand().type().emitCastTo(b, v, type, getOperand()));
        Value rvalue = typeInt().emitCastTo(b, IntType.emitConstant(constant), type, this);
        Value sum = asRValue(b, type.emitCastTo(b, b.newAddExpr(asImmediate(b, value), asImmediate(b, rvalue), this), getOperand().type(), this));
        getOperand().emitStore(b, lvalue, sum, this);
        return value;
    }

    public Value emitPrefix(Body b, int constant)
    {
        Value lvalue = getOperand().eval(b);
        Value v = (lvalue instanceof Local) ? lvalue : (Value)lvalue.clone();
        TypeDecl type = getOperand().type().binaryNumericPromotion(typeInt());
        Value value = getOperand().type().emitCastTo(b, v, type, getOperand());
        Value rvalue = typeInt().emitCastTo(b, IntType.emitConstant(constant), type, this);
        Value result = asLocal(b, type.emitCastTo(b, b.newAddExpr(asImmediate(b, value), asImmediate(b, rvalue), this), getOperand().type(), this));
        getOperand().emitStore(b, lvalue, result, this);
        return result;
    }

    public Unary()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public Unary(Expr p0)
    {
        type_computed = false;
        setChild(p0, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setOperand(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getOperand()
    {
        return (Expr)getChild(0);
    }

    public Expr getOperandNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return getOperand().isDAafter(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return getOperand().isDUafter(v);
    }

    public String printPostOp()
    {
        ASTNode.State state = state();
        return "";
    }

    public String printPreOp()
    {
        ASTNode.State state = state();
        return "";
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
        return getOperand().type();
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getOperandNoTransform())
            return true;
        else
            return getParent().Define_boolean_isSource(this, caller);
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
