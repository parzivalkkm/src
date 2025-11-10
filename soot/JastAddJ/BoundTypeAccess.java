// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundTypeAccess.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            TypeAccess, ASTNode, TypeDecl, SimpleSet, 
//            Access, Expr

public class BoundTypeAccess extends TypeAccess
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        decls_computed = false;
        decls_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public BoundTypeAccess clone()
        throws CloneNotSupportedException
    {
        BoundTypeAccess node = (BoundTypeAccess)super.clone();
        node.decls_computed = false;
        node.decls_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public BoundTypeAccess copy()
    {
        try
        {
            BoundTypeAccess node = clone();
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

    public BoundTypeAccess fullCopy()
    {
        BoundTypeAccess tree = copy();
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

    public boolean isRaw()
    {
        return getTypeDecl().isRawType();
    }

    public BoundTypeAccess()
    {
        decls_computed = false;
    }

    public void init$Children()
    {
    }

    public BoundTypeAccess(String p0, String p1, TypeDecl p2)
    {
        decls_computed = false;
        setPackage(p0);
        setID(p1);
        setTypeDecl(p2);
    }

    public BoundTypeAccess(Symbol p0, Symbol p1, TypeDecl p2)
    {
        decls_computed = false;
        setPackage(p0);
        setID(p1);
        setTypeDecl(p2);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setPackage(String value)
    {
        tokenString_Package = value;
    }

    public void setPackage(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setPackage is only valid for String lexemes");
        } else
        {
            tokenString_Package = (String)symbol.value;
            Packagestart = symbol.getStart();
            Packageend = symbol.getEnd();
            return;
        }
    }

    public String getPackage()
    {
        return tokenString_Package == null ? "" : tokenString_Package;
    }

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public void setID(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setID is only valid for String lexemes");
        } else
        {
            tokenString_ID = (String)symbol.value;
            IDstart = symbol.getStart();
            IDend = symbol.getEnd();
            return;
        }
    }

    public String getID()
    {
        return tokenString_ID == null ? "" : tokenString_ID;
    }

    public void setTypeDecl(TypeDecl value)
    {
        tokenTypeDecl_TypeDecl = value;
    }

    public TypeDecl getTypeDecl()
    {
        return tokenTypeDecl_TypeDecl;
    }

    public SimpleSet decls()
    {
        if(decls_computed)
            return decls_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decls_value = decls_compute();
        if(isFinal && num == state().boundariesCrossed)
            decls_computed = true;
        return decls_value;
    }

    private SimpleSet decls_compute()
    {
        return SimpleSet.emptySet.add(getTypeDecl());
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getTypeDecl().fullName()).append("]").toString();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile TypeAccess fullCopy()
    {
        return fullCopy();
    }

    public volatile TypeAccess copy()
    {
        return copy();
    }

    public volatile TypeAccess clone()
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

    protected TypeDecl tokenTypeDecl_TypeDecl;
    protected boolean decls_computed;
    protected SimpleSet decls_value;
}
