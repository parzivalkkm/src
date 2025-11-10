// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForStmt.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            BranchTargetStmt, VariableDeclaration, ExprStmt, ASTNode, 
//            List, Opt, Stmt, Expr, 
//            BreakStmt, ContinueStmt, SimpleSet, BooleanLiteral, 
//            VariableScope, Variable, TypeDecl, Modifiers, 
//            Body

public class ForStmt extends BranchTargetStmt
    implements Cloneable, VariableScope
{

    public void flushCache()
    {
        super.flushCache();
        targetOf_ContinueStmt_values = null;
        targetOf_BreakStmt_values = null;
        isDAafter_Variable_values = null;
        isDUafter_Variable_values = null;
        isDUbeforeCondition_Variable_values = null;
        localLookup_String_values = null;
        localVariableDeclaration_String_values = null;
        canCompleteNormally_computed = false;
        cond_label_computed = false;
        cond_label_value = null;
        begin_label_computed = false;
        begin_label_value = null;
        update_label_computed = false;
        update_label_value = null;
        end_label_computed = false;
        end_label_value = null;
        lookupVariable_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public ForStmt clone()
        throws CloneNotSupportedException
    {
        ForStmt node = (ForStmt)super.clone();
        node.targetOf_ContinueStmt_values = null;
        node.targetOf_BreakStmt_values = null;
        node.isDAafter_Variable_values = null;
        node.isDUafter_Variable_values = null;
        node.isDUbeforeCondition_Variable_values = null;
        node.localLookup_String_values = null;
        node.localVariableDeclaration_String_values = null;
        node.canCompleteNormally_computed = false;
        node.cond_label_computed = false;
        node.cond_label_value = null;
        node.begin_label_computed = false;
        node.begin_label_value = null;
        node.update_label_computed = false;
        node.update_label_value = null;
        node.end_label_computed = false;
        node.end_label_value = null;
        node.lookupVariable_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public ForStmt copy()
    {
        try
        {
            ForStmt node = clone();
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

    public ForStmt fullCopy()
    {
        ForStmt tree = copy();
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
        s.append("for(");
        if(getNumInitStmt() > 0)
            if(getInitStmt(0) instanceof VariableDeclaration)
            {
                int minDimension = 0x7fffffff;
                for(int i = 0; i < getNumInitStmt(); i++)
                {
                    VariableDeclaration v = (VariableDeclaration)getInitStmt(i);
                    minDimension = Math.min(minDimension, v.type().dimension());
                }

                VariableDeclaration v = (VariableDeclaration)getInitStmt(0);
                v.getModifiers().toString(s);
                s.append(v.type().elementType().typeName());
                for(int i = minDimension; i > 0; i--)
                    s.append("[]");

                for(int i = 0; i < getNumInitStmt(); i++)
                {
                    if(i != 0)
                        s.append(",");
                    v = (VariableDeclaration)getInitStmt(i);
                    s.append((new StringBuilder()).append(" ").append(v.name()).toString());
                    for(int j = v.type().dimension() - minDimension; j > 0; j--)
                        s.append("[]");

                    if(v.hasInit())
                    {
                        s.append(" = ");
                        v.getInit().toString(s);
                    }
                }

            } else
            if(getInitStmt(0) instanceof ExprStmt)
            {
                ExprStmt stmt = (ExprStmt)getInitStmt(0);
                stmt.getExpr().toString(s);
                for(int i = 1; i < getNumInitStmt(); i++)
                {
                    s.append(", ");
                    stmt = (ExprStmt)getInitStmt(i);
                    stmt.getExpr().toString(s);
                }

            } else
            {
                throw new Error((new StringBuilder()).append("Unexpected initializer in for loop: ").append(getInitStmt(0)).toString());
            }
        s.append("; ");
        if(hasCondition())
            getCondition().toString(s);
        s.append("; ");
        if(getNumUpdateStmt() > 0)
        {
            ExprStmt stmt = (ExprStmt)getUpdateStmt(0);
            stmt.getExpr().toString(s);
            for(int i = 1; i < getNumUpdateStmt(); i++)
            {
                s.append(", ");
                stmt = (ExprStmt)getUpdateStmt(i);
                stmt.getExpr().toString(s);
            }

        }
        s.append(") ");
        getStmt().toString(s);
    }

    public void typeCheck()
    {
        if(hasCondition())
        {
            TypeDecl cond = getCondition().type();
            if(!cond.isBoolean())
                error((new StringBuilder()).append("the type of \"").append(getCondition()).append("\" is ").append(cond.name()).append(" which is not boolean").toString());
        }
    }

    public void jimplify2(Body b)
    {
        for(int i = 0; i < getNumInitStmt(); i++)
            getInitStmt(i).jimplify2(b);

        b.addLabel(cond_label());
        getCondition().emitEvalBranch(b);
        if(getCondition().canBeTrue())
        {
            b.addLabel(begin_label());
            getStmt().jimplify2(b);
            b.addLabel(update_label());
            for(int i = 0; i < getNumUpdateStmt(); i++)
                getUpdateStmt(i).jimplify2(b);

            b.setLine(this);
            b.add(b.newGotoStmt(cond_label(), this));
        }
        if(canCompleteNormally())
            b.addLabel(end_label());
    }

    public ForStmt()
    {
        canCompleteNormally_computed = false;
        cond_label_computed = false;
        begin_label_computed = false;
        update_label_computed = false;
        end_label_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new List(), 0);
        setChild(new Opt(), 1);
        setChild(new List(), 2);
    }

    public ForStmt(List p0, Opt p1, List p2, soot.JastAddJ.Stmt p3)
    {
        canCompleteNormally_computed = false;
        cond_label_computed = false;
        begin_label_computed = false;
        update_label_computed = false;
        end_label_computed = false;
        setChild(p0, 0);
        setChild(p1, 1);
        setChild(p2, 2);
        setChild(p3, 3);
    }

    protected int numChildren()
    {
        return 4;
    }

    public boolean mayHaveRewrite()
    {
        return true;
    }

    public void setInitStmtList(List list)
    {
        setChild(list, 0);
    }

    public int getNumInitStmt()
    {
        return getInitStmtList().getNumChild();
    }

    public int getNumInitStmtNoTransform()
    {
        return getInitStmtListNoTransform().getNumChildNoTransform();
    }

    public soot.JastAddJ.Stmt getInitStmt(int i)
    {
        return (soot.JastAddJ.Stmt)getInitStmtList().getChild(i);
    }

    public void addInitStmt(soot.JastAddJ.Stmt node)
    {
        List list = parent != null && state != null ? getInitStmtList() : getInitStmtListNoTransform();
        list.addChild(node);
    }

    public void addInitStmtNoTransform(soot.JastAddJ.Stmt node)
    {
        List list = getInitStmtListNoTransform();
        list.addChild(node);
    }

    public void setInitStmt(soot.JastAddJ.Stmt node, int i)
    {
        List list = getInitStmtList();
        list.setChild(node, i);
    }

    public List getInitStmts()
    {
        return getInitStmtList();
    }

    public List getInitStmtsNoTransform()
    {
        return getInitStmtListNoTransform();
    }

    public List getInitStmtList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getInitStmtListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public void setConditionOpt(Opt opt)
    {
        setChild(opt, 1);
    }

    public boolean hasCondition()
    {
        return getConditionOpt().getNumChild() != 0;
    }

    public Expr getCondition()
    {
        return (Expr)getConditionOpt().getChild(0);
    }

    public void setCondition(Expr node)
    {
        getConditionOpt().setChild(node, 0);
    }

    public Opt getConditionOpt()
    {
        return (Opt)getChild(1);
    }

    public Opt getConditionOptNoTransform()
    {
        return (Opt)getChildNoTransform(1);
    }

    public void setUpdateStmtList(List list)
    {
        setChild(list, 2);
    }

    public int getNumUpdateStmt()
    {
        return getUpdateStmtList().getNumChild();
    }

    public int getNumUpdateStmtNoTransform()
    {
        return getUpdateStmtListNoTransform().getNumChildNoTransform();
    }

    public soot.JastAddJ.Stmt getUpdateStmt(int i)
    {
        return (soot.JastAddJ.Stmt)getUpdateStmtList().getChild(i);
    }

    public void addUpdateStmt(soot.JastAddJ.Stmt node)
    {
        List list = parent != null && state != null ? getUpdateStmtList() : getUpdateStmtListNoTransform();
        list.addChild(node);
    }

    public void addUpdateStmtNoTransform(soot.JastAddJ.Stmt node)
    {
        List list = getUpdateStmtListNoTransform();
        list.addChild(node);
    }

    public void setUpdateStmt(soot.JastAddJ.Stmt node, int i)
    {
        List list = getUpdateStmtList();
        list.setChild(node, i);
    }

    public List getUpdateStmts()
    {
        return getUpdateStmtList();
    }

    public List getUpdateStmtsNoTransform()
    {
        return getUpdateStmtListNoTransform();
    }

    public List getUpdateStmtList()
    {
        List list = (List)getChild(2);
        list.getNumChild();
        return list;
    }

    public List getUpdateStmtListNoTransform()
    {
        return (List)getChildNoTransform(2);
    }

    public void setStmt(soot.JastAddJ.Stmt node)
    {
        setChild(node, 3);
    }

    public soot.JastAddJ.Stmt getStmt()
    {
        return (soot.JastAddJ.Stmt)getChild(3);
    }

    public soot.JastAddJ.Stmt getStmtNoTransform()
    {
        return (soot.JastAddJ.Stmt)getChildNoTransform(3);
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
        if(hasCondition() && !getCondition().isDAafterFalse(v))
            return false;
        for(Iterator iter = targetBreaks().iterator(); iter.hasNext();)
        {
            BreakStmt stmt = (BreakStmt)iter.next();
            if(!stmt.isDAafterReachedFinallyBlocks(v))
                return false;
        }

        return true;
    }

    public boolean isDAafterInitialization(Variable v)
    {
        ASTNode.State state = state();
        return getNumInitStmt() != 0 ? getInitStmt(getNumInitStmt() - 1).isDAafter(v) : isDAbefore(v);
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
        if(hasCondition() && !getCondition().isDUafterFalse(v))
            return false;
        for(Iterator iter = targetBreaks().iterator(); iter.hasNext();)
        {
            BreakStmt stmt = (BreakStmt)iter.next();
            if(!stmt.isDUafterReachedFinallyBlocks(v))
                return false;
        }

        return true;
    }

    public boolean isDUafterInit(Variable v)
    {
        ASTNode.State state = state();
        return getNumInitStmt() != 0 ? getInitStmt(getNumInitStmt() - 1).isDUafter(v) : isDUbefore(v);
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
        if(!isDUafterInit(v))
            return false;
        return isDUafterUpdate(v);
    }

    public boolean isDUafterUpdate(Variable v)
    {
        ASTNode.State state = state();
        if(!isDUbeforeCondition(v))
            return false;
        if(getNumUpdateStmt() > 0)
            return getUpdateStmt(getNumUpdateStmt() - 1).isDUafter(v);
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

    public SimpleSet localLookup(String name)
    {
        Object _parameters = name;
        if(localLookup_String_values == null)
            localLookup_String_values = new HashMap(4);
        if(localLookup_String_values.containsKey(_parameters))
            return (SimpleSet)localLookup_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet localLookup_String_value = localLookup_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            localLookup_String_values.put(_parameters, localLookup_String_value);
        return localLookup_String_value;
    }

    private SimpleSet localLookup_compute(String name)
    {
        VariableDeclaration v = localVariableDeclaration(name);
        if(v != null)
            return v;
        else
            return lookupVariable(name);
    }

    public VariableDeclaration localVariableDeclaration(String name)
    {
        Object _parameters = name;
        if(localVariableDeclaration_String_values == null)
            localVariableDeclaration_String_values = new HashMap(4);
        if(localVariableDeclaration_String_values.containsKey(_parameters))
            return (VariableDeclaration)localVariableDeclaration_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        VariableDeclaration localVariableDeclaration_String_value = localVariableDeclaration_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            localVariableDeclaration_String_values.put(_parameters, localVariableDeclaration_String_value);
        return localVariableDeclaration_String_value;
    }

    private VariableDeclaration localVariableDeclaration_compute(String name)
    {
        for(int i = 0; i < getNumInitStmt(); i++)
            if(getInitStmt(i).declaresVariable(name))
                return (VariableDeclaration)getInitStmt(i);

        return null;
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
        return reachable() && hasCondition() && (!getCondition().isConstant() || !getCondition().isTrue()) || reachableBreak();
    }

    public boolean definesLabel()
    {
        ASTNode.State state = state();
        return true;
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

    public Stmt update_label()
    {
        if(update_label_computed)
            return update_label_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        update_label_value = update_label_compute();
        if(isFinal && num == state().boundariesCrossed)
            update_label_computed = true;
        return update_label_value;
    }

    private Stmt update_label_compute()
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
        return update_label();
    }

    public boolean modifiedInScope(Variable var)
    {
        ASTNode.State state = state();
        for(Iterator iterator = getInitStmtList().iterator(); iterator.hasNext();)
        {
            soot.JastAddJ.Stmt stmt = (soot.JastAddJ.Stmt)iterator.next();
            if(stmt.modifiedInScope(var))
                return true;
        }

        for(Iterator iterator1 = getUpdateStmtList().iterator(); iterator1.hasNext();)
        {
            soot.JastAddJ.Stmt stmt = (soot.JastAddJ.Stmt)iterator1.next();
            if(stmt.modifiedInScope(var))
                return true;
        }

        return getStmt().modifiedInScope(var);
    }

    public SimpleSet lookupVariable(String name)
    {
        Object _parameters = name;
        if(lookupVariable_String_values == null)
            lookupVariable_String_values = new HashMap(4);
        if(lookupVariable_String_values.containsKey(_parameters))
            return (SimpleSet)lookupVariable_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet lookupVariable_String_value = getParent().Define_SimpleSet_lookupVariable(this, null, name);
        if(isFinal && num == state().boundariesCrossed)
            lookupVariable_String_values.put(_parameters, lookupVariable_String_value);
        return lookupVariable_String_value;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getUpdateStmtListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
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
        {
            if(caller == getStmtNoTransform())
            {
                if(hasCondition() && getCondition().isDAafterTrue(v))
                    return true;
                return !hasCondition() && isDAafterInitialization(v);
            }
            if(caller == getConditionOptNoTransform())
                return isDAafterInitialization(v);
            if(caller == getInitStmtListNoTransform())
            {
                int i = caller.getIndexOfChild(child);
                return i != 0 ? getInitStmt(i - 1).isDAafter(v) : isDAbefore(v);
            } else
            {
                return getParent().Define_boolean_isDAbefore(this, caller, v);
            }
        }
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        if(caller == getUpdateStmtListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            if(!isDUbeforeCondition(v))
                return false;
            if(i == 0)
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
            } else
            {
                return getUpdateStmt(i - 1).isDUafter(v);
            }
        } else
        {
            if(caller == getStmtNoTransform())
                return isDUbeforeCondition(v) && (hasCondition() ? getCondition().isDUafterTrue(v) : isDUafterInit(v));
            if(caller == getConditionOptNoTransform())
                return isDUbeforeCondition(v);
            if(caller == getInitStmtListNoTransform())
            {
                int childIndex = caller.getIndexOfChild(child);
                return childIndex != 0 ? getInitStmt(childIndex - 1).isDUafter(v) : isDUbefore(v);
            } else
            {
                return getParent().Define_boolean_isDUbefore(this, caller, v);
            }
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getStmtNoTransform())
            return localLookup(name);
        if(caller == getUpdateStmtListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return localLookup(name);
        }
        if(caller == getConditionOptNoTransform())
            return localLookup(name);
        if(caller == getInitStmtListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return localLookup(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
        }
    }

    public VariableScope Define_VariableScope_outerScope(ASTNode caller, ASTNode child)
    {
        if(caller == getStmtNoTransform())
            return this;
        if(caller == getInitStmtListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return this;
        } else
        {
            return getParent().Define_VariableScope_outerScope(this, caller);
        }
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
            return reachable() && (!hasCondition() || !getCondition().isConstant() || !getCondition().isFalse());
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
        if(caller == getConditionOptNoTransform())
            return end_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_false_label(this, caller);
    }

    public Stmt Define_soot_jimple_Stmt_condition_true_label(ASTNode caller, ASTNode child)
    {
        if(caller == getConditionOptNoTransform())
            return begin_label();
        else
            return getParent().Define_soot_jimple_Stmt_condition_true_label(this, caller);
    }

    public ASTNode rewriteTo()
    {
        if(!hasCondition())
        {
            state().duringDU++;
            ASTNode result = rewriteRule0();
            state().duringDU--;
            return result;
        } else
        {
            return super.rewriteTo();
        }
    }

    private ForStmt rewriteRule0()
    {
        setCondition(new BooleanLiteral("true"));
        return this;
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
    protected Map localLookup_String_values;
    protected Map localVariableDeclaration_String_values;
    protected boolean canCompleteNormally_computed;
    protected boolean canCompleteNormally_value;
    protected boolean cond_label_computed;
    protected Stmt cond_label_value;
    protected boolean begin_label_computed;
    protected Stmt begin_label_value;
    protected boolean update_label_computed;
    protected Stmt update_label_value;
    protected boolean end_label_computed;
    protected Stmt end_label_value;
    protected Map lookupVariable_String_values;
}
