// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.Local;
import soot.jimple.Stmt;
import soot.tagkit.ThrowCreatedByCompilerTag;

// Referenced classes of package soot.JastAddJ:
//            Stmt, ASTNode, Expr, Block, 
//            FinallyHost, TypeDecl, Variable, Body

public class SynchronizedStmt extends soot.JastAddJ.Stmt
    implements Cloneable, FinallyHost
{

    public void flushCache()
    {
        super.flushCache();
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        canCompleteNormally_computed = false;
        monitor_Body_values = null;
        exceptionRanges_computed = false;
        exceptionRanges_value = null;
        label_begin_computed = false;
        label_begin_value = null;
        label_end_computed = false;
        label_end_value = null;
        label_finally_computed = false;
        label_finally_value = null;
        label_finally_block_computed = false;
        label_finally_block_value = null;
        label_exception_handler_computed = false;
        label_exception_handler_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public SynchronizedStmt clone()
        throws CloneNotSupportedException
    {
        SynchronizedStmt node = (SynchronizedStmt)super.clone();
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.canCompleteNormally_computed = false;
        node.monitor_Body_values = null;
        node.exceptionRanges_computed = false;
        node.exceptionRanges_value = null;
        node.label_begin_computed = false;
        node.label_begin_value = null;
        node.label_end_computed = false;
        node.label_end_value = null;
        node.label_finally_computed = false;
        node.label_finally_value = null;
        node.label_finally_block_computed = false;
        node.label_finally_block_value = null;
        node.label_exception_handler_computed = false;
        node.label_exception_handler_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public SynchronizedStmt copy()
    {
        try
        {
            SynchronizedStmt node = clone();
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

    public SynchronizedStmt fullCopy()
    {
        SynchronizedStmt tree = copy();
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

    public void collectFinally(soot.JastAddJ.Stmt branchStmt, ArrayList list)
    {
        list.add(this);
        super.collectFinally(branchStmt, list);
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append("synchronized(");
        getExpr().toString(s);
        s.append(") ");
        getBlock().toString(s);
    }

    public void typeCheck()
    {
        TypeDecl type = getExpr().type();
        if(!type.isReferenceType() || type.isNull())
            error("*** The type of the expression must be a reference");
    }

    public void emitFinallyCode(Body b)
    {
        b.setLine(this);
        b.add(b.newExitMonitorStmt(monitor(b), this));
    }

    public void jimplify2(Body b)
    {
        b.setLine(this);
        b.add(b.newEnterMonitorStmt(monitor(b), this));
        b.addLabel(label_begin());
        exceptionRanges().add(label_begin());
        getBlock().jimplify2(b);
        if(getBlock().canCompleteNormally())
        {
            emitFinallyCode(b);
            b.add(b.newGotoStmt(label_end(), this));
        }
        b.addLabel(label_exception_handler());
        Local l = b.newTemp(typeThrowable().getSootType());
        b.add(b.newIdentityStmt(l, b.newCaughtExceptionRef(this), this));
        emitFinallyCode(b);
        b.addLabel(label_end());
        Stmt throwStmt = b.newThrowStmt(l, this);
        throwStmt.addTag(new ThrowCreatedByCompilerTag());
        b.add(throwStmt);
        Iterator iter = exceptionRanges().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Stmt stmtBegin = (Stmt)iter.next();
            Stmt stmtEnd;
            if(iter.hasNext())
                stmtEnd = (Stmt)iter.next();
            else
                stmtEnd = label_end();
            if(stmtBegin != stmtEnd)
                b.addTrap(typeThrowable(), stmtBegin, stmtEnd, label_exception_handler());
        } while(true);
    }

    public SynchronizedStmt()
    {
        canCompleteNormally_computed = false;
        exceptionRanges_computed = false;
        label_begin_computed = false;
        label_end_computed = false;
        label_finally_computed = false;
        label_finally_block_computed = false;
        label_exception_handler_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public SynchronizedStmt(Expr p0, Block p1)
    {
        canCompleteNormally_computed = false;
        exceptionRanges_computed = false;
        label_begin_computed = false;
        label_end_computed = false;
        label_finally_computed = false;
        label_finally_block_computed = false;
        label_exception_handler_computed = false;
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

    public void setExpr(Expr node)
    {
        setChild(node, 0);
    }

    public Expr getExpr()
    {
        return (Expr)getChild(0);
    }

    public Expr getExprNoTransform()
    {
        return (Expr)getChildNoTransform(0);
    }

    public void setBlock(Block node)
    {
        setChild(node, 1);
    }

    public Block getBlock()
    {
        return (Block)getChild(1);
    }

    public Block getBlockNoTransform()
    {
        return (Block)getChildNoTransform(1);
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
        return getBlock().isDAafter(v);
    }

    public boolean isDUafterFinally(Variable v)
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isDAafterFinally(Variable v)
    {
        ASTNode.State state = state();
        return false;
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
        return getBlock().isDUafter(v);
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
        return getBlock().canCompleteNormally();
    }

    public Local monitor(Body b)
    {
        Object _parameters = b;
        if(monitor_Body_values == null)
            monitor_Body_values = new HashMap(4);
        if(monitor_Body_values.containsKey(_parameters))
            return (Local)monitor_Body_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        Local monitor_Body_value = monitor_compute(b);
        if(isFinal && num == state().boundariesCrossed)
            monitor_Body_values.put(_parameters, monitor_Body_value);
        return monitor_Body_value;
    }

    private Local monitor_compute(Body b)
    {
        return b.newTemp(getExpr().eval(b));
    }

    public boolean needsFinallyTrap()
    {
        ASTNode.State state = state();
        return enclosedByExceptionHandler();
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

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return getBlock().modifiedInScope(var);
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
        if(caller == getBlockNoTransform())
            return getExpr().isDAafter(v);
        if(caller == getExprNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBlockNoTransform())
            return getExpr().isDUafter(v);
        if(caller == getExprNoTransform())
            return isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return reachable();
        else
            return getParent().Define_boolean_reachable(this, caller);
    }

    public boolean Define_boolean_reportUnreachable(ASTNode caller, ASTNode child)
    {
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
        if(caller == getBlockNoTransform())
            return exceptionRanges();
        else
            return getParent().Define_ArrayList_exceptionRanges(this, caller);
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
    protected Map monitor_Body_values;
    protected boolean exceptionRanges_computed;
    protected ArrayList exceptionRanges_value;
    protected boolean label_begin_computed;
    protected Stmt label_begin_value;
    protected boolean label_end_computed;
    protected Stmt label_end_value;
    protected boolean label_finally_computed;
    protected Stmt label_finally_value;
    protected boolean label_finally_block_computed;
    protected Stmt label_finally_block_value;
    protected boolean label_exception_handler_computed;
    protected Stmt label_exception_handler_value;
}
