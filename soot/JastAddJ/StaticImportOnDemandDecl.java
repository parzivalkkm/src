// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StaticImportOnDemandDecl.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            StaticImportDecl, ASTNode, Access, NameType, 
//            TypeDecl, ImportDecl

public class StaticImportOnDemandDecl extends StaticImportDecl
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

    public StaticImportOnDemandDecl clone()
        throws CloneNotSupportedException
    {
        StaticImportOnDemandDecl node = (StaticImportOnDemandDecl)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public StaticImportOnDemandDecl copy()
    {
        try
        {
            StaticImportOnDemandDecl node = clone();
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

    public StaticImportOnDemandDecl fullCopy()
    {
        StaticImportOnDemandDecl tree = copy();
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
        s.append("import static ");
        getAccess().toString(s);
        s.append(".*;\n");
    }

    public StaticImportOnDemandDecl()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public StaticImportOnDemandDecl(Access p0)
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
        ASTNode.State state = state();
        return getAccess().type();
    }

    public boolean isOnDemand()
    {
        ASTNode.State state = state();
        return true;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile StaticImportDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ImportDecl clone()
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
