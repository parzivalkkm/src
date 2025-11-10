// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementValue.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.Collection;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, ArrayDecl, TypeDecl, Annotation

public abstract class ElementValue extends ASTNode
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

    public ElementValue clone()
        throws CloneNotSupportedException
    {
        ElementValue node = (ElementValue)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void appendAsAttributeTo(Collection list, String name)
    {
        throw new Error((new StringBuilder()).append(getClass().getName()).append(" does not support appendAsAttributeTo(Attribute buf)").toString());
    }

    public ElementValue()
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

    public boolean validTarget(Annotation a)
    {
        ASTNode.State state = state();
        return false;
    }

    public ElementValue definesElementTypeValue(String name)
    {
        ASTNode.State state = state();
        return null;
    }

    public boolean hasValue(String s)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean commensurateWithTypeDecl(TypeDecl type)
    {
        ASTNode.State state = state();
        return false;
    }

    public boolean commensurateWithArrayDecl(ArrayDecl type)
    {
        ASTNode.State state = state();
        return type.componentType().commensurateWith(this);
    }

    public TypeDecl type()
    {
        ASTNode.State state = state();
        return unknownType();
    }

    public TypeDecl enclosingAnnotationDecl()
    {
        ASTNode.State state = state();
        TypeDecl enclosingAnnotationDecl_value = getParent().Define_TypeDecl_enclosingAnnotationDecl(this, null);
        return enclosingAnnotationDecl_value;
    }

    public TypeDecl unknownType()
    {
        ASTNode.State state = state();
        TypeDecl unknownType_value = getParent().Define_TypeDecl_unknownType(this, null);
        return unknownType_value;
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        TypeDecl hostType_value = getParent().Define_TypeDecl_hostType(this, null);
        return hostType_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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
