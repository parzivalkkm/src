// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayTypeWithSizeAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;
import java.util.Collection;

// Referenced classes of package soot.JastAddJ:
//            ArrayTypeAccess, ASTNode, Access, Expr, 
//            TypeDecl, NameType, Body, Variable, 
//            SimpleSet, TypeAccess

public class ArrayTypeWithSizeAccess extends ArrayTypeAccess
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

    public ArrayTypeWithSizeAccess clone()
        throws CloneNotSupportedException
    {
        ArrayTypeWithSizeAccess node = (ArrayTypeWithSizeAccess)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ArrayTypeWithSizeAccess copy()
    {
        try
        {
            ArrayTypeWithSizeAccess node = clone();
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

    public ArrayTypeWithSizeAccess fullCopy()
    {
        ArrayTypeWithSizeAccess tree = copy();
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
        getAccess().toString(s);
        s.append("[");
        getExpr().toString(s);
        s.append("]");
    }

    public void typeCheck()
    {
        super.typeCheck();
        if(!getExpr().type().unaryNumericPromotion().isInt())
            error((new StringBuilder()).append(getExpr().type().typeName()).append(" is not int after unary numeric promotion").toString());
    }

    public void addArraySize(Body b, ArrayList list)
    {
        getAccess().addArraySize(b, list);
        list.add(asImmediate(b, getExpr().eval(b)));
    }

    public ArrayTypeWithSizeAccess()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public ArrayTypeWithSizeAccess(Access p0, Expr p1)
    {
        setChild(p0, 0);
        setChild(p1, 1);
    }

    protected int numChildren()
    {
        return 2;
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

    public void setExpr(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getExpr()
    {
        return (Expr)getChild(1);
    }

    public Expr getExprNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    public void setPackage(String value)
    {
        tokenString_Package = value;
    }

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return getExpr().isDAafter(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return getExpr().isDUafter(v);
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        if(caller == getExprNoTransform())
            return false;
        else
            return getParent().Define_boolean_isDest(this, caller);
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getExprNoTransform())
            return true;
        else
            return getParent().Define_boolean_isSource(this, caller);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getExprNoTransform())
            return getAccess().isDAafter(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getExprNoTransform())
            return getAccess().isDUafter(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public Collection Define_Collection_lookupMethod(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getExprNoTransform())
            return unqualifiedScope().lookupMethod(name);
        else
            return getParent().Define_Collection_lookupMethod(this, caller, name);
    }

    public boolean Define_boolean_hasPackage(ASTNode caller, ASTNode child, String packageName)
    {
        if(caller == getExprNoTransform())
            return unqualifiedScope().hasPackage(packageName);
        else
            return getParent().Define_boolean_hasPackage(this, caller, packageName);
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getExprNoTransform())
            return unqualifiedScope().lookupType(name);
        else
            return getParent().Define_SimpleSet_lookupType(this, caller, name);
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getExprNoTransform())
            return unqualifiedScope().lookupVariable(name);
        else
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getExprNoTransform())
            return NameType.EXPRESSION_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ArrayTypeAccess fullCopy()
    {
        return fullCopy();
    }

    public volatile ArrayTypeAccess copy()
    {
        return copy();
    }

    public volatile ArrayTypeAccess clone()
        throws CloneNotSupportedException
    {
        return clone();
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
}
