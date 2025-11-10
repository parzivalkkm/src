// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogNotExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import soot.Value;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            Unary, ASTNode, Expr, TypeDecl, 
//            Constant, Body, Variable

public class LogNotExpr extends Unary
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

    public LogNotExpr clone()
        throws CloneNotSupportedException
    {
        LogNotExpr node = (LogNotExpr)super.clone();
        node.type_computed = false;
        node.type_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public LogNotExpr copy()
    {
        try
        {
            LogNotExpr node = clone();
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

    public LogNotExpr fullCopy()
    {
        LogNotExpr tree = copy();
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
        if(!getOperand().type().isBoolean())
            error("unary ! only operates on boolean types");
    }

    public Value eval(Body b)
    {
        return emitBooleanCondition(b);
    }

    public void emitEvalBranch(Body b)
    {
        getOperand().emitEvalBranch(b);
    }

    public LogNotExpr()
    {
        type_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public LogNotExpr(Expr p0)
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

    public boolean isConstant()
    {
        ASTNode.State state = state();
        return getOperand().isConstant();
    }

    public Constant constant()
    {
        ASTNode.State state = state();
        return Constant.create(!getOperand().constant().booleanValue());
    }

    public boolean isDAafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return getOperand().isDAafterFalse(v) || isFalse();
    }

    public boolean isDAafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return getOperand().isDAafterTrue(v) || isTrue();
    }

    public boolean isDAafter(Variable v)
    {
        ASTNode.State state = state();
        return isDAafterTrue(v) && isDAafterFalse(v);
    }

    public boolean isDUafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return getOperand().isDUafterFalse(v);
    }

    public boolean isDUafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return getOperand().isDUafterTrue(v);
    }

    public boolean isDUafter(Variable v)
    {
        ASTNode.State state = state();
        return isDUafterTrue(v) && isDUafterFalse(v);
    }

    public String printPreOp()
    {
        ASTNode.State state = state();
        return "!";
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
        return typeBoolean();
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean canBeTrue()
    {
        ASTNode.State state = state();
        return getOperand().canBeFalse();
    }

    public boolean canBeFalse()
    {
        ASTNode.State state = state();
        return getOperand().canBeTrue();
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getOperandNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getOperandNoTransform())
            return isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public Stmt Define_soot_jimple_Stmt_condition_false_label(ASTNode caller, ASTNode child)
    {
        if(caller == getOperandNoTransform())
            return true_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_false_label(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_true_label(ASTNode caller, ASTNode child)
    {
        if(caller == getOperandNoTransform())
            return false_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_true_label(this, caller);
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
