// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EqualityExpr.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            RelationalExpr, ASTNode, Expr, TypeDecl, 
//            Binary

public abstract class EqualityExpr extends RelationalExpr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public EqualityExpr clone()
        throws CloneNotSupportedException
    {
        EqualityExpr node = (EqualityExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void typeCheck()
    {
        TypeDecl left = getLeftOperand().type();
        TypeDecl right = getRightOperand().type();
        if(left.isNumericType() && right.isNumericType())
            return;
        if(left.isBoolean() && right.isBoolean())
            return;
        if((left.isReferenceType() || left.isNull()) && (right.isReferenceType() || right.isNull()) && (left.castingConversionTo(right) || right.castingConversionTo(left)))
        {
            return;
        } else
        {
            error((new StringBuilder()).append(left.typeName()).append(" can not be compared to ").append(right.typeName()).toString());
            return;
        }
    }

    public EqualityExpr()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public EqualityExpr(Expr p0, Expr p1)
    {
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

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile RelationalExpr clone()
        throws CloneNotSupportedException
    {
        return clone();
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
}
