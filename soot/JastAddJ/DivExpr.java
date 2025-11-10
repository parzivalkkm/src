// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DivExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            MultiplicativeExpr, ASTNode, Expr, Body, 
//            TypeDecl, Constant, ArithmeticExpr, Binary

public class DivExpr extends MultiplicativeExpr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public DivExpr clone()
        throws CloneNotSupportedException
    {
        DivExpr node = (DivExpr)super.clone();
        node.isConstant_visited = -1;
        node.isConstant_computed = false;
        node.isConstant_initialized = false;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public DivExpr copy()
    {
        try
        {
            DivExpr node = clone();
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

    public DivExpr fullCopy()
    {
        DivExpr tree = copy();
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

    public Value emitOperation(Body b, Value left, Value right)
    {
        return asLocal(b, b.newDivExpr(asImmediate(b, left), asImmediate(b, right), this));
    }

    public DivExpr()
    {
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public DivExpr(Expr p0, Expr p1)
    {
        isConstant_visited = -1;
        isConstant_computed = false;
        isConstant_initialized = false;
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

    public void setLeftOperand(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getLeftOperand()
    {
        return (Expr)getChild(0);
    }

    public Expr getLeftOperandNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setRightOperand(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getRightOperand()
    {
        return (Expr)getChild(1);
    }

    public Expr getRightOperandNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    public Constant constant()
    {
        ASTNode.State state = state();
        return type().div(getLeftOperand().constant(), getRightOperand().constant());
    }

    public boolean isConstant()
    {
        if(isConstant_computed)
            return isConstant_value;
        ASTNode.State state = state();
        if(!isConstant_initialized)
        {
            isConstant_initialized = true;
            isConstant_value = false;
        }
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            do
            {
                isConstant_visited = state.CIRCLE_INDEX;
                state.CHANGE = false;
                boolean new_isConstant_value = isConstant_compute();
                if(new_isConstant_value != isConstant_value)
                    state.CHANGE = true;
                isConstant_value = new_isConstant_value;
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                isConstant_computed = true;
            } else
            {
                state.RESET_CYCLE = true;
                isConstant_compute();
                state.RESET_CYCLE = false;
                isConstant_computed = false;
                isConstant_initialized = false;
            }
            state.IN_CIRCLE = false;
            return isConstant_value;
        }
        if(isConstant_visited != state.CIRCLE_INDEX)
        {
            isConstant_visited = state.CIRCLE_INDEX;
            if(state.RESET_CYCLE)
            {
                isConstant_computed = false;
                isConstant_initialized = false;
                isConstant_visited = -1;
                return isConstant_value;
            }
            boolean new_isConstant_value = isConstant_compute();
            if(new_isConstant_value != isConstant_value)
                state.CHANGE = true;
            isConstant_value = new_isConstant_value;
            return isConstant_value;
        } else
        {
            return isConstant_value;
        }
    }

    private boolean isConstant_compute()
    {
        return getLeftOperand().isConstant() && getRightOperand().isConstant() && (!getRightOperand().type().isInt() || getRightOperand().constant().intValue() != 0);
    }

    public String printOp()
    {
        ASTNode.State state = state();
        return " / ";
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile MultiplicativeExpr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile ArithmeticExpr clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Binary clone()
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

    protected int isConstant_visited;
    protected boolean isConstant_computed;
    protected boolean isConstant_initialized;
    protected boolean isConstant_value;
}
