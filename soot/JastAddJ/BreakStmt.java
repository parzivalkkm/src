// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BreakStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            Stmt, FinallyHost, SynchronizedStmt, LabeledStmt, 
//            Variable, ASTNode, Body

public class BreakStmt extends Stmt
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        targetStmt_computed = false;
        targetStmt_value = null;
        finallyList_computed = false;
        finallyList_value = null;
        isDAafter_Variable_values = null;
        isDUafterReachedFinallyBlocks_Variable_values = null;
        isDAafterReachedFinallyBlocks_Variable_values = null;
        isDUafter_Variable_values = null;
        canCompleteNormally_computed = false;
        inSynchronizedBlock_computed = false;
        lookupLabel_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public BreakStmt clone()
        throws CloneNotSupportedException
    {
        BreakStmt node = (BreakStmt)super.clone();
        node.targetStmt_computed = false;
        node.targetStmt_value = null;
        node.finallyList_computed = false;
        node.finallyList_value = null;
        node.isDAafter_Variable_values = null;
        node.isDUafterReachedFinallyBlocks_Variable_values = null;
        node.isDAafterReachedFinallyBlocks_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.canCompleteNormally_computed = false;
        node.inSynchronizedBlock_computed = false;
        node.lookupLabel_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public BreakStmt copy()
    {
        try
        {
            BreakStmt node = clone();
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

    public BreakStmt fullCopy()
    {
        BreakStmt tree = copy();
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
        c.add(this);
    }

    public void nameCheck()
    {
        if(!hasLabel() && !insideLoop() && !insideSwitch())
            error("break outside switch or loop");
        else
        if(hasLabel())
        {
            LabeledStmt label = lookupLabel(getLabel());
            if(label == null)
                error("labeled break must have visible matching label");
        }
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append("break ");
        if(hasLabel())
            s.append(getLabel());
        s.append(";");
    }

    public void jimplify2(Body b)
    {
        ArrayList list = exceptionRanges();
        if(!inSynchronizedBlock())
            endExceptionRange(b, list);
        FinallyHost stmt;
        for(Iterator iter = finallyList().iterator(); iter.hasNext(); stmt.emitFinallyCode(b))
            stmt = (FinallyHost)iter.next();

        if(inSynchronizedBlock())
            endExceptionRange(b, list);
        b.setLine(this);
        b.add(b.newGotoStmt(targetStmt().break_label(), this));
        beginExceptionRange(b, list);
    }

    public BreakStmt()
    {
        targetStmt_computed = false;
        finallyList_computed = false;
        canCompleteNormally_computed = false;
        inSynchronizedBlock_computed = false;
    }

    public void init$Children()
    {
    }

    public BreakStmt(String p0)
    {
        targetStmt_computed = false;
        finallyList_computed = false;
        canCompleteNormally_computed = false;
        inSynchronizedBlock_computed = false;
        setLabel(p0);
    }

    public BreakStmt(Symbol p0)
    {
        targetStmt_computed = false;
        finallyList_computed = false;
        canCompleteNormally_computed = false;
        inSynchronizedBlock_computed = false;
        setLabel(p0);
    }

    protected int numChildren()
    {
        return 0;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setLabel(String value)
    {
        tokenString_Label = value;
    }

    public void setLabel(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setLabel is only valid for String lexemes");
        } else
        {
            tokenString_Label = (String)symbol.value;
            Labelstart = symbol.getStart();
            Labelend = symbol.getEnd();
            return;
        }
    }

    public String getLabel()
    {
        return tokenString_Label == null ? "" : tokenString_Label;
    }

    public boolean hasLabel()
    {
        ASTNode.State state = state();
        return !getLabel().equals("");
    }

    public Stmt targetStmt()
    {
        if(targetStmt_computed)
            return targetStmt_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        targetStmt_value = targetStmt_compute();
        if(isFinal && num == state().boundariesCrossed)
            targetStmt_computed = true;
        return targetStmt_value;
    }

    private Stmt targetStmt_compute()
    {
        return branchTarget(this);
    }

    public ArrayList finallyList()
    {
        if(finallyList_computed)
            return finallyList_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        finallyList_value = finallyList_compute();
        if(isFinal && num == state().boundariesCrossed)
            finallyList_computed = true;
        return finallyList_value;
    }

    private ArrayList finallyList_compute()
    {
        ArrayList list = new ArrayList();
        collectFinally(this, list);
        return list;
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
        return true;
    }

    public boolean isDUafterReachedFinallyBlocks(Variable v)
    {
        Object _parameters = v;
        if(isDUafterReachedFinallyBlocks_Variable_values == null)
            isDUafterReachedFinallyBlocks_Variable_values = new HashMap(4);
        if(isDUafterReachedFinallyBlocks_Variable_values.containsKey(_parameters))
            return ((Boolean)isDUafterReachedFinallyBlocks_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDUafterReachedFinallyBlocks_Variable_value = isDUafterReachedFinallyBlocks_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDUafterReachedFinallyBlocks_Variable_values.put(_parameters, Boolean.valueOf(isDUafterReachedFinallyBlocks_Variable_value));
        return isDUafterReachedFinallyBlocks_Variable_value;
    }

    private boolean isDUafterReachedFinallyBlocks_compute(Variable v)
    {
        if(!isDUbefore(v) && finallyList().isEmpty())
            return false;
        for(Iterator iter = finallyList().iterator(); iter.hasNext();)
        {
            FinallyHost f = (FinallyHost)iter.next();
            if(!f.isDUafterFinally(v))
                return false;
        }

        return true;
    }

    public boolean isDAafterReachedFinallyBlocks(Variable v)
    {
        Object _parameters = v;
        if(isDAafterReachedFinallyBlocks_Variable_values == null)
            isDAafterReachedFinallyBlocks_Variable_values = new HashMap(4);
        if(isDAafterReachedFinallyBlocks_Variable_values.containsKey(_parameters))
            return ((Boolean)isDAafterReachedFinallyBlocks_Variable_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean isDAafterReachedFinallyBlocks_Variable_value = isDAafterReachedFinallyBlocks_compute(v);
        if(isFinal && num == state().boundariesCrossed)
            isDAafterReachedFinallyBlocks_Variable_values.put(_parameters, Boolean.valueOf(isDAafterReachedFinallyBlocks_Variable_value));
        return isDAafterReachedFinallyBlocks_Variable_value;
    }

    private boolean isDAafterReachedFinallyBlocks_compute(Variable v)
    {
        if(isDAbefore(v))
            return true;
        if(finallyList().isEmpty())
            return false;
        for(Iterator iter = finallyList().iterator(); iter.hasNext();)
        {
            FinallyHost f = (FinallyHost)iter.next();
            if(!f.isDAafterFinally(v))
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
        return false;
    }

    public boolean inSynchronizedBlock()
    {
        if(inSynchronizedBlock_computed)
            return inSynchronizedBlock_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        inSynchronizedBlock_value = inSynchronizedBlock_compute();
        if(isFinal && num == state().boundariesCrossed)
            inSynchronizedBlock_computed = true;
        return inSynchronizedBlock_value;
    }

    private boolean inSynchronizedBlock_compute()
    {
        return !finallyList().isEmpty() && (finallyList().iterator().next() instanceof SynchronizedStmt);
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return false;
    }

    public LabeledStmt lookupLabel(String name)
    {
        Object _parameters = name;
        if(lookupLabel_String_values == null)
            lookupLabel_String_values = new HashMap(4);
        if(lookupLabel_String_values.containsKey(_parameters))
            return (LabeledStmt)lookupLabel_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        LabeledStmt lookupLabel_String_value = getParent().Define_LabeledStmt_lookupLabel(this, null, name);
        if(isFinal && num == state().boundariesCrossed)
            lookupLabel_String_values.put(_parameters, lookupLabel_String_value);
        return lookupLabel_String_value;
    }

    public boolean insideLoop()
    {
        ASTNode.State state = state();
        boolean insideLoop_value = getParent().Define_boolean_insideLoop(this, null);
        return insideLoop_value;
    }

    public boolean insideSwitch()
    {
        ASTNode.State state = state();
        boolean insideSwitch_value = getParent().Define_boolean_insideSwitch(this, null);
        return insideSwitch_value;
    }

    public ArrayList exceptionRanges()
    {
        ASTNode.State state = state();
        ArrayList exceptionRanges_value = getParent().Define_ArrayList_exceptionRanges(this, null);
        return exceptionRanges_value;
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

    protected String tokenString_Label;
    public int Labelstart;
    public int Labelend;
    protected boolean targetStmt_computed;
    protected Stmt targetStmt_value;
    protected boolean finallyList_computed;
    protected ArrayList finallyList_value;
    protected Map isDAafter_Variable_values;
    protected Map isDUafterReachedFinallyBlocks_Variable_values;
    protected Map isDAafterReachedFinallyBlocks_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected boolean inSynchronizedBlock_computed;
    protected boolean inSynchronizedBlock_value;
    protected Map lookupLabel_String_values;
}
