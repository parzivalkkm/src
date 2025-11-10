// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemberTypeDecl.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            MemberDecl, TypeDecl, ASTNode, BodyDecl

public abstract class MemberTypeDecl extends MemberDecl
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

    public MemberTypeDecl clone()
        throws CloneNotSupportedException
    {
        MemberTypeDecl node = (MemberTypeDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public MemberTypeDecl()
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

    public abstract TypeDecl typeDecl();

    public boolean declaresType(String name)
    {
        ASTNode.State state = state();
        return typeDecl().name().equals(name);
    }

    public TypeDecl type(String name)
    {
        ASTNode.State state = state();
        return declaresType(name) ? typeDecl() : null;
    }

    public boolean isStatic()
    {
        ASTNode.State state = state();
        return typeDecl().isStatic();
    }

    public boolean addsIndentationLevel()
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean hasAnnotationSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        return typeDecl().hasAnnotationSuppressWarnings(s);
    }

    public boolean isDeprecated()
    {
        ASTNode.State state = state();
        return typeDecl().isDeprecated();
    }

    public boolean visibleTypeParameters()
    {
        ASTNode.State state = state();
        return !isStatic();
    }

    public boolean hasAnnotationSafeVarargs()
    {
        ASTNode.State state = state();
        return typeDecl().hasAnnotationSafeVarargs();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile MemberDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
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
