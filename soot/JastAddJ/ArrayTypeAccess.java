// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayTypeAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;

// Referenced classes of package soot.JastAddJ:
//            TypeAccess, ASTNode, Access, TypeDecl, 
//            NameType, Body, Variable, Expr

public class ArrayTypeAccess extends TypeAccess
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        getPackage_computed = false;
        getPackage_value = null;
        getID_computed = false;
        getID_value = null;
        decl_computed = false;
        decl_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ArrayTypeAccess clone()
        throws CloneNotSupportedException
    {
        ArrayTypeAccess node = (ArrayTypeAccess)super.clone();
        node.getPackage_computed = false;
        node.getPackage_value = null;
        node.getID_computed = false;
        node.getID_value = null;
        node.decl_computed = false;
        node.decl_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ArrayTypeAccess copy()
    {
        try
        {
            ArrayTypeAccess node = clone();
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

    public ArrayTypeAccess fullCopy()
    {
        ArrayTypeAccess tree = copy();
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

    public void nameCheck()
    {
        if(decl().elementType().isUnknown())
            error((new StringBuilder()).append("no type named ").append(decl().elementType().typeName()).toString());
    }

    public void toString(StringBuffer s)
    {
        getAccess().toString(s);
        s.append("[]");
    }

    public void addArraySize(Body b, ArrayList list)
    {
        getAccess().addArraySize(b, list);
    }

    public ArrayTypeAccess()
    {
        getPackage_computed = false;
        getID_computed = false;
        decl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public ArrayTypeAccess(Access p0)
    {
        getPackage_computed = false;
        getID_computed = false;
        decl_computed = false;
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

    public void setPackage(String value)
    {
        tokenString_Package = value;
    }

    public void setID(String value)
    {
        tokenString_ID = value;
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
        return getAccess().type().packageName();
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
        return getAccess().type().name();
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return getAccess().isDAafter(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return getAccess().isDUafter(v);
    }

    public TypeDecl decl()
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

    private TypeDecl decl_compute()
    {
        return getAccess().type().arrayType();
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return getClass().getName();
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.AMBIGUOUS_NAME;
    }

    public boolean staticContextQualifier()
    {
        ASTNode.State state = state();
        return true;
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

    protected String tokenString_Package;
    protected String tokenString_ID;
    protected boolean getPackage_computed;
    protected String getPackage_value;
    protected boolean getID_computed;
    protected String getID_value;
    protected boolean decl_computed;
    protected TypeDecl decl_value;
}
