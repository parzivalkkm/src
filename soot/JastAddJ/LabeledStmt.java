// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LabeledStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            BranchTargetStmt, ASTNode, Stmt, BreakStmt, 
//            ContinueStmt, Variable, Body

public class LabeledStmt extends BranchTargetStmt
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        targetOf_ContinueStmt_values = null;
        targetOf_BreakStmt_values = null;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        canCompleteNormally_computed = false;
        label_computed = false;
        label_value = null;
        end_label_computed = false;
        end_label_value = null;
        lookupLabel_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public LabeledStmt clone()
        throws CloneNotSupportedException
    {
        LabeledStmt node = (LabeledStmt)super.clone();
        node.targetOf_ContinueStmt_values = null;
        node.targetOf_BreakStmt_values = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.canCompleteNormally_computed = false;
        node.label_computed = false;
        node.label_value = null;
        node.end_label_computed = false;
        node.end_label_value = null;
        node.lookupLabel_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public LabeledStmt copy()
    {
        try
        {
            LabeledStmt node = clone();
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

    public LabeledStmt fullCopy()
    {
        LabeledStmt tree = copy();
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

    public void nameCheck()
    {
        LabeledStmt stmt = lookupLabel(getLabel());
        if(stmt != null && stmt.enclosingBodyDecl() == enclosingBodyDecl())
            error("Labels can not shadow labels in the same member");
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        s.append((new StringBuilder()).append(getLabel()).append(":").toString());
        getStmt().toString(s);
    }

    public void jimplify2(Body b)
    {
        b.setLine(this);
        b.addLabel(label());
        getStmt().jimplify2(b);
        b.addLabel(end_label());
    }

    public LabeledStmt()
    {
        canCompleteNormally_computed = false;
        label_computed = false;
        end_label_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
    }

    public LabeledStmt(String p0, soot.JastAddJ.Stmt p1)
    {
        canCompleteNormally_computed = false;
        label_computed = false;
        end_label_computed = false;
        setLabel(p0);
        setChild(p1, 0);
    }

    public LabeledStmt(Symbol p0, soot.JastAddJ.Stmt p1)
    {
        canCompleteNormally_computed = false;
        label_computed = false;
        end_label_computed = false;
        setLabel(p0);
        setChild(p1, 0);
    }

    protected int numChildren()
    {
        return 1;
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
        return stmt.hasLabel() && stmt.getLabel().equals(getLabel());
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
        return stmt.hasLabel() && stmt.getLabel().equals(getLabel());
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
        if(!getStmt().isDAafter(v))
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
        if(!getStmt().isDUafter(v))
            return false;
        for(Iterator iter = targetBreaks().iterator(); iter.hasNext();)
        {
            BreakStmt stmt = (BreakStmt)iter.next();
            if(!stmt.isDUafterReachedFinallyBlocks(v))
                return false;
        }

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
        return getStmt().canCompleteNormally() || reachableBreak();
    }

    public Stmt label()
    {
        if(label_computed)
            return label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        label_value = label_compute();
        if(isFinal && num == state().boundariesCrossed)
            label_computed = true;
        return label_value;
    }

    private Stmt label_compute()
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
        return getStmt().continue_label();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return getStmt().modifiedInScope(var);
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

    public LabeledStmt Define_LabeledStmt_lookupLabel(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getStmtNoTransform())
            return name.equals(getLabel()) ? this : lookupLabel(name);
        else
            return getParent().Define_LabeledStmt_lookupLabel(this, caller, name);
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getStmtNoTransform())
            return isDAbefore(v);
        else
            return getParent().Define_boolean_isDAbefore(this, caller, v);
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getStmtNoTransform())
            return isDUbefore(v);
        else
            return getParent().Define_boolean_isDUbefore(this, caller, v);
    }

    public boolean Define_boolean_reachable(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtNoTransform())
            return reachable();
        else
            return getParent().Define_boolean_reachable(this, caller);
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

    protected String tokenString_Label;
    public int Labelstart;
    public int Labelend;
    protected Map targetOf_ContinueStmt_values;
    protected Map targetOf_BreakStmt_values;
    protected Map isDAafter_Variable_values;
    protected Map isDUafter_Variable_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected boolean label_computed;
    protected Stmt label_value;
    protected boolean end_label_computed;
    protected Stmt end_label_value;
    protected Map lookupLabel_String_values;
}
