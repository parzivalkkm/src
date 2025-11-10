// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundFieldAccess.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            VarAccess, ASTNode, FieldDeclaration, Variable, 
//            Access, Expr

public class BoundFieldAccess extends VarAccess
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        decl_computed = false;
        decl_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public BoundFieldAccess clone()
        throws CloneNotSupportedException
    {
        BoundFieldAccess node = (BoundFieldAccess)super.clone();
        node.decl_computed = false;
        node.decl_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public BoundFieldAccess copy()
    {
        try
        {
            BoundFieldAccess node = clone();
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

    public BoundFieldAccess fullCopy()
    {
        BoundFieldAccess tree = copy();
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

    public BoundFieldAccess(FieldDeclaration f)
    {
        this(f.name(), f);
    }

    public boolean isExactVarAccess()
    {
        return false;
    }

    public BoundFieldAccess()
    {
        decl_computed = false;
    }

    public void init$Children()
    {
    }

    public BoundFieldAccess(String p0, FieldDeclaration p1)
    {
        decl_computed = false;
        setID(p0);
        setFieldDeclaration(p1);
    }

    public BoundFieldAccess(Symbol p0, FieldDeclaration p1)
    {
        decl_computed = false;
        setID(p0);
        setFieldDeclaration(p1);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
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

    public void setFieldDeclaration(FieldDeclaration value)
    {
        tokenFieldDeclaration_FieldDeclaration = value;
    }

    public FieldDeclaration getFieldDeclaration()
    {
        return tokenFieldDeclaration_FieldDeclaration;
    }

    public Variable decl()
    {
        if(decl_computed)
            return decl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decl_value = decl_compute();
        if(isFinal && num == state().boundariesCrossed)
            decl_computed = true;
        return decl_value;
    }

    private Variable decl_compute()
    {
        return getFieldDeclaration();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile VarAccess fullCopy()
    {
        return fullCopy();
    }

    public volatile VarAccess copy()
    {
        return copy();
    }

    public volatile VarAccess clone()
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

    protected FieldDeclaration tokenFieldDeclaration_FieldDeclaration;
    protected boolean decl_computed;
    protected Variable decl_value;
}
