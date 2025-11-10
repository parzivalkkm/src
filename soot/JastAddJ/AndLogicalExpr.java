// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndLogicalExpr.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            LogicalExpr, ASTNode, Expr, Variable, 
//            Body, Constant, Binary

public class AndLogicalExpr extends LogicalExpr
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isDAafterTrue_Variable_values = null;
        isDAafterFalse_Variable_values = null;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        next_test_label_computed = false;
        next_test_label_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public AndLogicalExpr clone()
        throws CloneNotSupportedException
    {
        AndLogicalExpr node = (AndLogicalExpr)super.clone();
        node.isDAafterTrue_Variable_values = null;
        node.isDAafterFalse_Variable_values = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.next_test_label_computed = false;
        node.next_test_label_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public AndLogicalExpr copy()
    {
        try
        {
            AndLogicalExpr node = clone();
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

    public AndLogicalExpr fullCopy()
    {
        AndLogicalExpr tree = copy();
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

    public void emitEvalBranch(Body b)
    {
        b.setLine(this);
        getLeftOperand().emitEvalBranch(b);
        b.addLabel(next_test_label());
        if(getLeftOperand().canBeTrue())
        {
            getRightOperand().emitEvalBranch(b);
            if(getRightOperand().canBeTrue())
                b.add(b.newGotoStmt(true_label(), this));
        }
    }

    public AndLogicalExpr()
    {
        next_test_label_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public AndLogicalExpr(Expr p0, Expr p1)
    {
        next_test_label_computed = false;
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
        return Constant.create(left().constant().booleanValue() && right().constant().booleanValue());
    }

    public boolean isDAafterTrue(Variable v)
    {
        Object _parameters = v;
        if(isDAafterTrue_Variable_values == null)
            isDAafterTrue_Variable_values = new HashMap(4);
        if(isDAafterTrue_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafterTrue_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafterTrue_Variable_value = isDAafterTrue_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafterTrue_Variable_values.put(_parameters, Boolean.valueOf(isDAafterTrue_Variable_value));
        return isDAafterTrue_Variable_value;
    }

    private boolean isDAafterTrue_compute(Variable v)
    {
        return getRightOperand().isDAafterTrue(v) || isFalse();
    }

    public boolean isDAafterFalse(Variable v)
    {
        Object _parameters = v;
        if(isDAafterFalse_Variable_values == null)
            isDAafterFalse_Variable_values = new HashMap(4);
        if(isDAafterFalse_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafterFalse_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafterFalse_Variable_value = isDAafterFalse_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafterFalse_Variable_values.put(_parameters, Boolean.valueOf(isDAafterFalse_Variable_value));
        return isDAafterFalse_Variable_value;
    }

    private boolean isDAafterFalse_compute(Variable v)
    {
        return getLeftOperand().isDAafterFalse(v) && getRightOperand().isDAafterFalse(v) || isTrue();
    }

    public boolean isDAafter(Variable v)
    {
        Object _parameters = v;
        if(isDAafter_Variable_values == null)
            isDAafter_Variable_values = new HashMap(4);
        if(isDAafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafter_Variable_value = isDAafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafter_Variable_values.put(_parameters, Boolean.valueOf(isDAafter_Variable_value));
        return isDAafter_Variable_value;
    }

    private boolean isDAafter_compute(Variable v)
    {
        return isDAafterTrue(v) && isDAafterFalse(v);
    }

    public boolean isDUafterTrue(Variable v)
    {
        ASTNode.State state = state();
        return getRightOperand().isDUafterTrue(v);
    }

    public boolean isDUafterFalse(Variable v)
    {
        ASTNode.State state = state();
        return getLeftOperand().isDUafterFalse(v) && getRightOperand().isDUafterFalse(v);
    }

    public boolean isDUafter(Variable v)
    {
        Object _parameters = v;
        if(isDUafter_Variable_values == null)
            isDUafter_Variable_values = new HashMap(4);
        if(isDUafter_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUafter_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUafter_Variable_value = isDUafter_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDUafter_Variable_values.put(_parameters, Boolean.valueOf(isDUafter_Variable_value));
        return isDUafter_Variable_value;
    }

    private boolean isDUafter_compute(Variable v)
    {
        return isDUafterTrue(v) && isDUafterFalse(v);
    }

    public String printOp()
    {
        ASTNode.State state = state();
        return " && ";
    }

    public boolean canBeTrue()
    {
        ASTNode.State state = state();
        return getLeftOperand().canBeTrue() && getRightOperand().canBeTrue();
    }

    public boolean canBeFalse()
    {
        ASTNode.State state = state();
        return getLeftOperand().canBeFalse() || getRightOperand().canBeFalse();
    }

    public Stmt next_test_label()
    {
        if(next_test_label_computed)
            return next_test_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        next_test_label_value = next_test_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            next_test_label_computed = true;
        return next_test_label_value;
    }

    private Stmt next_test_label_compute()
    {
        return newLabel();
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getRightOperandNoTransform())
            return getLeftOperand().isDAafterTrue(v);
        if(caller == getLeftOperandNoTransform())
            return isDAbefore(v);
        else
            return super.Define_boolean_isDAbefore(caller, child, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getRightOperandNoTransform())
            return getLeftOperand().isDUafterTrue(v);
        if(caller == getLeftOperandNoTransform())
            return isDUbefore(v);
        else
            return super.Define_boolean_isDUbefore(caller, child, v);
    }

    public Stmt Define_soot_jimple_Stmt_condition_false_label(ASTNode caller, ASTNode child)
    {
        if(caller == getRightOperandNoTransform())
            return false_label();
        if(caller == getLeftOperandNoTransform())
            return false_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_false_label(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_true_label(ASTNode caller, ASTNode child)
    {
        if(caller == getRightOperandNoTransform())
            return true_label();
        if(caller == getLeftOperandNoTransform())
            return next_test_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_true_label(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile LogicalExpr clone()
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

    protected Map isDAafterTrue_Variable_values;
    protected Map isDAafterFalse_Variable_values;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean next_test_label_computed;
    protected Stmt next_test_label_value;
}
