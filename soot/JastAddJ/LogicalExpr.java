// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogicalExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Binary, ASTNode, Expr, TypeDecl, 
//            Body

public abstract class LogicalExpr extends Binary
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

    public LogicalExpr clone()
        throws CloneNotSupportedException
    {
        LogicalExpr node = (LogicalExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void typeCheck()
    {
        if(!getLeftOperand().type().isBoolean())
            error((new StringBuilder()).append(getLeftOperand().type().typeName()).append(" is not boolean").toString());
        if(!getRightOperand().type().isBoolean())
            error((new StringBuilder()).append(getRightOperand().type().typeName()).append(" is not boolean").toString());
    }

    public Value eval(Body b)
    {
        return emitBooleanCondition(b);
    }

    public LogicalExpr()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public LogicalExpr(Expr p0, Expr p1)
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

    public void setLeftOperand(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getLeftOperand()
    {
        return (Expr)getChild(0);
    }

    public Expr getLeftOperandNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setRightOperand(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getRightOperand()
    {
        return (Expr)getChild(1);
    }

    public Expr getRightOperandNoTransform()
    {
        return (Expr)getChildNoTransform(1);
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
        return typeBoolean();
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return true;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Binary clone()
        throws CloneNotSupportedException
    {
        return clone();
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
