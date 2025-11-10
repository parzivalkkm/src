// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Opt.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            ASTNode

public class Opt extends ASTNode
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

    public Opt clone()
        throws CloneNotSupportedException
    {
        Opt node = (Opt)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Opt copy()
    {
        try
        {
            Opt node = clone();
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

    public Opt fullCopy()
    {
        Opt tree = copy();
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

    public Opt()
    {
    }

    public void init$Children()
    {
    }

    public Opt(ASTNode opt)
    {
        setChild(opt, 0);
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return getParent().definesLabel();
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
