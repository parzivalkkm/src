// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemberInterfaceDecl.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            MemberTypeDecl, ASTNode, InterfaceDecl, TypeDecl, 
//            MemberDecl, BodyDecl

public class MemberInterfaceDecl extends MemberTypeDecl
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

    public MemberInterfaceDecl clone()
        throws CloneNotSupportedException
    {
        MemberInterfaceDecl node = (MemberInterfaceDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public MemberInterfaceDecl copy()
    {
        try
        {
            MemberInterfaceDecl node = clone();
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

    public MemberInterfaceDecl fullCopy()
    {
        MemberInterfaceDecl tree = copy();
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

    public void checkModifiers()
    {
        super.checkModifiers();
        if(hostType().isInnerClass())
            error("*** Inner classes may not declare member interfaces");
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        getInterfaceDecl().toString(s);
    }

    public MemberInterfaceDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public MemberInterfaceDecl(InterfaceDecl p0)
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

    public void setInterfaceDecl(InterfaceDecl node)
    {
        setChild(node, 0);
    }

    public InterfaceDecl getInterfaceDecl()
    {
        return (InterfaceDecl)getChild(0);
    }

    public InterfaceDecl getInterfaceDeclNoTransform()
    {
        return (InterfaceDecl)getChildNoTransform(0);
    }

    public TypeDecl typeDecl()
    {
        ASTNode.State state = state();
        return getInterfaceDecl();
    }

    public boolean Define_boolean_isMemberType(ASTNode caller, ASTNode child)
    {
        if(caller == getInterfaceDeclNoTransform())
            return true;
        else
            return getParent().Define_boolean_isMemberType(this, caller);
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
