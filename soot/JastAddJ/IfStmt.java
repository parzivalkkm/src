// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IfStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Map;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            Stmt, Opt, ASTNode, Expr, 
//            TypeDecl, Variable, Body

public class IfStmt extends soot.JastAddJ.Stmt
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        canCompleteNormally_computed = false;
        else_branch_label_computed = false;
        else_branch_label_value = null;
        then_branch_label_computed = false;
        then_branch_label_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public IfStmt clone()
        throws CloneNotSupportedException
    {
        IfStmt node = (IfStmt)super.clone();
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.canCompleteNormally_computed = false;
        node.else_branch_label_computed = false;
        node.else_branch_label_value = null;
        node.then_branch_label_computed = false;
        node.then_branch_label_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public IfStmt copy()
    {
        try
        {
            IfStmt node = clone();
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

    public IfStmt fullCopy()
    {
        IfStmt tree = copy();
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

    public IfStmt(Expr cond, soot.JastAddJ.Stmt thenBranch)
    {
        this(cond, thenBranch, new Opt());
    }

    public IfStmt(Expr cond, soot.JastAddJ.Stmt thenBranch, soot.JastAddJ.Stmt elseBranch)
    {
        this(cond, thenBranch, new Opt(elseBranch));
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append("if(");
        getCondition().toString(s);
        s.append(") ");
        getThen().toString(s);
        if(hasElse())
        {
            s.append(indent());
            s.append("else ");
            getElse().toString(s);
        }
    }

    public void typeCheck()
    {
        TypeDecl cond = getCondition().type();
        if(!cond.isBoolean())
            error((new StringBuilder()).append("the type of \"").append(getCondition()).append("\" is ").append(cond.name()).append(" which is not boolean").toString());
    }

    public void jimplify2(Body b)
    {
        Stmt endBranch = newLabel();
        if(getCondition().isConstant())
        {
            if(getCondition().isTrue())
                getThen().jimplify2(b);
            else
            if(getCondition().isFalse() && hasElse())
                getElse().jimplify2(b);
        } else
        {
            Stmt elseBranch = else_branch_label();
            Stmt thenBranch = then_branch_label();
            getCondition().emitEvalBranch(b);
            b.addLabel(thenBranch);
            getThen().jimplify2(b);
            if(getThen().canCompleteNormally() && hasElse())
            {
                b.setLine(this);
                b.add(b.newGotoStmt(endBranch, this));
            }
            b.addLabel(elseBranch);
            if(hasElse())
                getElse().jimplify2(b);
        }
        if(getThen().canCompleteNormally() && hasElse())
            b.addLabel(endBranch);
    }

    public IfStmt()
    {
        canCompleteNormally_computed = false;
        else_branch_label_computed = false;
        then_branch_label_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new Opt(), 2);
    }

    public IfStmt(Expr p0, soot.JastAddJ.Stmt p1, Opt p2)
    {
        canCompleteNormally_computed = false;
        else_branch_label_computed = false;
        then_branch_label_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setChild(p2, 2);
    }

    protected int numChildren()
    {
        return 3;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setCondition(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getCondition()
    {
        return (Expr)getChild(0);
    }

    public Expr getConditionNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setThen(soot.JastAddJ.Stmt node)
    {
        setChild(node, 1);
    }

    public soot.JastAddJ.Stmt getThen()
    {
        return (soot.JastAddJ.Stmt)getChild(1);
    }

    public soot.JastAddJ.Stmt getThenNoTransform()
    {
        return (soot.JastAddJ.Stmt)getChildNoTransform(1);
    }

    public void setElseOpt(Opt opt)
    {
        setChild(opt, 2);
    }

    public boolean hasElse()
    {
        return getElseOpt().getNumChild() != 0;
    }

    public soot.JastAddJ.Stmt getElse()
    {
        return (soot.JastAddJ.Stmt)getElseOpt().getChild(0);
    }

    public void setElse(soot.JastAddJ.Stmt node)
    {
        getElseOpt().setChild(node, 0);
    }

    public Opt getElseOpt()
    {
        return (Opt)getChild(2);
    }

    public Opt getElseOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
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
        return hasElse() ? getThen().isDAafter(v) && getElse().isDAafter(v) : getThen().isDAafter(v) && getCondition().isDAafterFalse(v);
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
        return hasElse() ? getThen().isDUafter(v) && getElse().isDUafter(v) : getThen().isDUafter(v) && getCondition().isDUafterFalse(v);
    }

    public boolean canCompleteNormally()
    {
        if(canCompleteNormally_computed)
            return canCompleteNormally_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        canCompleteNormally_value = canCompleteNormally_compute();
        if(isFinal && num == state().boundariesCrossed)
            canCompleteNormally_computed = true;
        return canCompleteNormally_value;
    }

    private boolean canCompleteNormally_compute()
    {
        return reachable() && !hasElse() || getThen().canCompleteNormally() || hasElse() && getElse().canCompleteNormally();
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return true;
    }

    public Stmt else_branch_label()
    {
        if(else_branch_label_computed)
            return else_branch_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        else_branch_label_value = else_branch_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            else_branch_label_computed = true;
        return else_branch_label_value;
    }

    private Stmt else_branch_label_compute()
    {
        return newLabel();
    }

    public Stmt then_branch_label()
    {
        if(then_branch_label_computed)
            return then_branch_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        then_branch_label_value = then_branch_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            then_branch_label_computed = true;
        return then_branch_label_value;
    }

    private Stmt then_branch_label_compute()
    {
        return newLabel();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        if(getThen().modifiedInScope(var))
            return true;
        else
            return hasElse() && getElse().modifiedInScope(var);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getElseOptNoTransform())
            return getCondition().isDAafterFalse(v);
        if(caller == getThenNoTransform())
            return getCondition().isDAafterTrue(v);
        if(caller == getConditionNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getElseOptNoTransform())
            return getCondition().isDUafterFalse(v);
        if(caller == getThenNoTransform())
            return getCondition().isDUafterTrue(v);
        if(caller == getConditionNoTransform())
            return isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getElseOptNoTransform())
            return reachable();
        if(caller == getThenNoTransform())
            return reachable();
        else
            return getParent().Define_boolean_reachable(this, caller);
    }

    public boolean Define_boolean_reportUnreachable(ASTNode caller, ASTNode child)
    {
        if(caller == getElseOptNoTransform())
            return reachable();
        if(caller == getThenNoTransform())
            return reachable();
        else
            return getParent().Define_boolean_reportUnreachable(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_false_label(ASTNode caller, ASTNode child)
    {
        if(caller == getConditionNoTransform())
            return else_branch_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_false_label(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_true_label(ASTNode caller, ASTNode child)
    {
        if(caller == getConditionNoTransform())
            return then_branch_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_true_label(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile soot.JastAddJ.Stmt clone()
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

    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected boolean else_branch_label_computed;
    protected Stmt else_branch_label_value;
    protected boolean then_branch_label_computed;
    protected Stmt then_branch_label_value;
}
