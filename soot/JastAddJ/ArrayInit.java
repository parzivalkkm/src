// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayInit.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.Local;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Expr, ASTNode, List, TypeDecl, 
//            Variable, IntType, Body

public class ArrayInit extends Expr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        computeDABefore_int_Variable_values = null;
        computeDUbefore_int_Variable_values = null;
        type_computed = false;
        type_value = null;
        declType_computed = false;
        declType_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ArrayInit clone()
        throws CloneNotSupportedException
    {
        ArrayInit node = (ArrayInit)super.clone();
        node.computeDABefore_int_Variable_values = null;
        node.computeDUbefore_int_Variable_values = null;
        node.type_computed = false;
        node.type_value = null;
        node.declType_computed = false;
        node.declType_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ArrayInit copy()
    {
        try
        {
            ArrayInit node = clone();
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

    public ArrayInit fullCopy()
    {
        ArrayInit tree = copy();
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
        s.append("{ ");
        if(getNumInit() > 0)
        {
            getInit(0).toString(s);
            for(int i = 1; i < getNumInit(); i++)
            {
                s.append(", ");
                getInit(i).toString(s);
            }

        }
        s.append(" } ");
    }

    public void typeCheck()
    {
        TypeDecl initializerType = declType().componentType();
        if(initializerType.isUnknown())
            error("the dimension of the initializer is larger than the expected dimension");
        for(int i = 0; i < getNumInit(); i++)
        {
            Expr e = getInit(i);
            if(!e.type().assignConversionTo(initializerType, e))
                error((new StringBuilder()).append("the type ").append(e.type().name()).append(" of the initializer is not compatible with ").append(initializerType.name()).toString());
        }

    }

    public Value eval(Body b)
    {
        Value size = IntType.emitConstant(getNumInit());
        Local array = asLocal(b, b.newNewArrayExpr(type().componentType().getSootType(), asImmediate(b, size), this));
        for(int i = 0; i < getNumInit(); i++)
        {
            Value rvalue = getInit(i).type().emitCastTo(b, getInit(i), expectedType());
            Value index = IntType.emitConstant(i);
            Value lvalue = b.newArrayRef(array, index, getInit(i));
            b.setLine(this);
            b.add(b.newAssignStmt(lvalue, asImmediate(b, rvalue), getInit(i)));
        }

        return array;
    }

    public ArrayInit()
    {
        type_computed = false;
        declType_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new soot.JastAddJ.List(), 0);
    }

    public ArrayInit(soot.JastAddJ.List p0)
    {
        type_computed = false;
        declType_computed = false;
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

    public void setInitList(soot.JastAddJ.List list)
    {
        setChild(list, 0);
    }

    public int getNumInit()
    {
        return getInitList().getNumChild();
    }

    public int getNumInitNoTransform()
    {
        return getInitListNoTransform().getNumChildNoTransform();
    }

    public Expr getInit(int i)
    {
        return (Expr)getInitList().getChild(i);
    }

    public void addInit(Expr node)
    {
        soot.JastAddJ.List list = parent != null && state != null ? getInitList() : getInitListNoTransform();
        list.addChild(node);
    }

    public void addInitNoTransform(Expr node)
    {
        soot.JastAddJ.List list = getInitListNoTransform();
        list.addChild(node);
    }

    public void setInit(Expr node, int i)
    {
        soot.JastAddJ.List list = getInitList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getInits()
    {
        return getInitList();
    }

    public soot.JastAddJ.List getInitsNoTransform()
    {
        return getInitListNoTransform();
    }

    public soot.JastAddJ.List getInitList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(0);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getInitListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(0);
    }

    public boolean representableIn(TypeDecl t)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumInit(); i++)
            if(!getInit(i).representableIn(t))
                return false;

        return true;
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return getNumInit() != 0 ? getInit(getNumInit() - 1).isDAafter(v) : isDAbefore(v);
    }

    public boolean computeDABefore(int childIndex, Variable v)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(Integer.valueOf(childIndex));
        _parameters.add(v);
        if(computeDABefore_int_Variable_values == null)
            computeDABefore_int_Variable_values = new HashMap(4);
        if(computeDABefore_int_Variable_values.containsKey(_parameters))
            return ((Boolean)computeDABefore_int_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean computeDABefore_int_Variable_value = computeDABefore_compute(childIndex, v);
        if(isFinal && num == state().boundariesCrossed)
            computeDABefore_int_Variable_values.put(_parameters, Boolean.valueOf(computeDABefore_int_Variable_value));
        return computeDABefore_int_Variable_value;
    }

    private boolean computeDABefore_compute(int childIndex, Variable v)
    {
        if(childIndex == 0)
            return isDAbefore(v);
        for(int index = childIndex - 1; index > 0 && getInit(index).isConstant(); index--);
        return getInit(childIndex - 1).isDAafter(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return getNumInit() != 0 ? getInit(getNumInit() - 1).isDUafter(v) : isDUbefore(v);
    }

    public boolean computeDUbefore(int childIndex, Variable v)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(Integer.valueOf(childIndex));
        _parameters.add(v);
        if(computeDUbefore_int_Variable_values == null)
            computeDUbefore_int_Variable_values = new HashMap(4);
        if(computeDUbefore_int_Variable_values.containsKey(_parameters))
            return ((Boolean)computeDUbefore_int_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean computeDUbefore_int_Variable_value = computeDUbefore_compute(childIndex, v);
        if(isFinal && num == state().boundariesCrossed)
            computeDUbefore_int_Variable_values.put(_parameters, Boolean.valueOf(computeDUbefore_int_Variable_value));
        return computeDUbefore_int_Variable_value;
    }

    private boolean computeDUbefore_compute(int childIndex, Variable v)
    {
        if(childIndex == 0)
            return isDUbefore(v);
        for(int index = childIndex - 1; index > 0 && getInit(index).isConstant(); index--);
        return getInit(childIndex - 1).isDUafter(v);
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
        return declType();
    }

    public TypeDecl declType()
    {
        if(declType_computed)
            return declType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        declType_value = getParent().Define_TypeDecl_declType(this, null);
        if(isFinal && num == state().boundariesCrossed)
            declType_computed = true;
        return declType_value;
    }

    public TypeDecl expectedType()
    {
        ASTNode.State state = state();
        TypeDecl expectedType_value = getParent().Define_TypeDecl_expectedType(this, null);
        return expectedType_value;
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        if(caller == getInitListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return true;
        } else
        {
            return getParent().Define_boolean_isSource(this, caller);
        }
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getInitListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return computeDABefore(childIndex, v);
        } else
        {
            return getParent().Define_boolean_isDAbefore(this, caller, v);
        }
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getInitListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return computeDUbefore(childIndex, v);
        } else
        {
            return getParent().Define_boolean_isDUbefore(this, caller, v);
        }
    }

    public TypeDecl Define_TypeDecl_declType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return declType().componentType();
        } else
        {
            return getParent().Define_TypeDecl_declType(this, caller);
        }
    }

    public TypeDecl Define_TypeDecl_assignConvertedType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return declType().componentType();
        } else
        {
            return getParent().Define_TypeDecl_assignConvertedType(this, caller);
        }
    }

    public TypeDecl Define_TypeDecl_expectedType(ASTNode caller, ASTNode child)
    {
        if(caller == getInitListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return expectedType().componentType();
        } else
        {
            return getParent().Define_TypeDecl_expectedType(this, caller);
        }
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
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

    protected Map computeDABefore_int_Variable_values;
    protected Map computeDUbefore_int_Variable_values;
    protected boolean type_computed;
    protected TypeDecl type_value;
    protected boolean declType_computed;
    protected TypeDecl declType_value;
}
