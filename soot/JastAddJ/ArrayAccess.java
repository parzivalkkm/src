// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayAccess.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.Collection;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Access, ASTNode, Expr, TypeDecl, 
//            Body, NameType, Variable, SimpleSet

public class ArrayAccess extends Access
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

    public ArrayAccess clone()
        throws CloneNotSupportedException
    {
        ArrayAccess node = (ArrayAccess)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ArrayAccess copy()
    {
        try
        {
            ArrayAccess node = clone();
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

    public ArrayAccess fullCopy()
    {
        ArrayAccess tree = copy();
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
        s.append("[");
        getExpr().toString(s);
        s.append("]");
    }

    public void typeCheck()
    {
        if(isQualified() && !qualifier().type().isArrayDecl() && !qualifier().type().isUnknown())
            error((new StringBuilder()).append("the type ").append(qualifier().type().name()).append(" of the indexed element is not an array").toString());
        if(!getExpr().type().unaryNumericPromotion().isInt() || !getExpr().type().isIntegralType())
            error((new StringBuilder()).append("array index must be int after unary numeric promotion which ").append(getExpr().type().typeName()).append(" is not").toString());
    }

    public Value eval(Body b)
    {
        Value arrayRef = b.newTemp(prevExpr().eval(b));
        Value arrayIndex = b.newTemp(getExpr().eval(b));
        return b.newArrayRef(asLocal(b, arrayRef), asImmediate(b, arrayIndex), this);
    }

    public ArrayAccess()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public ArrayAccess(Expr p0)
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

    public void setExpr(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getExpr()
    {
        return (Expr)getChild(0);
    }

    public Expr getExprNoTransform()
    {
        return (Expr)getChildNoTransform(0);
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

    public boolean isArrayAccess()
    {
        ASTNode.State state = state();
        return true;
    }

    public NameType predNameType()
    {
        ASTNode.State state = state();
        return NameType.EXPRESSION_NAME;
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
        return isQualified() ? qualifier().type().componentType() : unknownType();
    }

    public boolean isVariable()
    {
        ASTNode.State state = state();
        return true;
    }

    public TypeDecl unknownType()
    {
        ASTNode.State state = state();
        TypeDecl unknownType_value = getParent().Define_TypeDecl_unknownType(this, null);
        return unknownType_value;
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
