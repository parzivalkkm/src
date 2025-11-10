// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemberClassDecl.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            MemberTypeDecl, ASTNode, ClassDecl, TypeDecl, 
//            MemberDecl, BodyDecl

public class MemberClassDecl extends MemberTypeDecl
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

    public MemberClassDecl clone()
        throws CloneNotSupportedException
    {
        MemberClassDecl node = (MemberClassDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public MemberClassDecl copy()
    {
        try
        {
            MemberClassDecl node = clone();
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

    public MemberClassDecl fullCopy()
    {
        MemberClassDecl tree = copy();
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
        s.append(indent());
        getClassDecl().toString(s);
    }

    public MemberClassDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public MemberClassDecl(ClassDecl p0)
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

    public void setClassDecl(ClassDecl node)
    {
        setChild(node, 0);
    }

    public ClassDecl getClassDecl()
    {
        return (ClassDecl)getChild(0);
    }

    public ClassDecl getClassDeclNoTransform()
    {
        return (ClassDecl)getChildNoTransform(0);
    }

    public TypeDecl typeDecl()
    {
        ASTNode.State state = state();
        return getClassDecl();
    }

    public boolean Define_boolean_isMemberType(ASTNode caller, ASTNode child)
    {
        if(caller == getClassDeclNoTransform())
            return true;
        else
            return getParent().Define_boolean_isMemberType(this, caller);
    }

    public boolean Define_boolean_inStaticContext(ASTNode caller, ASTNode child)
    {
        if(caller == getClassDeclNoTransform())
            return false;
        else
            return getParent().Define_boolean_inStaticContext(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile MemberTypeDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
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
