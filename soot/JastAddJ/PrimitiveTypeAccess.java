// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveTypeAccess.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            TypeAccess, ASTNode, SimpleSet, Access, 
//            Expr

public class PrimitiveTypeAccess extends TypeAccess
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        decls_computed = false;
        decls_value = null;
        getPackage_computed = false;
        getPackage_value = null;
        getID_computed = false;
        getID_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public PrimitiveTypeAccess clone()
        throws CloneNotSupportedException
    {
        PrimitiveTypeAccess node = (PrimitiveTypeAccess)super.clone();
        node.decls_computed = false;
        node.decls_value = null;
        node.getPackage_computed = false;
        node.getPackage_value = null;
        node.getID_computed = false;
        node.getID_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public PrimitiveTypeAccess copy()
    {
        try
        {
            PrimitiveTypeAccess node = clone();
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

    public PrimitiveTypeAccess fullCopy()
    {
        PrimitiveTypeAccess tree = copy();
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

    public PrimitiveTypeAccess()
    {
        decls_computed = false;
        getPackage_computed = false;
        getID_computed = false;
    }

    public void init$Children()
    {
    }

    public PrimitiveTypeAccess(String p0)
    {
        decls_computed = false;
        getPackage_computed = false;
        getID_computed = false;
        setName(p0);
    }

    public PrimitiveTypeAccess(Symbol p0)
    {
        decls_computed = false;
        getPackage_computed = false;
        getID_computed = false;
        setName(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setName(String value)
    {
        tokenString_Name = value;
    }

    public void setName(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setName is only valid for String lexemes");
        } else
        {
            tokenString_Name = (String)symbol.value;
            Namestart = symbol.getStart();
            Nameend = symbol.getEnd();
            return;
        }
    }

    public String getName()
    {
        return tokenString_Name == null ? "" : tokenString_Name;
    }

    public void setPackage(String value)
    {
        tokenString_Package = value;
    }

    public void setID(String value)
    {
        tokenString_ID = value;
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
        return lookupType("@primitive", name());
    }

    public String getPackage()
    {
        if(getPackage_computed)
            return getPackage_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getPackage_value = getPackage_compute();
        setPackage(getPackage_value);
        if(isFinal && num == state().boundariesCrossed)
            getPackage_computed = true;
        return getPackage_value;
    }

    private String getPackage_compute()
    {
        return "@primitive";
    }

    public String getID()
    {
        if(getID_computed)
            return getID_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getID_value = getID_compute();
        setID(getID_value);
        if(isFinal && num == state().boundariesCrossed)
            getID_computed = true;
        return getID_value;
    }

    private String getID_compute()
    {
        return getName();
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getName()).append("]").toString();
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

    protected String tokenString_Name;
    public int Namestart;
    public int Nameend;
    protected String tokenString_Package;
    protected String tokenString_ID;
    protected boolean decls_computed;
    protected SimpleSet decls_value;
    protected boolean getPackage_computed;
    protected String getPackage_value;
    protected boolean getID_computed;
    protected String getID_value;
}
