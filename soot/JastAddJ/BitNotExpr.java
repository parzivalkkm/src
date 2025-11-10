// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BitNotExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Unary, ASTNode, Expr, TypeDecl, 
//            IntType, Body, Constant

public class BitNotExpr extends Unary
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

    public BitNotExpr clone()
        throws CloneNotSupportedException
    {
        BitNotExpr node = (BitNotExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public BitNotExpr copy()
    {
        try
        {
            BitNotExpr node = clone();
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

    public BitNotExpr fullCopy()
    {
        BitNotExpr tree = copy();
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

    public void typeCheck()
    {
        if(!getOperand().type().isIntegralType())
            error("unary ~ only operates on integral types");
    }

    public Value eval(Body b)
    {
        Value v = IntType.emitConstant(-1);
        soot.Local result = asLocal(b, b.newXorExpr(asImmediate(b, typeInt().emitCastTo(b, v, type(), this)), asImmediate(b, getOperand().eval(b)), this));
        return result;
    }

    public BitNotExpr()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public BitNotExpr(Expr p0)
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

    public void setOperand(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getOperand()
    {
        return (Expr)getChild(0);
    }

    public Expr getOperandNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public Constant constant()
    {
        ASTNode.State state = state();
        return type().bitNot(getOperand().constant());
    }

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return getOperand().isConstant();
    }

    public String printPreOp()
    {
        ASTNode.State state = state();
        return "~";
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
        return getOperand().type().unaryNumericPromotion();
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Unary clone()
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
