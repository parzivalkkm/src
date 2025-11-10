// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WildcardExtends.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            AbstractWildcard, ASTNode, Access, TypeDecl, 
//            Expr

public class WildcardExtends extends AbstractWildcard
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

    public WildcardExtends clone()
        throws CloneNotSupportedException
    {
        WildcardExtends node = (WildcardExtends)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public WildcardExtends copy()
    {
        try
        {
            WildcardExtends node = clone();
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

    public WildcardExtends fullCopy()
    {
        WildcardExtends tree = copy();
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

    public void toString(StringBuffer s)
    {
        s.append("? extends ");
        getAccess().toString(s);
    }

    public WildcardExtends()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public WildcardExtends(Access p0)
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

    public void setAccess(Access node)
    {
        setChild(node, 0);
    }

    public Access getAccess()
    {
        return (Access)getChild(0);
    }

    public Access getAccessNoTransform()
    {
        return (Access)getChildNoTransform(0);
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
        return lookupWildcardExtends(getAccess().type());
    }

    public TypeDecl lookupWildcardExtends(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        TypeDecl lookupWildcardExtends_TypeDecl_value = getParent().Define_TypeDecl_lookupWildcardExtends(this, null, typeDecl);
        return lookupWildcardExtends_TypeDecl_value;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile AbstractWildcard clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Access clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Expr clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected boolean type_computed;
    protected TypeDecl type_value;
}
