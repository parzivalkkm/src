// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Dims.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, Opt, Expr

public class Dims extends ASTNode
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

    public Dims clone()
        throws CloneNotSupportedException
    {
        Dims node = (Dims)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Dims copy()
    {
        try
        {
            Dims node = clone();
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

    public Dims fullCopy()
    {
        Dims tree = copy();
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

    public Dims()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new Opt(), 0);
    }

    public Dims(Opt p0)
    {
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

    public void setExprOpt(Opt opt)
    {
        setChild(opt, 0);
    }

    public boolean hasExpr()
    {
        return getExprOpt().getNumChild() != 0;
    }

    public Expr getExpr()
    {
        return (Expr)getExprOpt().getChild(0);
    }

    public void setExpr(Expr node)
    {
        getExprOpt().setChild(node, 0);
    }

    public Opt getExprOpt()
    {
        return (Opt)getChild(0);
    }

    public Opt getExprOptNoTransform()
    {
        return (Opt)getChildNoTransform(0);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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
}
