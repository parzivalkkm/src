// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimaryExpr.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            Expr, ASTNode

public abstract class PrimaryExpr extends Expr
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

    public PrimaryExpr clone()
        throws CloneNotSupportedException
    {
        PrimaryExpr node = (PrimaryExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public PrimaryExpr()
    {
    }

    public void init$Children()
    {
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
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
}
