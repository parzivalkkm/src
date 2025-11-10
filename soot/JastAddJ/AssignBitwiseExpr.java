// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssignBitwiseExpr.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            AssignExpr, ASTNode, Expr, TypeDecl

public abstract class AssignBitwiseExpr extends AssignExpr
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

    public AssignBitwiseExpr clone()
        throws CloneNotSupportedException
    {
        AssignBitwiseExpr node = (AssignBitwiseExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void typeCheck()
    {
        TypeDecl source = sourceType();
        TypeDecl dest = getDest().type();
        if(source.isIntegralType() && dest.isIntegralType())
            super.typeCheck();
        else
        if(source.isBoolean() && dest.isBoolean())
            super.typeCheck();
        else
            error("Operator only operates on integral and boolean types");
    }

    public AssignBitwiseExpr()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public AssignBitwiseExpr(Expr p0, Expr p1)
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

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile AssignExpr clone()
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
