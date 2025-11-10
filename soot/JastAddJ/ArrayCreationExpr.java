// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayCreationExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.ArrayList;
import soot.ArrayType;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            PrimaryExpr, ASTNode, Opt, Access, 
//            ArrayInit, ArrayTypeAccess, ArrayTypeWithSizeAccess, TypeDecl, 
//            Body, NameType, Variable, Expr

public class ArrayCreationExpr extends PrimaryExpr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        type_computed = false;
        type_value = null;
        numArrays_computed = false;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ArrayCreationExpr clone()
        throws CloneNotSupportedException
    {
        ArrayCreationExpr node = (ArrayCreationExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.numArrays_computed = false;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ArrayCreationExpr copy()
    {
        try
        {
            ArrayCreationExpr node = clone();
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

    public ArrayCreationExpr fullCopy()
    {
        ArrayCreationExpr tree = copy();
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
        s.append("new ");
        getTypeAccess().toString(s);
        if(hasArrayInit())
            getArrayInit().toString(s);
    }

    public Value eval(Body b)
    {
        if(hasArrayInit())
            return getArrayInit().eval(b);
        ArrayList list = new ArrayList();
        getTypeAccess().addArraySize(b, list);
        if(numArrays() == 1)
        {
            Value size = (Value)list.get(0);
            return b.newNewArrayExpr(type().componentType().getSootType(), asImmediate(b, size), this);
        } else
        {
            return b.newNewMultiArrayExpr((ArrayType)type().getSootType(), list, this);
        }
    }

    public ArrayCreationExpr()
    {
        type_computed = false;
        numArrays_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new Opt(), 1);
    }

    public ArrayCreationExpr(Access p0, Opt p1)
    {
        type_computed = false;
        numArrays_computed = false;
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

    public void setTypeAccess(Access node)
    {
        setChild(node, 0);
    }

    public Access getTypeAccess()
    {
        return (Access)getChild(0);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(0);
    }

    public void setArrayInitOpt(Opt opt)
    {
        setChild(opt, 1);
    }

    public boolean hasArrayInit()
    {
        return getArrayInitOpt().getNumChild() != 0;
    }

    public ArrayInit getArrayInit()
    {
        return (ArrayInit)getArrayInitOpt().getChild(0);
    }

    public void setArrayInit(ArrayInit node)
    {
        getArrayInitOpt().setChild(node, 0);
    }

    public Opt getArrayInitOpt()
    {
        return (Opt)getChild(1);
    }

    public Opt getArrayInitOptNoTransform()
    {
        return (Opt)getChildNoTransform(1);
    }

    public boolean isDAafterCreation(Variable v)
    {
        ASTNode.State state = state();
        return getTypeAccess().isDAafter(v);
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return hasArrayInit() ? getArrayInit().isDAafter(v) : isDAafterCreation(v);
    }

    public boolean isDUafterCreation(Variable v)
    {
        ASTNode.State state = state();
        return getTypeAccess().isDUafter(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return hasArrayInit() ? getArrayInit().isDUafter(v) : isDUafterCreation(v);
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
        return getTypeAccess().type();
    }

    public int numArrays()
    {
        if(numArrays_computed)
            return numArrays_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        numArrays_value = numArrays_compute();
        if(isFinal && num == state().boundariesCrossed)
            numArrays_computed = true;
        return numArrays_value;
    }

    private int numArrays_compute()
    {
        int i = type().dimension();
        for(Access a = getTypeAccess(); (a instanceof ArrayTypeAccess) && !(a instanceof ArrayTypeWithSizeAccess); a = ((ArrayTypeAccess)a).getAccess())
            i--;

        return i;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getArrayInitOptNoTransform())
            return isDAafterCreation(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getArrayInitOptNoTransform())
            return isDUafterCreation(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public TypeDecl Define_TypeDecl_declType(ASTNode caller, ASTNode child)
    {
        if(caller == getArrayInitOptNoTransform())
            return type();
        else
            return getParent().Define_TypeDecl_declType(this, caller);
    }

    public TypeDecl Define_TypeDecl_expectedType(ASTNode caller, ASTNode child)
    {
        if(caller == getArrayInitOptNoTransform())
            return type().componentType();
        else
            return getParent().Define_TypeDecl_expectedType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile PrimaryExpr clone()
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
    protected boolean numArrays_computed;
    protected int numArrays_value;
}
