// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            BranchTargetStmt, ASTNode, Stmt, Expr, 
//            BreakStmt, ContinueStmt, TypeDecl, Variable, 
//            Body

public class DoStmt extends BranchTargetStmt
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        targetOf_ContinueStmt_values = null;
        targetOf_BreakStmt_values = null;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        isDUbeforeCondition_Variable_values = null;
        canCompleteNormally_computed = false;
        begin_label_computed = false;
        begin_label_value = null;
        cond_label_computed = false;
        cond_label_value = null;
        end_label_computed = false;
        end_label_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public DoStmt clone()
        throws CloneNotSupportedException
    {
        DoStmt node = (DoStmt)super.clone();
        node.targetOf_ContinueStmt_values = null;
        node.targetOf_BreakStmt_values = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.isDUbeforeCondition_Variable_values = null;
        node.canCompleteNormally_computed = false;
        node.begin_label_computed = false;
        node.begin_label_value = null;
        node.cond_label_computed = false;
        node.cond_label_value = null;
        node.end_label_computed = false;
        node.end_label_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public DoStmt copy()
    {
        try
        {
            DoStmt node = clone();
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

    public DoStmt fullCopy()
    {
        DoStmt tree = copy();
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
        s.append(indent());
        s.append("do ");
        getStmt().toString(s);
        s.append("while(");
        getCondition().toString(s);
        s.append(");");
    }

    public void typeCheck()
    {
        TypeDecl cond = getCondition().type();
        if(!cond.isBoolean())
            error((new StringBuilder()).append("the type of \"").append(getCondition()).append("\" is ").append(cond.name()).append(" which is not boolean").toString());
    }

    public void jimplify2(Body b)
    {
        b.setLine(this);
        b.addLabel(begin_label());
        getStmt().jimplify2(b);
        b.addLabel(cond_label());
        getCondition().emitEvalBranch(b);
        if(canCompleteNormally())
            b.addLabel(end_label());
    }

    public DoStmt()
    {
        canCompleteNormally_computed = false;
        begin_label_computed = false;
        cond_label_computed = false;
        end_label_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public DoStmt(soot.JastAddJ.Stmt p0, Expr p1)
    {
        canCompleteNormally_computed = false;
        begin_label_computed = false;
        cond_label_computed = false;
        end_label_computed = false;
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

    public void setStmt(soot.JastAddJ.Stmt node)
    {
        setChild(node, 0);
    }

    public soot.JastAddJ.Stmt getStmt()
    {
        return (soot.JastAddJ.Stmt)getChild(0);
    }

    public soot.JastAddJ.Stmt getStmtNoTransform()
    {
        return (soot.JastAddJ.Stmt)getChildNoTransform(0);
    }

    public void setCondition(Expr node)
    {
        setChild(node, 1);
    }

    public Expr getCondition()
    {
        return (Expr)getChild(1);
    }

    public Expr getConditionNoTransform()
    {
        return (Expr)getChildNoTransform(1);
    }

    public boolean targetOf(ContinueStmt stmt)
    {
        Object _parameters = stmt;
        if(targetOf_ContinueStmt_values == null)
            targetOf_ContinueStmt_values = new HashMap(4);
        if(targetOf_ContinueStmt_values.containsKey(_parameters))
            return ((Boolean)targetOf_ContinueStmt_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean targetOf_ContinueStmt_value = targetOf_compute(stmt);
        if(isFinal && num == state().boundariesCrossed)
            targetOf_ContinueStmt_values.put(_parameters, Boolean.valueOf(targetOf_ContinueStmt_value));
        return targetOf_ContinueStmt_value;
    }

    private boolean targetOf_compute(ContinueStmt stmt)
    {
        return !stmt.hasLabel();
    }

    public boolean targetOf(BreakStmt stmt)
    {
        Object _parameters = stmt;
        if(targetOf_BreakStmt_values == null)
            targetOf_BreakStmt_values = new HashMap(4);
        if(targetOf_BreakStmt_values.containsKey(_parameters))
            return ((Boolean)targetOf_BreakStmt_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean targetOf_BreakStmt_value = targetOf_compute(stmt);
        if(isFinal && num == state().boundariesCrossed)
            targetOf_BreakStmt_values.put(_parameters, Boolean.valueOf(targetOf_BreakStmt_value));
        return targetOf_BreakStmt_value;
    }

    private boolean targetOf_compute(BreakStmt stmt)
    {
        return !stmt.hasLabel();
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
        if(!getCondition().isDAafterFalse(v))
            return false;
        for(Iterator iter = targetBreaks().iterator(); iter.hasNext();)
        {
            BreakStmt stmt = (BreakStmt)iter.next();
            if(!stmt.isDAafterReachedFinallyBlocks(v))
                return false;
        }

        return true;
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
        if(!isDUbeforeCondition(v))
            return false;
        if(!getCondition().isDUafterFalse(v))
            return false;
        for(Iterator iter = targetBreaks().iterator(); iter.hasNext();)
        {
            BreakStmt stmt = (BreakStmt)iter.next();
            if(!stmt.isDUafterReachedFinallyBlocks(v))
                return false;
        }

        return true;
    }

    public boolean isDUbeforeCondition(Variable v)
    {
        Object _parameters = v;
        if(isDUbeforeCondition_Variable_values == null)
            isDUbeforeCondition_Variable_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(isDUbeforeCondition_Variable_values.containsKey(_parameters))
        {
            Object _o = isDUbeforeCondition_Variable_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            isDUbeforeCondition_Variable_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(true);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_isDUbeforeCondition_Variable_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_isDUbeforeCondition_Variable_value = isDUbeforeCondition_compute(v);
                if(new_isDUbeforeCondition_Variable_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_isDUbeforeCondition_Variable_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                isDUbeforeCondition_Variable_values.put(_parameters, Boolean.valueOf(new_isDUbeforeCondition_Variable_value));
            } else
            {
                isDUbeforeCondition_Variable_values.remove(_parameters);
                state.RESET_CYCLE = true;
                isDUbeforeCondition_compute(v);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_isDUbeforeCondition_Variable_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_isDUbeforeCondition_Variable_value = isDUbeforeCondition_compute(v);
            if(state.RESET_CYCLE)
                isDUbeforeCondition_Variable_values.remove(_parameters);
            else
            if(new_isDUbeforeCondition_Variable_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_isDUbeforeCondition_Variable_value);
            }
            return new_isDUbeforeCondition_Variable_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean isDUbeforeCondition_compute(Variable v)
    {
        if(!getStmt().isDUafter(v))
            return false;
        for(Iterator iter = targetContinues().iterator(); iter.hasNext();)
        {
            ContinueStmt stmt = (ContinueStmt)iter.next();
            if(!stmt.isDUafterReachedFinallyBlocks(v))
                return false;
        }

        return true;
    }

    public boolean continueLabel()
    {
        ASTNode.State state = state();
        return true;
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
        return getStmt().canCompleteNormally() && (!getCondition().isConstant() || !getCondition().isTrue()) || reachableContinue() && (!getCondition().isConstant() || !getCondition().isTrue()) || reachableBreak();
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return true;
    }

    public Stmt begin_label()
    {
        if(begin_label_computed)
            return begin_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        begin_label_value = begin_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            begin_label_computed = true;
        return begin_label_value;
    }

    private Stmt begin_label_compute()
    {
        return newLabel();
    }

    public Stmt cond_label()
    {
        if(cond_label_computed)
            return cond_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        cond_label_value = cond_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            cond_label_computed = true;
        return cond_label_value;
    }

    private Stmt cond_label_compute()
    {
        return newLabel();
    }

    public Stmt end_label()
    {
        if(end_label_computed)
            return end_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        end_label_value = end_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            end_label_computed = true;
        return end_label_value;
    }

    private Stmt end_label_compute()
    {
        return newLabel();
    }

    public Stmt break_label()
    {
        ASTNode.State state = state();
        return end_label();
    }

    public Stmt continue_label()
    {
        ASTNode.State state = state();
        return cond_label();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return getStmt().modifiedInScope(var);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getConditionNoTransform())
        {
            if(!getStmt().isDAafter(v))
                return false;
            for(Iterator iter = targetContinues().iterator(); iter.hasNext();)
            {
                ContinueStmt stmt = (ContinueStmt)iter.next();
                if(!stmt.isDAafterReachedFinallyBlocks(v))
                    return false;
            }

            return true;
        } else
        if(caller == getStmtNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getConditionNoTransform())
            return isDUbeforeCondition(v);
        if(caller == getStmtNoTransform())
            return isDUbefore(v) && getCondition().isDUafterTrue(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public boolean Define_boolean_insideLoop(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtNoTransform())
            return true;
        else
            return getParent().Define_boolean_insideLoop(this, caller);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtNoTransform())
            return reachable();
        else
            return getParent().Define_boolean_reachable(this, caller);
    }

    public boolean Define_boolean_reportUnreachable(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtNoTransform())
            return reachable();
        else
            return getParent().Define_boolean_reportUnreachable(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_false_label(ASTNode caller, ASTNode child)
    {
        if(caller == getConditionNoTransform())
            return end_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_false_label(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_true_label(ASTNode caller, ASTNode child)
    {
        if(caller == getConditionNoTransform())
            return begin_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_true_label(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile BranchTargetStmt clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected Map targetOf_ContinueStmt_values;
    protected Map targetOf_BreakStmt_values;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected Map isDUbeforeCondition_Variable_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected boolean begin_label_computed;
    protected Stmt begin_label_value;
    protected boolean cond_label_computed;
    protected Stmt cond_label_value;
    protected boolean end_label_computed;
    protected Stmt end_label_value;
}
