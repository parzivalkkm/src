// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.Value;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            BranchTargetStmt, ConstCase, List, ArrayAccess, 
//            MethodAccess, ASTNode, Expr, Block, 
//            BreakStmt, Case, DefaultCase, TypeDecl, 
//            ContinueStmt, Variable, Body, Constant, 
//            IntType, MethodDecl, Access, Stmt

public class SwitchStmt extends BranchTargetStmt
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
        defaultCase_computed = false;
        defaultCase_value = null;
        end_label_computed = false;
        end_label_value = null;
        typeInt_computed = false;
        typeInt_value = null;
        typeLong_computed = false;
        typeLong_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public SwitchStmt clone()
        throws CloneNotSupportedException
    {
        SwitchStmt node = (SwitchStmt)super.clone();
        node.targetOf_ContinueStmt_values = null;
        node.targetOf_BreakStmt_values = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.canCompleteNormally_computed = false;
        node.defaultCase_computed = false;
        node.defaultCase_value = null;
        node.end_label_computed = false;
        node.end_label_value = null;
        node.typeInt_computed = false;
        node.typeInt_value = null;
        node.typeLong_computed = false;
        node.typeLong_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public SwitchStmt copy()
    {
        try
        {
            SwitchStmt node = clone();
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

    public SwitchStmt fullCopy()
    {
        SwitchStmt tree = copy();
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
        s.append("switch (");
        getExpr().toString(s);
        s.append(")");
        getBlock().toString(s);
    }

    public void jimplify2(Body b)
    {
        Stmt cond_label = newLabel();
        Stmt switch_label = newLabel();
        b.setLine(this);
        b.add(b.newGotoStmt(cond_label, this));
        getBlock().jimplify2(b);
        if(canCompleteNormally())
        {
            b.setLine(this);
            b.add(b.newGotoStmt(end_label(), this));
        }
        b.addLabel(cond_label);
        Value expr = asImmediate(b, getExpr().eval(b));
        TreeMap map = new TreeMap();
        for(int i = 0; i < getBlock().getNumStmt(); i++)
            if(getBlock().getStmt(i) instanceof ConstCase)
            {
                ConstCase ca = (ConstCase)getBlock().getStmt(i);
                map.put(new Integer(ca.getValue().constant().intValue()), ca);
            }

        long low = map.isEmpty() ? 0L : ((Integer)map.firstKey()).intValue();
        long high = map.isEmpty() ? 0L : ((Integer)map.lastKey()).intValue();
        long tableSwitchSize = 8L + ((high - low) + 1L) * 4L;
        long lookupSwitchSize = 4L + (long)map.size() * 8L;
        b.addLabel(switch_label);
        Stmt defaultStmt = defaultCase() == null ? end_label() : defaultCase().label();
        if(tableSwitchSize < lookupSwitchSize)
        {
            ArrayList targets = new ArrayList();
            for(long i = low; i <= high; i++)
            {
                ConstCase ca = (ConstCase)map.get(new Integer((int)i));
                if(ca != null)
                    targets.add(ca.label());
                else
                    targets.add(defaultStmt);
            }

            b.setLine(this);
            b.add(b.newTableSwitchStmt(expr, (int)low, (int)high, targets, defaultStmt, this));
        } else
        {
            ArrayList targets = new ArrayList();
            ArrayList values = new ArrayList();
            ConstCase ca;
            for(Iterator iter = map.values().iterator(); iter.hasNext(); values.add(IntType.emitConstant(ca.getValue().constant().intValue())))
            {
                ca = (ConstCase)iter.next();
                targets.add(ca.label());
            }

            b.setLine(this);
            b.add(b.newLookupSwitchStmt(expr, values, targets, defaultStmt, this));
        }
        b.addLabel(end_label());
    }

    public void transformation()
    {
        if(getExpr().type().isEnumDecl())
        {
            TypeDecl type = getExpr().type();
            hostType().createEnumArray(type);
            hostType().createEnumMethod(type);
            setExpr(hostType().createEnumMethod(type).createBoundAccess(new List()).qualifiesAccess(new ArrayAccess(getExpr().qualifiesAccess(new MethodAccess("ordinal", new List())))));
        }
        super.transformation();
    }

    public SwitchStmt()
    {
        canCompleteNormally_computed = false;
        defaultCase_computed = false;
        end_label_computed = false;
        typeInt_computed = false;
        typeLong_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
    }

    public SwitchStmt(Expr p0, Block p1)
    {
        canCompleteNormally_computed = false;
        defaultCase_computed = false;
        end_label_computed = false;
        typeInt_computed = false;
        typeLong_computed = false;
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

    public void refined_Enums_SwitchStmt_typeCheck()
    {
        TypeDecl type = getExpr().type();
        if((!type.isIntegralType() || type.isLong()) && !type.isEnumDecl())
            error("Switch expression must be of char, byte, short, int, or enum type");
    }

    public void typeCheck()
    {
        TypeDecl type = getExpr().type();
        if((!type.isIntegralType() || type.isLong()) && !type.isEnumDecl() && !type.isString())
            error("Switch expression must be of type char, byte, short, int, enum, or string");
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
        return false;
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
        if(noDefaultLabel() && !getExpr().isDAafter(v))
            return false;
        if(switchLabelEndsBlock() && !getExpr().isDAafter(v))
            return false;
        if(!assignedAfterLastStmt(v))
            return false;
        for(Iterator iter = targetBreaks().iterator(); iter.hasNext();)
        {
            BreakStmt stmt = (BreakStmt)iter.next();
            if(!stmt.isDAafterReachedFinallyBlocks(v))
                return false;
        }

        return true;
    }

    public boolean assignedAfterLastStmt(Variable v)
    {
        ASTNode.State state = state();
        return getBlock().isDAafter(v);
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
        if(noDefaultLabel() && !getExpr().isDUafter(v))
            return false;
        if(switchLabelEndsBlock() && !getExpr().isDUafter(v))
            return false;
        if(!unassignedAfterLastStmt(v))
            return false;
        for(Iterator iter = targetBreaks().iterator(); iter.hasNext();)
        {
            BreakStmt stmt = (BreakStmt)iter.next();
            if(!stmt.isDUafterReachedFinallyBlocks(v))
                return false;
        }

        return true;
    }

    public boolean unassignedAfterLastStmt(Variable v)
    {
        ASTNode.State state = state();
        return getBlock().isDUafter(v);
    }

    public boolean switchLabelEndsBlock()
    {
        ASTNode.State state = state();
        return getBlock().getNumStmt() > 0 && (getBlock().getStmt(getBlock().getNumStmt() - 1) instanceof ConstCase);
    }

    public boolean lastStmtCanCompleteNormally()
    {
        ASTNode.State state = state();
        return getBlock().canCompleteNormally();
    }

    public boolean noStmts()
    {
        ASTNode.State state = state();
        for(int i = 0; i < getBlock().getNumStmt(); i++)
            if(!(getBlock().getStmt(i) instanceof Case))
                return false;

        return true;
    }

    public boolean noStmtsAfterLastLabel()
    {
        ASTNode.State state = state();
        return getBlock().getNumStmt() > 0 && (getBlock().getStmt(getBlock().getNumStmt() - 1) instanceof Case);
    }

    public boolean noDefaultLabel()
    {
        ASTNode.State state = state();
        for(int i = 0; i < getBlock().getNumStmt(); i++)
            if(getBlock().getStmt(i) instanceof DefaultCase)
                return false;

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
        return lastStmtCanCompleteNormally() || noStmts() || noStmtsAfterLastLabel() || noDefaultLabel() || reachableBreak();
    }

    public DefaultCase defaultCase()
    {
        if(defaultCase_computed)
            return defaultCase_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        defaultCase_value = defaultCase_compute();
        if(isFinal && num == state().boundariesCrossed)
            defaultCase_computed = true;
        return defaultCase_value;
    }

    private DefaultCase defaultCase_compute()
    {
        for(int i = 0; i < getBlock().getNumStmt(); i++)
            if(getBlock().getStmt(i) instanceof DefaultCase)
                return (DefaultCase)getBlock().getStmt(i);

        return null;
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

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        return getBlock().modifiedInScope(var);
    }

    public TypeDecl typeInt()
    {
        if(typeInt_computed)
            return typeInt_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeInt_value = getParent().Define_TypeDecl_typeInt(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeInt_computed = true;
        return typeInt_value;
    }

    public TypeDecl typeLong()
    {
        if(typeLong_computed)
            return typeLong_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeLong_value = getParent().Define_TypeDecl_typeLong(this, null);
        if(isFinal && num == state().boundariesCrossed)
            typeLong_computed = true;
        return typeLong_value;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getBlockNoTransform())
            return getExpr().isDAafter(v);
        if(caller == getExprNoTransform())
        {
            if(((ASTNode)v).isDescendantTo(this))
            {
                return false;
            } else
            {
                boolean result = isDAbefore(v);
                return result;
            }
        } else
        {
            return getParent().Define_boolean_isDAbefore(this, caller, v);
        }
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

    public boolean Define_boolean_insideSwitch(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return true;
        else
            return getParent().Define_boolean_insideSwitch(this, caller);
    }

    public Case Define_Case_bind(ASTNode caller, ASTNode child, Case c)
    {
        if(caller == getBlockNoTransform())
        {
            Block b = getBlock();
            for(int i = 0; i < b.getNumStmt(); i++)
                if((b.getStmt(i) instanceof Case) && ((Case)b.getStmt(i)).constValue(c))
                    return (Case)b.getStmt(i);

            return null;
        } else
        {
            return getParent().Define_Case_bind(this, caller, c);
        }
    }

    public TypeDecl Define_TypeDecl_switchType(ASTNode caller, ASTNode child)
    {
        if(caller == getBlockNoTransform())
            return getExpr().type();
        else
            return getParent().Define_TypeDecl_switchType(this, caller);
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
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected boolean defaultCase_computed;
    protected DefaultCase defaultCase_value;
    protected boolean end_label_computed;
    protected Stmt end_label_value;
    protected boolean typeInt_computed;
    protected TypeDecl typeInt_value;
    protected boolean typeLong_computed;
    protected TypeDecl typeLong_value;
}
