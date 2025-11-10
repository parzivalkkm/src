// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemberDecl.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            BodyDecl, TypeDecl, ASTNode

public abstract class MemberDecl extends BodyDecl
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

    public MemberDecl clone()
        throws CloneNotSupportedException
    {
        MemberDecl node = (MemberDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void checkModifiers()
    {
        if(!isSynthetic())
        {
            super.checkModifiers();
            if(isStatic() && hostType().isInnerClass() && !isConstant())
                error("*** Inner classes may not declare static members, unless they are compile-time constant fields");
        }
    }

    public MemberDecl()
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

    public abstract boolean isStatic();

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean isSynthetic()
    {
        ASTNode.State state = state();
        return false;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile BodyDecl clone()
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
