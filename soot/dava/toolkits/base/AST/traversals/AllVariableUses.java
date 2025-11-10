// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AllVariableUses.java

package soot.dava.toolkits.base.AST.traversals;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.FieldRef;
import soot.jimple.Stmt;

public class AllVariableUses extends DepthFirstAdapter
{

    public AllVariableUses(ASTMethodNode node)
    {
        methodNode = node;
        init();
    }

    public AllVariableUses(boolean verbose, ASTMethodNode node)
    {
        super(verbose);
        methodNode = node;
        init();
    }

    public void init()
    {
        localsToUses = new HashMap();
        fieldsToUses = new HashMap();
    }

    public void inASTSynchronizedBlockNode(ASTSynchronizedBlockNode node)
    {
        Local local = node.getLocal();
        addLocalUse(local, node);
    }

    public void inASTSwitchNode(ASTSwitchNode node)
    {
        Value val = node.get_Key();
        List localUses = new ArrayList();
        List fieldUses = new ArrayList();
        if(val instanceof Local)
        {
            localUses.add(val);
            System.out.println((new StringBuilder()).append("Added ").append(val).append(" to local uses for switch").toString());
        } else
        if(val instanceof FieldRef)
        {
            fieldUses.add(val);
            System.out.println((new StringBuilder()).append("Added ").append(val).append(" to field uses for switch").toString());
        } else
        {
            List useBoxes = val.getUseBoxes();
            List localsOrFieldRefs = getUsesFromBoxes(useBoxes);
            Iterator it = localsOrFieldRefs.iterator();
            do
            {
                if(!it.hasNext())
                    break;
                Value temp = (Value)it.next();
                if(temp instanceof Local)
                {
                    localUses.add(temp);
                    System.out.println((new StringBuilder()).append("Added ").append(temp).append(" to local uses for switch").toString());
                } else
                if(temp instanceof FieldRef)
                {
                    fieldUses.add(temp);
                    System.out.println((new StringBuilder()).append("Added ").append(temp).append(" to field uses for switch").toString());
                }
            } while(true);
        }
        Local local;
        for(Iterator it = localUses.iterator(); it.hasNext(); addLocalUse(local, node))
            local = (Local)it.next();

        SootField sootField;
        for(Iterator it = fieldUses.iterator(); it.hasNext(); addFieldUse(sootField, node))
        {
            FieldRef field = (FieldRef)it.next();
            sootField = field.getField();
        }

    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        Stmt s;
        for(Iterator iterator = node.getStatements().iterator(); iterator.hasNext(); checkStatementUses(s, s))
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            s = as.get_Stmt();
        }

    }

    public void inASTForLoopNode(ASTForLoopNode node)
    {
        Stmt s;
        for(Iterator iterator = node.getInit().iterator(); iterator.hasNext(); checkStatementUses(s, node))
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            s = as.get_Stmt();
        }

        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
        Stmt s;
        for(Iterator iterator1 = node.getUpdate().iterator(); iterator1.hasNext(); checkStatementUses(s, node))
        {
            AugmentedStmt as = (AugmentedStmt)iterator1.next();
            s = as.get_Stmt();
        }

    }

    public void checkStatementUses(Stmt s, Object useNodeOrStatement)
    {
        List useBoxes = s.getUseBoxes();
        List uses = getUsesFromBoxes(useBoxes);
        Iterator it = uses.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Value temp = (Value)it.next();
            if(temp instanceof Local)
                addLocalUse((Local)temp, useNodeOrStatement);
            else
            if(temp instanceof FieldRef)
            {
                FieldRef field = (FieldRef)temp;
                SootField sootField = field.getField();
                addFieldUse(sootField, useNodeOrStatement);
            }
        } while(true);
    }

    public void checkConditionalUses(ASTCondition cond, ASTNode node)
    {
        List useList = getUseList(cond);
        Iterator it = useList.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Value temp = (Value)it.next();
            if(temp instanceof Local)
                addLocalUse((Local)temp, node);
            else
            if(temp instanceof FieldRef)
            {
                FieldRef field = (FieldRef)temp;
                SootField sootField = field.getField();
                addFieldUse(sootField, node);
            }
        } while(true);
    }

    public void inASTIfNode(ASTIfNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTIfElseNode(ASTIfElseNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTWhileNode(ASTWhileNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public void inASTDoWhileNode(ASTDoWhileNode node)
    {
        ASTCondition cond = node.get_Condition();
        checkConditionalUses(cond, node);
    }

    public List getUseList(ASTCondition cond)
    {
        ArrayList useList = new ArrayList();
        if(cond instanceof ASTAggregatedCondition)
        {
            useList.addAll(getUseList(((ASTAggregatedCondition)cond).getLeftOp()));
            useList.addAll(getUseList(((ASTAggregatedCondition)cond).getRightOp()));
            return useList;
        }
        if(cond instanceof ASTUnaryCondition)
        {
            List uses = new ArrayList();
            Value val = ((ASTUnaryCondition)cond).getValue();
            if((val instanceof Local) || (val instanceof FieldRef))
            {
                uses.add(val);
            } else
            {
                List useBoxes = val.getUseBoxes();
                uses = getUsesFromBoxes(useBoxes);
            }
            return uses;
        }
        if(cond instanceof ASTBinaryCondition)
        {
            Value val = ((ASTBinaryCondition)cond).getConditionExpr();
            List useBoxes = val.getUseBoxes();
            return getUsesFromBoxes(useBoxes);
        } else
        {
            throw new RuntimeException("Method getUseList in ASTUsesAndDefs encountered unknown condition type");
        }
    }

    private void addLocalUse(Local local, Object obj)
    {
        Object temp = localsToUses.get(local);
        List uses;
        if(temp == null)
            uses = new ArrayList();
        else
            uses = (ArrayList)temp;
        uses.add(obj);
        localsToUses.put(local, uses);
    }

    private void addFieldUse(SootField field, Object obj)
    {
        Object temp = fieldsToUses.get(field);
        List uses;
        if(temp == null)
            uses = new ArrayList();
        else
            uses = (ArrayList)temp;
        uses.add(obj);
        fieldsToUses.put(field, uses);
    }

    private List getUsesFromBoxes(List useBoxes)
    {
        ArrayList toReturn = new ArrayList();
        Iterator it = useBoxes.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Value val = ((ValueBox)it.next()).getValue();
            if((val instanceof Local) || (val instanceof FieldRef))
                toReturn.add(val);
        } while(true);
        return toReturn;
    }

    public List getUsesForField(SootField field)
    {
        Object temp = fieldsToUses.get(field);
        if(temp == null)
            return null;
        else
            return (List)temp;
    }

    public List getUsesForLocal(Local local)
    {
        Object temp = localsToUses.get(local);
        if(temp == null)
            return null;
        else
            return (List)temp;
    }

    ASTMethodNode methodNode;
    HashMap localsToUses;
    HashMap fieldsToUses;
}
