// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BranchTargetStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            Stmt, BreakStmt, ContinueStmt, ReturnStmt, 
//            LabeledStmt, BranchPropagation, ASTNode

public abstract class BranchTargetStmt extends Stmt
    implements Cloneable, BranchPropagation
{

    public void flushCache()
    {
        super.flushCache();
        reachableBreak_computed = false;
        reachableContinue_computed = false;
        targetBranches_computed = false;
        targetBranches_value = null;
        escapedBranches_computed = false;
        escapedBranches_value = null;
        branches_computed = false;
        branches_value = null;
        targetContinues_computed = false;
        targetContinues_value = null;
        targetBreaks_computed = false;
        targetBreaks_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public BranchTargetStmt clone()
        throws CloneNotSupportedException
    {
        BranchTargetStmt node = (BranchTargetStmt)super.clone();
        node.reachableBreak_computed = false;
        node.reachableContinue_computed = false;
        node.targetBranches_computed = false;
        node.targetBranches_value = null;
        node.escapedBranches_computed = false;
        node.escapedBranches_value = null;
        node.branches_computed = false;
        node.branches_value = null;
        node.targetContinues_computed = false;
        node.targetContinues_value = null;
        node.targetBreaks_computed = false;
        node.targetBreaks_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public void collectBranches(Collection c)
    {
        c.addAll(escapedBranches());
    }

    public Stmt branchTarget(Stmt branchStmt)
    {
        if(targetBranches().contains(branchStmt))
            return this;
        else
            return super.branchTarget(branchStmt);
    }

    public void collectFinally(Stmt branchStmt, ArrayList list)
    {
        if(targetBranches().contains(branchStmt))
        {
            return;
        } else
        {
            super.collectFinally(branchStmt, list);
            return;
        }
    }

    public BranchTargetStmt()
    {
        reachableBreak_computed = false;
        reachableContinue_computed = false;
        targetBranches_computed = false;
        escapedBranches_computed = false;
        branches_computed = false;
        targetContinues_computed = false;
        targetBreaks_computed = false;
    }

    public void init$Children()
    {
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public abstract boolean targetOf(ContinueStmt continuestmt);

    public abstract boolean targetOf(BreakStmt breakstmt);

    public boolean reachableBreak()
    {
        if(reachableBreak_computed)
            return reachableBreak_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        reachableBreak_value = reachableBreak_compute();
        if(isFinal && num == state().boundariesCrossed)
            reachableBreak_computed = true;
        return reachableBreak_value;
    }

    private boolean reachableBreak_compute()
    {
        for(Iterator iter = targetBreaks().iterator(); iter.hasNext();)
        {
            BreakStmt stmt = (BreakStmt)iter.next();
            if(stmt.reachable())
                return true;
        }

        return false;
    }

    public boolean reachableContinue()
    {
        if(reachableContinue_computed)
            return reachableContinue_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        reachableContinue_value = reachableContinue_compute();
        if(isFinal && num == state().boundariesCrossed)
            reachableContinue_computed = true;
        return reachableContinue_value;
    }

    private boolean reachableContinue_compute()
    {
        for(Iterator iter = targetContinues().iterator(); iter.hasNext();)
        {
            Stmt stmt = (Stmt)iter.next();
            if(stmt.reachable())
                return true;
        }

        return false;
    }

    public Collection targetBranches()
    {
        if(targetBranches_computed)
            return targetBranches_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        targetBranches_value = targetBranches_compute();
        if(isFinal && num == state().boundariesCrossed)
            targetBranches_computed = true;
        return targetBranches_value;
    }

    private Collection targetBranches_compute()
    {
        HashSet set = new HashSet();
        Iterator iter = branches().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Object o = iter.next();
            if((o instanceof ContinueStmt) && targetOf((ContinueStmt)o))
                set.add(o);
            if((o instanceof BreakStmt) && targetOf((BreakStmt)o))
                set.add(o);
        } while(true);
        return set;
    }

    public Collection escapedBranches()
    {
        if(escapedBranches_computed)
            return escapedBranches_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        escapedBranches_value = escapedBranches_compute();
        if(isFinal && num == state().boundariesCrossed)
            escapedBranches_computed = true;
        return escapedBranches_value;
    }

    private Collection escapedBranches_compute()
    {
        HashSet set = new HashSet();
        Iterator iter = branches().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Object o = iter.next();
            if((o instanceof ContinueStmt) && !targetOf((ContinueStmt)o))
                set.add(o);
            if((o instanceof BreakStmt) && !targetOf((BreakStmt)o))
                set.add(o);
            if(o instanceof ReturnStmt)
                set.add(o);
        } while(true);
        return set;
    }

    public Collection branches()
    {
        if(branches_computed)
            return branches_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        branches_value = branches_compute();
        if(isFinal && num == state().boundariesCrossed)
            branches_computed = true;
        return branches_value;
    }

    private Collection branches_compute()
    {
        HashSet set = new HashSet();
        super.collectBranches(set);
        return set;
    }

    public Collection targetContinues()
    {
        if(targetContinues_computed)
            return targetContinues_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        targetContinues_value = targetContinues_compute();
        if(isFinal && num == state().boundariesCrossed)
            targetContinues_computed = true;
        return targetContinues_value;
    }

    private Collection targetContinues_compute()
    {
        HashSet set = new HashSet();
        Iterator iter = targetBranches().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Object o = iter.next();
            if(o instanceof ContinueStmt)
                set.add(o);
        } while(true);
        if(getParent() instanceof LabeledStmt)
        {
            iter = ((LabeledStmt)getParent()).targetBranches().iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                Object o = iter.next();
                if(o instanceof ContinueStmt)
                    set.add(o);
            } while(true);
        }
        return set;
    }

    public Collection targetBreaks()
    {
        if(targetBreaks_computed)
            return targetBreaks_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        targetBreaks_value = targetBreaks_compute();
        if(isFinal && num == state().boundariesCrossed)
            targetBreaks_computed = true;
        return targetBreaks_value;
    }

    private Collection targetBreaks_compute()
    {
        HashSet set = new HashSet();
        Iterator iter = targetBranches().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Object o = iter.next();
            if(o instanceof BreakStmt)
                set.add(o);
        } while(true);
        return set;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Stmt clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected boolean reachableBreak_computed;
    protected boolean reachableBreak_value;
    protected boolean reachableContinue_computed;
    protected boolean reachableContinue_value;
    protected boolean targetBranches_computed;
    protected Collection targetBranches_value;
    protected boolean escapedBranches_computed;
    protected Collection escapedBranches_value;
    protected boolean branches_computed;
    protected Collection branches_value;
    protected boolean targetContinues_computed;
    protected Collection targetContinues_value;
    protected boolean targetBreaks_computed;
    protected Collection targetBreaks_value;
}
