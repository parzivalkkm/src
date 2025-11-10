// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PreDecExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;

// Referenced classes of package soot.JastAddJ:
//            Unary, ASTNode, Expr, Variable, 
//            TypeDecl, Body

public class PreDecExpr extends Unary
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

    public PreDecExpr clone()
        throws CloneNotSupportedException
    {
        PreDecExpr node = (PreDecExpr)super.clone();
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public PreDecExpr copy()
    {
        try
        {
            PreDecExpr node = clone();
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

    public PreDecExpr fullCopy()
    {
        PreDecExpr tree = copy();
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

    public void definiteAssignment()
    {
        if(getOperand().isVariable())
        {
            Variable v = getOperand().varDecl();
            if(v != null && v.isFinal())
                error((new StringBuilder()).append("++ and -- can not be applied to final variable ").append(v).toString());
        }
    }

    protected boolean checkDUeverywhere(Variable v)
    {
        if(getOperand().isVariable() && getOperand().varDecl() == v && !isDAbefore(v))
            return false;
        else
            return super.checkDUeverywhere(v);
    }

    public void typeCheck()
    {
        if(!getOperand().isVariable())
            error("prefix decrement expression only work on variables");
        else
        if(!getOperand().type().isNumericType())
            error("unary decrement only operates on numeric types");
    }

    public Value eval(Body b)
    {
        return emitPrefix(b, -1);
    }

    public PreDecExpr()
    {
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public PreDecExpr(Expr p0)
    {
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

    public String printPreOp()
    {
        ASTNode.State state = state();
        return "--";
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        if(caller == getOperandNoTransform())
            return true;
        else
            return getParent().Define_boolean_isDest(this, caller);
    }

    public boolean Define_boolean_isIncOrDec(ASTNode caller, ASTNode child)
    {
        if(caller == getOperandNoTransform())
            return true;
        else
            return getParent().Define_boolean_isIncOrDec(this, caller);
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
}
