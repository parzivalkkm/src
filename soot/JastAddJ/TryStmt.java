// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.Body;
import soot.jimple.Stmt;
import soot.tagkit.ThrowCreatedByCompilerTag;
import soot.tagkit.TryCatchTag;

// Referenced classes of package soot.JastAddJ:
//            Stmt, BasicCatch, ASTNode, List, 
//            Opt, Block, CatchClause, TypeDecl, 
//            FinallyHost, Variable, Body, ParameterDeclaration

public class TryStmt extends soot.JastAddJ.Stmt
    implements Cloneable, FinallyHost
{

    public void flushCache()
    {
        super.flushCache();
        branches_computed = false;
        branches_value = null;
        branchesFromFinally_computed = false;
        branchesFromFinally_value = null;
        targetBranches_computed = false;
        targetBranches_value = null;
        escapedBranches_computed = false;
        escapedBranches_value = null;
        isDAafter_Variable_values = null;
        isDUbefore_Variable_values = null;
        isDUafter_Variable_values = null;
        catchableException_TypeDecl_values = null;
        canCompleteNormally_computed = false;
        label_begin_computed = false;
        label_begin_value = null;
        label_block_end_computed = false;
        label_block_end_value = null;
        label_end_computed = false;
        label_end_value = null;
        label_finally_computed = false;
        label_finally_value = null;
        label_finally_block_computed = false;
        label_finally_block_value = null;
        label_exception_handler_computed = false;
        label_exception_handler_value = null;
        label_catch_end_computed = false;
        label_catch_end_value = null;
        exceptionRanges_computed = false;
        exceptionRanges_value = null;
        handlesException_TypeDecl_values = null;
        typeError_computed = false;
        typeError_value = null;
        typeRuntimeException_computed = false;
        typeRuntimeException_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public TryStmt clone()
        throws CloneNotSupportedException
    {
        TryStmt node = (TryStmt)super.clone();
        node.branches_computed = false;
        node.branches_value = null;
        node.branchesFromFinally_computed = false;
        node.branchesFromFinally_value = null;
        node.targetBranches_computed = false;
        node.targetBranches_value = null;
        node.escapedBranches_computed = false;
        node.escapedBranches_value = null;
        node.isDAafter_Variable_values = null;
        node.isDUbefore_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.catchableException_TypeDecl_values = null;
        node.canCompleteNormally_computed = false;
        node.label_begin_computed = false;
        node.label_begin_value = null;
        node.label_block_end_computed = false;
        node.label_block_end_value = null;
        node.label_end_computed = false;
        node.label_end_value = null;
        node.label_finally_computed = false;
        node.label_finally_value = null;
        node.label_finally_block_computed = false;
        node.label_finally_block_value = null;
        node.label_exception_handler_computed = false;
        node.label_exception_handler_value = null;
        node.label_catch_end_computed = false;
        node.label_catch_end_value = null;
        node.exceptionRanges_computed = false;
        node.exceptionRanges_value = null;
        node.handlesException_TypeDecl_values = null;
        node.typeError_computed = false;
        node.typeError_value = null;
        node.typeRuntimeException_computed = false;
        node.typeRuntimeException_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public TryStmt copy()
    {
        try
        {
            TryStmt node = clone();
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

    public TryStmt fullCopy()
    {
        TryStmt tree = copy();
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

    public void collectBranches(Collection c)
    {
        c.addAll(escapedBranches());
    }

    public soot.JastAddJ.Stmt branchTarget(soot.JastAddJ.Stmt branchStmt)
    {
        if(targetBranches().contains(branchStmt))
            return this;
        else
            return super.branchTarget(branchStmt);
    }

    public void collectFinally(soot.JastAddJ.Stmt branchStmt, ArrayList list)
    {
        if(hasFinally() && !branchesFromFinally().contains(branchStmt))
            list.add(this);
        if(targetBranches().contains(branchStmt))
        {
            return;
        } else
        {
            super.collectFinally(branchStmt, list);
            return;
        }
    }

    protected boolean reachedException(TypeDecl type)
    {
        boolean found = false;
        for(int i = 0; i < getNumCatchClause() && !found; i++)
            if(getCatchClause(i).handles(type))
                found = true;

        if(!found && (!hasFinally() || getFinally().canCompleteNormally()) && getBlock().reachedException(type))
            return true;
        for(int i = 0; i < getNumCatchClause(); i++)
            if(getCatchClause(i).reachedException(type))
                return true;

        return hasFinally() && getFinally().reachedException(type);
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append("try ");
        getBlock().toString(s);
        for(int i = 0; i < getNumCatchClause(); i++)
        {
            s.append(indent());
            getCatchClause(i).toString(s);
        }

        if(hasFinally())
        {
            s.append(indent());
            s.append("finally ");
            getFinally().toString(s);
        }
    }

    public void emitFinallyCode(soot.JastAddJ.Body b)
    {
        if(hasFinally())
        {
            getFinally().flushCaches();
            getFinally().jimplify2(b);
        }
    }

    public void jimplify2(soot.JastAddJ.Body b)
    {
        ArrayList ranges = exceptionRanges();
        b.addLabel(label_begin());
        ranges.add(label_begin());
        getBlock().jimplify2(b);
        Stmt label_block_end = null;
        Stmt label_end = null;
        if(getBlock().canCompleteNormally())
        {
            if(hasFinally() && getNumCatchClause() != 0)
            {
                label_block_end = label_block_end();
                b.addLabel(label_block_end);
            }
            emitFinallyCode(b);
            b.setLine(this);
            if((!hasFinally() || getFinally().canCompleteNormally()) && (getNumCatchClause() != 0 || hasFinally()))
                b.add(b.newGotoStmt(label_end = label_end(), this));
        }
        if(getNumCatchClause() != 0)
        {
            if(label_block_end == null)
                label_block_end = ((BasicCatch)getCatchClause(0)).label();
            ranges.add(label_block_end);
            ranges.add(label_block_end);
            for(int i = 0; i < getNumCatchClause(); i++)
            {
                getCatchClause(i).jimplify2(b);
                if(getCatchClause(i).getBlock().canCompleteNormally())
                {
                    b.setLine(getCatchClause(i));
                    endExceptionRange(b, ranges);
                    emitFinallyCode(b);
                    if(!hasFinally() || getFinally().canCompleteNormally())
                        b.add(b.newGotoStmt(label_end = label_end(), this));
                    beginExceptionRange(b, ranges);
                }
                b.setLine(getCatchClause(i));
            }

        }
        if(hasFinally())
        {
            b.addLabel(label_exception_handler());
            emitExceptionHandler(b);
            b.setLine(getFinally());
        }
        if(label_end != null)
            b.addLabel(label_end);
label0:
        for(int i = 0; i < getNumCatchClause(); i++)
        {
            Iterator iter = ranges.iterator();
            Stmt stmtEnd;
            do
            {
                if(!iter.hasNext())
                    continue label0;
                Stmt stmtBegin = (Stmt)iter.next();
                stmtEnd = (Stmt)iter.next();
                if(stmtBegin != stmtEnd)
                {
                    Stmt lbl = ((BasicCatch)getCatchClause(i)).label();
                    b.addTrap(((BasicCatch)getCatchClause(i)).getParameter().type(), stmtBegin, stmtEnd, lbl);
                    addFallThroughLabelTag(b, lbl, label_end);
                }
            } while(stmtEnd != label_block_end);
        }

        if(hasFinally())
        {
            Iterator iter = ranges.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                Stmt stmtBegin = (Stmt)iter.next();
                Stmt stmtEnd;
                if(iter.hasNext())
                    stmtEnd = (Stmt)iter.next();
                else
                    stmtEnd = label_exception_handler();
                if(stmtBegin != stmtEnd)
                {
                    Stmt lbl = label_exception_handler();
                    b.addTrap(typeThrowable(), stmtBegin, stmtEnd, lbl);
                    addFallThroughLabelTag(b, lbl, label_end);
                }
            } while(true);
        }
    }

    protected void addFallThroughLabelTag(soot.JastAddJ.Body b, Stmt handler, Stmt fallThrough)
    {
        Body body = b.body;
        TryCatchTag tag = (TryCatchTag)body.getTag("TryCatchTag");
        if(tag == null)
        {
            tag = new TryCatchTag();
            body.addTag(tag);
        }
        tag.register(handler, fallThrough);
    }

    public void emitExceptionHandler(soot.JastAddJ.Body b)
    {
        soot.Local l = b.newTemp(typeThrowable().getSootType());
        b.setLine(this);
        b.add(b.newIdentityStmt(l, b.newCaughtExceptionRef(this), this));
        emitFinallyCode(b);
        Stmt throwStmt = b.newThrowStmt(l, this);
        throwStmt.addTag(new ThrowCreatedByCompilerTag());
        b.add(throwStmt);
    }

    public TryStmt()
    {
        branches_computed = false;
        branchesFromFinally_computed = false;
        targetBranches_computed = false;
        escapedBranches_computed = false;
        canCompleteNormally_computed = false;
        label_begin_computed = false;
        label_block_end_computed = false;
        label_end_computed = false;
        label_finally_computed = false;
        label_finally_block_computed = false;
        label_exception_handler_computed = false;
        label_catch_end_computed = false;
        exceptionRanges_computed = false;
        typeError_computed = false;
        typeRuntimeException_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[3];
        setChild(new List(), 1);
        setChild(new Opt(), 2);
    }

    public TryStmt(Block p0, List p1, Opt p2)
    {
        branches_computed = false;
        branchesFromFinally_computed = false;
        targetBranches_computed = false;
        escapedBranches_computed = false;
        canCompleteNormally_computed = false;
        label_begin_computed = false;
        label_block_end_computed = false;
        label_end_computed = false;
        label_finally_computed = false;
        label_finally_block_computed = false;
        label_exception_handler_computed = false;
        label_catch_end_computed = false;
        exceptionRanges_computed = false;
        typeError_computed = false;
        typeRuntimeException_computed = false;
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

    public void setBlock(Block node)
    {
        setChild(node, 0);
    }

    public Block getBlock()
    {
        return (Block)getChild(0);
    }

    public Block getBlockNoTransform()
    {
        return (Block)getChildNoTransform(0);
    }

    public void setCatchClauseList(List list)
    {
        setChild(list, 1);
    }

    public int getNumCatchClause()
    {
        return getCatchClauseList().getNumChild();
    }

    public int getNumCatchClauseNoTransform()
    {
        return getCatchClauseListNoTransform().getNumChildNoTransform();
    }

    public CatchClause getCatchClause(int i)
    {
        return (CatchClause)getCatchClauseList().getChild(i);
    }

    public void addCatchClause(CatchClause node)
    {
        List list = parent != null && state != null ? getCatchClauseList() : getCatchClauseListNoTransform();
        list.addChild(node);
    }

    public void addCatchClauseNoTransform(CatchClause node)
    {
        List list = getCatchClauseListNoTransform();
        list.addChild(node);
    }

    public void setCatchClause(CatchClause node, int i)
    {
        List list = getCatchClauseList();
        list.setChild(node, i);
    }

    public List getCatchClauses()
    {
        return getCatchClauseList();
    }

    public List getCatchClausesNoTransform()
    {
        return getCatchClauseListNoTransform();
    }

    public List getCatchClauseList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getCatchClauseListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setFinallyOpt(Opt opt)
    {
        setChild(opt, 2);
    }

    public boolean hasFinally()
    {
        return getFinallyOpt().getNumChild() != 0;
    }

    public Block getFinally()
    {
        return (Block)getFinallyOpt().getChild(0);
    }

    public void setFinally(Block node)
    {
        getFinallyOpt().setChild(node, 0);
    }

    public Opt getFinallyOpt()
    {
        return (Opt)getChild(2);
    }

    public Opt getFinallyOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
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
        getBlock().collectBranches(set);
        for(int i = 0; i < getNumCatchClause(); i++)
            getCatchClause(i).collectBranches(set);

        return set;
    }

    public Collection branchesFromFinally()
    {
        if(branchesFromFinally_computed)
            return branchesFromFinally_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        branchesFromFinally_value = branchesFromFinally_compute();
        if(isFinal && num == state().boundariesCrossed)
            branchesFromFinally_computed = true;
        return branchesFromFinally_value;
    }

    private Collection branchesFromFinally_compute()
    {
        HashSet set = new HashSet();
        if(hasFinally())
            getFinally().collectBranches(set);
        return set;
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
        if(hasFinally() && !getFinally().canCompleteNormally())
            set.addAll(branches());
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
        if(hasFinally())
            set.addAll(branchesFromFinally());
        if(!hasFinally() || getFinally().canCompleteNormally())
            set.addAll(branches());
        return set;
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
        if(!hasFinally())
        {
            if(!getBlock().isDAafter(v))
                return false;
            for(int i = 0; i < getNumCatchClause(); i++)
                if(!getCatchClause(i).getBlock().isDAafter(v))
                    return false;

            return true;
        }
        if(getFinally().isDAafter(v))
            return true;
        if(!getBlock().isDAafter(v))
            return false;
        for(int i = 0; i < getNumCatchClause(); i++)
            if(!getCatchClause(i).getBlock().isDAafter(v))
                return false;

        return true;
    }

    public boolean isDUafterFinally(Variable v)
    {
        ASTNode.State state = state();
        return getFinally().isDUafter(v);
    }

    public boolean isDAafterFinally(Variable v)
    {
        ASTNode.State state = state();
        return getFinally().isDAafter(v);
    }

    public boolean isDUbefore(Variable v)
    {
        Object _parameters = v;
        if(isDUbefore_Variable_values == null)
            isDUbefore_Variable_values = new HashMap(4);
        ASTNode.State.CircularValue _value;
        if(isDUbefore_Variable_values.containsKey(_parameters))
        {
            Object _o = isDUbefore_Variable_values.get(_parameters);
            if(!(_o instanceof ASTNode.State.CircularValue))
                return ((Boolean)_o).booleanValue();
            _value = (ASTNode.State.CircularValue)_o;
        } else
        {
            _value = new ASTNode.State.CircularValue();
            isDUbefore_Variable_values.put(_parameters, _value);
            _value.value = Boolean.valueOf(true);
        }
        ASTNode.State state = state();
        if(!state.IN_CIRCLE)
        {
            state.IN_CIRCLE = true;
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            boolean new_isDUbefore_Variable_value;
            do
            {
                _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
                state.CHANGE = false;
                new_isDUbefore_Variable_value = isDUbefore_compute(v);
                if(new_isDUbefore_Variable_value != ((Boolean)_value.value).booleanValue())
                {
                    state.CHANGE = true;
                    _value.value = Boolean.valueOf(new_isDUbefore_Variable_value);
                }
                state.CIRCLE_INDEX++;
            } while(state.CHANGE);
            if(isFinal && num == state().boundariesCrossed)
            {
                isDUbefore_Variable_values.put(_parameters, Boolean.valueOf(new_isDUbefore_Variable_value));
            } else
            {
                isDUbefore_Variable_values.remove(_parameters);
                state.RESET_CYCLE = true;
                isDUbefore_compute(v);
                state.RESET_CYCLE = false;
            }
            state.IN_CIRCLE = false;
            return new_isDUbefore_Variable_value;
        }
        if(!(new Integer(state.CIRCLE_INDEX)).equals(Integer.valueOf(_value.visited)))
        {
            _value.visited = (new Integer(state.CIRCLE_INDEX)).intValue();
            boolean new_isDUbefore_Variable_value = isDUbefore_compute(v);
            if(state.RESET_CYCLE)
                isDUbefore_Variable_values.remove(_parameters);
            else
            if(new_isDUbefore_Variable_value != ((Boolean)_value.value).booleanValue())
            {
                state.CHANGE = true;
                _value.value = Boolean.valueOf(new_isDUbefore_Variable_value);
            }
            return new_isDUbefore_Variable_value;
        } else
        {
            return ((Boolean)_value.value).booleanValue();
        }
    }

    private boolean isDUbefore_compute(Variable v)
    {
        return super.isDUbefore(v);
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
        if(!hasFinally())
        {
            if(!getBlock().isDUafter(v))
                return false;
            for(int i = 0; i < getNumCatchClause(); i++)
                if(!getCatchClause(i).getBlock().isDUafter(v))
                    return false;

            return true;
        } else
        {
            return getFinally().isDUafter(v);
        }
    }

    public boolean catchableException(TypeDecl type)
    {
        Object _parameters = type;
        if(catchableException_TypeDecl_values == null)
            catchableException_TypeDecl_values = new HashMap(4);
        if(catchableException_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)catchableException_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean catchableException_TypeDecl_value = catchableException_compute(type);
        if(isFinal && num == state().boundariesCrossed)
            catchableException_TypeDecl_values.put(_parameters, Boolean.valueOf(catchableException_TypeDecl_value));
        return catchableException_TypeDecl_value;
    }

    private boolean catchableException_compute(TypeDecl type)
    {
        return getBlock().reachedException(type);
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
        boolean anyCatchClauseCompleteNormally = false;
        for(int i = 0; i < getNumCatchClause() && !anyCatchClauseCompleteNormally; i++)
            anyCatchClauseCompleteNormally = getCatchClause(i).getBlock().canCompleteNormally();

        return (getBlock().canCompleteNormally() || anyCatchClauseCompleteNormally) && (!hasFinally() || getFinally().canCompleteNormally());
    }

    public Stmt break_label()
    {
        ASTNode.State state = state();
        return label_finally();
    }

    public Stmt continue_label()
    {
        ASTNode.State state = state();
        return label_finally();
    }

    public Stmt label_begin()
    {
        if(label_begin_computed)
            return label_begin_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        label_begin_value = label_begin_compute();
        if(isFinal && num == state().boundariesCrossed)
            label_begin_computed = true;
        return label_begin_value;
    }

    private Stmt label_begin_compute()
    {
        return newLabel();
    }

    public Stmt label_block_end()
    {
        if(label_block_end_computed)
            return label_block_end_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        label_block_end_value = label_block_end_compute();
        if(isFinal && num == state().boundariesCrossed)
            label_block_end_computed = true;
        return label_block_end_value;
    }

    private Stmt label_block_end_compute()
    {
        return newLabel();
    }

    public Stmt label_end()
    {
        if(label_end_computed)
            return label_end_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        label_end_value = label_end_compute();
        if(isFinal && num == state().boundariesCrossed)
            label_end_computed = true;
        return label_end_value;
    }

    private Stmt label_end_compute()
    {
        return newLabel();
    }

    public Stmt label_finally()
    {
        if(label_finally_computed)
            return label_finally_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        label_finally_value = label_finally_compute();
        if(isFinal && num == state().boundariesCrossed)
            label_finally_computed = true;
        return label_finally_value;
    }

    private Stmt label_finally_compute()
    {
        return newLabel();
    }

    public Stmt label_finally_block()
    {
        if(label_finally_block_computed)
            return label_finally_block_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        label_finally_block_value = label_finally_block_compute();
        if(isFinal && num == state().boundariesCrossed)
            label_finally_block_computed = true;
        return label_finally_block_value;
    }

    private Stmt label_finally_block_compute()
    {
        return newLabel();
    }

    public Stmt label_exception_handler()
    {
        if(label_exception_handler_computed)
            return label_exception_handler_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        label_exception_handler_value = label_exception_handler_compute();
        if(isFinal && num == state().boundariesCrossed)
            label_exception_handler_computed = true;
        return label_exception_handler_value;
    }

    private Stmt label_exception_handler_compute()
    {
        return newLabel();
    }

    public Stmt label_catch_end()
    {
        if(label_catch_end_computed)
            return label_catch_end_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        label_catch_end_value = label_catch_end_compute();
        if(isFinal && num == state().boundariesCrossed)
            label_catch_end_computed = true;
        return label_catch_end_value;
    }

    private Stmt label_catch_end_compute()
    {
        return newLabel();
    }

    public boolean needsFinallyTrap()
    {
        ASTNode.State state = state();
        return getNumCatchClause() != 0 || enclosedByExceptionHandler();
    }

    public ArrayList exceptionRanges()
    {
        if(exceptionRanges_computed)
            return exceptionRanges_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        exceptionRanges_value = exceptionRanges_compute();
        if(isFinal && num == state().boundariesCrossed)
            exceptionRanges_computed = true;
        return exceptionRanges_value;
    }

    private ArrayList exceptionRanges_compute()
    {
        return new ArrayList();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        if(getBlock().modifiedInScope(var))
            return true;
        for(Iterator iterator = getCatchClauseList().iterator(); iterator.hasNext();)
        {
            CatchClause cc = (CatchClause)iterator.next();
            if(cc.modifiedInScope(var))
                return true;
        }

        return hasFinally() && getFinally().modifiedInScope(var);
    }

    public boolean handlesException(TypeDecl exceptionType)
    {
        Object _parameters = exceptionType;
        if(handlesException_TypeDecl_values == null)
            handlesException_TypeDecl_values = new HashMap(4);
        if(handlesException_TypeDecl_values.containsKey(_parameters))
            return ((Boolean)handlesException_TypeDecl_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean handlesException_TypeDecl_value = getParent().Define_boolean_handlesException(this, null, exceptionType);
        if(isFinal && num == state().boundariesCrossed)
            handlesException_TypeDecl_values.put(_parameters, Boolean.valueOf(handlesException_TypeDecl_value));
        return handlesException_TypeDecl_value;
    }

    public TypeDecl typeError()
    {
        if(typeError_computed)
            return typeError_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeError_value = getParent().Define_TypeDecl_typeError(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeError_computed = true;
        return typeError_value;
    }

    public TypeDecl typeRuntimeException()
    {
        if(typeRuntimeException_computed)
            return typeRuntimeException_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeRuntimeException_value = getParent().Define_TypeDecl_typeRuntimeException(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeRuntimeException_computed = true;
        return typeRuntimeException_value;
    }

    public boolean enclosedByExceptionHandler()
    {
        ASTNode.State state = state();
        boolean enclosedByExceptionHandler_value = getParent().Define_boolean_enclosedByExceptionHandler(this, null);
        return enclosedByExceptionHandler_value;
    }

    public TypeDecl typeThrowable()
    {
        ASTNode.State state = state();
        TypeDecl typeThrowable_value = getParent().Define_TypeDecl_typeThrowable(this, null);
        return typeThrowable_value;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getFinallyOptNoTransform())
            return isDAbefore(v);
        if(caller == getCatchClauseListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return getBlock().isDAbefore(v);
        }
        if(caller == getBlockNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getFinallyOptNoTransform())
        {
            if(!getBlock().isDUeverywhere(v))
                return false;
            for(int i = 0; i < getNumCatchClause(); i++)
                if(!getCatchClause(i).getBlock().unassignedEverywhere(v, this))
                    return false;

            return true;
        }
        if(caller == getCatchClauseListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            if(!getBlock().isDUafter(v))
                return false;
            return getBlock().isDUeverywhere(v);
        }
        if(caller == getBlockNoTransform())
            return isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public boolean Define_boolean_handlesException(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        if(caller == getBlockNoTransform())
        {
            for(int i = 0; i < getNumCatchClause(); i++)
                if(getCatchClause(i).handles(exceptionType))
                    return true;

            if(hasFinally() && !getFinally().canCompleteNormally())
                return true;
            else
                return handlesException(exceptionType);
        }
        if(caller == getCatchClauseListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            if(hasFinally() && !getFinally().canCompleteNormally())
                return true;
            else
                return handlesException(exceptionType);
        } else
        {
            return getParent().Define_boolean_handlesException(this, caller, exceptionType);
        }
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getFinallyOptNoTransform())
            return reachable();
        if(caller == getBlockNoTransform())
            return reachable();
        else
            return getParent().Define_boolean_reachable(this, caller);
    }

    public boolean Define_boolean_reachableCatchClause(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        if(caller == getCatchClauseListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            for(int i = 0; i < childIndex; i++)
                if(getCatchClause(i).handles(exceptionType))
                    return false;

            if(catchableException(exceptionType))
                return true;
            return exceptionType.mayCatch(typeError()) || exceptionType.mayCatch(typeRuntimeException());
        } else
        {
            return getParent().Define_boolean_reachableCatchClause(this, caller, exceptionType);
        }
    }

    public boolean Define_boolean_reportUnreachable(ASTNode caller, ASTNode child)
    {
        if(caller == getFinallyOptNoTransform())
            return reachable();
        if(caller == getCatchClauseListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return reachable();
        }
        if(caller == getBlockNoTransform())
            return reachable();
        else
            return getParent().Define_boolean_reportUnreachable(this, caller);
    }

    public boolean Define_boolean_enclosedByExceptionHandler(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return true;
        else
            return getParent().Define_boolean_enclosedByExceptionHandler(this, caller);
    }

    public ArrayList Define_ArrayList_exceptionRanges(ASTNode caller, ASTNode child)
    {
        if(caller == getCatchClauseListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return exceptionRanges();
        }
        if(caller == getBlockNoTransform())
            return exceptionRanges();
        else
            return getParent().Define_ArrayList_exceptionRanges(this, caller);
    }

    public Collection Define_Collection_TypeDecl__caughtExceptions(ASTNode caller, ASTNode child)
    {
        if(caller == getCatchClauseListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            Collection excp = new HashSet();
            getBlock().collectExceptions(excp, this);
            Collection caught = new LinkedList();
            Iterator iter = excp.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                TypeDecl exception = (TypeDecl)iter.next();
                if(getCatchClause(index).handles(exception))
                {
                    boolean already = false;
                    int i = 0;
                    do
                    {
                        if(i >= index)
                            break;
                        if(getCatchClause(i).handles(exception))
                        {
                            already = true;
                            break;
                        }
                        i++;
                    } while(true);
                    if(!already)
                        caught.add(exception);
                }
            } while(true);
            return caught;
        } else
        {
            return getParent().Define_Collection_TypeDecl__caughtExceptions(this, caller);
        }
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

    protected boolean branches_computed;
    protected Collection branches_value;
    protected boolean branchesFromFinally_computed;
    protected Collection branchesFromFinally_value;
    protected boolean targetBranches_computed;
    protected Collection targetBranches_value;
    protected boolean escapedBranches_computed;
    protected Collection escapedBranches_value;
    protected Map isDAafter_Variable_values;
    protected Map isDUbefore_Variable_values;
    protected Map isDUafter_Variable_values;
    protected Map catchableException_TypeDecl_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected boolean label_begin_computed;
    protected Stmt label_begin_value;
    protected boolean label_block_end_computed;
    protected Stmt label_block_end_value;
    protected boolean label_end_computed;
    protected Stmt label_end_value;
    protected boolean label_finally_computed;
    protected Stmt label_finally_value;
    protected boolean label_finally_block_computed;
    protected Stmt label_finally_block_value;
    protected boolean label_exception_handler_computed;
    protected Stmt label_exception_handler_value;
    protected boolean label_catch_end_computed;
    protected Stmt label_catch_end_value;
    protected boolean exceptionRanges_computed;
    protected ArrayList exceptionRanges_value;
    protected Map handlesException_TypeDecl_values;
    protected boolean typeError_computed;
    protected TypeDecl typeError_value;
    protected boolean typeRuntimeException_computed;
    protected TypeDecl typeRuntimeException_value;
}
