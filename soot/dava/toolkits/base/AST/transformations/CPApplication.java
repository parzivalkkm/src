// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CPApplication.java

package soot.dava.toolkits.base.AST.transformations;

import java.util.*;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.internal.AST.*;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.dava.toolkits.base.AST.structuredAnalysis.*;
import soot.jimple.FieldRef;
import soot.jimple.Stmt;

public class CPApplication extends DepthFirstAdapter
{

    public CPApplication(ASTMethodNode AST, HashMap constantValueFields, HashMap classNameFieldNameToSootFieldMapping)
    {
        cp = null;
        className = null;
        className = AST.getDavaBody().getMethod().getDeclaringClass().getName();
        cp = new CP(AST, constantValueFields, classNameFieldNameToSootFieldMapping);
    }

    public CPApplication(boolean verbose, ASTMethodNode AST, HashMap constantValueFields, HashMap classNameFieldNameToSootFieldMapping)
    {
        super(verbose);
        cp = null;
        className = null;
        className = AST.getDavaBody().getMethod().getDeclaringClass().getName();
        cp = new CP(AST, constantValueFields, classNameFieldNameToSootFieldMapping);
    }

    public void inASTSwitchNode(ASTSwitchNode node)
    {
        Object obj = cp.getBeforeSet(node);
        if(obj == null || !(obj instanceof CPFlowSet))
            return;
        CPFlowSet beforeSet = (CPFlowSet)obj;
        Value key = node.get_Key();
        if(key instanceof Local)
        {
            Local useLocal = (Local)key;
            Object value = beforeSet.contains(className, useLocal.toString());
            if(value != null)
            {
                Value newValue = CPHelper.createConstant(value);
                if(newValue != null)
                    node.set_Key(newValue);
            }
        } else
        if(key instanceof FieldRef)
        {
            FieldRef useField = (FieldRef)key;
            SootField usedSootField = useField.getField();
            Object value = beforeSet.contains(usedSootField.getDeclaringClass().getName(), usedSootField.getName().toString());
            if(value != null)
            {
                Value newValue = CPHelper.createConstant(value);
                if(newValue != null)
                    node.set_Key(newValue);
            }
        }
    }

    public void inASTForLoopNode(ASTForLoopNode node)
    {
        Object obj = node.getInit().iterator();
        do
        {
            if(!((Iterator) (obj)).hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)((Iterator) (obj)).next();
            Stmt s = as.get_Stmt();
            List useBoxes = s.getUseBoxes();
            Object obj = cp.getBeforeSet(s);
            if(obj != null && (obj instanceof CPFlowSet))
            {
                CPFlowSet beforeSet = (CPFlowSet)obj;
                substituteUses(useBoxes, beforeSet);
            }
        } while(true);
        obj = cp.getAfterSet(node);
        if(obj == null || !(obj instanceof CPFlowSet))
            return;
        CPFlowSet afterSet = (CPFlowSet)obj;
        ASTCondition cond = node.get_Condition();
        changedCondition(cond, afterSet);
        List useBoxes;
        for(Iterator iterator = node.getUpdate().iterator(); iterator.hasNext(); substituteUses(useBoxes, afterSet))
        {
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            useBoxes = s.getUseBoxes();
        }

    }

    public void inASTWhileNode(ASTWhileNode node)
    {
        Object obj = cp.getAfterSet(node);
        if(obj == null || !(obj instanceof CPFlowSet))
        {
            return;
        } else
        {
            CPFlowSet afterSet = (CPFlowSet)obj;
            ASTCondition cond = node.get_Condition();
            changedCondition(cond, afterSet);
            return;
        }
    }

    public void inASTDoWhileNode(ASTDoWhileNode node)
    {
        Object obj = cp.getAfterSet(node);
        if(obj == null || !(obj instanceof CPFlowSet))
        {
            return;
        } else
        {
            CPFlowSet afterSet = (CPFlowSet)obj;
            ASTCondition cond = node.get_Condition();
            changedCondition(cond, afterSet);
            return;
        }
    }

    public void inASTIfNode(ASTIfNode node)
    {
        Object obj = cp.getBeforeSet(node);
        if(obj == null || !(obj instanceof CPFlowSet))
        {
            return;
        } else
        {
            CPFlowSet beforeSet = (CPFlowSet)obj;
            ASTCondition cond = node.get_Condition();
            changedCondition(cond, beforeSet);
            return;
        }
    }

    public void inASTIfElseNode(ASTIfElseNode node)
    {
        Object obj = cp.getBeforeSet(node);
        if(obj == null || !(obj instanceof CPFlowSet))
        {
            return;
        } else
        {
            CPFlowSet beforeSet = (CPFlowSet)obj;
            ASTCondition cond = node.get_Condition();
            changedCondition(cond, beforeSet);
            return;
        }
    }

    public ASTCondition changedCondition(ASTCondition cond, CPFlowSet set)
    {
        if(cond instanceof ASTAggregatedCondition)
        {
            ASTCondition left = changedCondition(((ASTAggregatedCondition)cond).getLeftOp(), set);
            ASTCondition right = changedCondition(((ASTAggregatedCondition)cond).getRightOp(), set);
            ((ASTAggregatedCondition)cond).setLeftOp(left);
            ((ASTAggregatedCondition)cond).setRightOp(right);
            return cond;
        }
        if(cond instanceof ASTUnaryCondition)
        {
            Value val = ((ASTUnaryCondition)cond).getValue();
            if(val instanceof Local)
            {
                Object value = set.contains(className, ((Local)val).toString());
                if(value != null)
                {
                    Value newValue = CPHelper.createConstant(value);
                    if(newValue != null)
                        ((ASTUnaryCondition)cond).setValue(newValue);
                }
            } else
            if(val instanceof FieldRef)
            {
                FieldRef useField = (FieldRef)val;
                SootField usedSootField = useField.getField();
                Object value = set.contains(usedSootField.getDeclaringClass().getName(), usedSootField.getName().toString());
                if(value != null)
                {
                    Value newValue = CPHelper.createConstant(value);
                    if(newValue != null)
                        ((ASTUnaryCondition)cond).setValue(newValue);
                }
            } else
            {
                substituteUses(val.getUseBoxes(), set);
            }
            return cond;
        }
        if(cond instanceof ASTBinaryCondition)
        {
            Value val = ((ASTBinaryCondition)cond).getConditionExpr();
            substituteUses(val.getUseBoxes(), set);
            return cond;
        } else
        {
            throw new RuntimeException("Method getUseList in ASTUsesAndDefs encountered unknown condition type");
        }
    }

    public void inASTStatementSequenceNode(ASTStatementSequenceNode node)
    {
        Iterator iterator = node.getStatements().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)iterator.next();
            Stmt s = as.get_Stmt();
            List useBoxes = s.getUseBoxes();
            Object obj = cp.getBeforeSet(s);
            if(obj != null && (obj instanceof CPFlowSet))
            {
                CPFlowSet beforeSet = (CPFlowSet)obj;
                substituteUses(useBoxes, beforeSet);
            }
        } while(true);
    }

    public void substituteUses(List useBoxes, CPFlowSet beforeSet)
    {
        Iterator useIt = useBoxes.iterator();
        do
        {
            if(!useIt.hasNext())
                break;
            Object useObj = useIt.next();
            Value use = ((ValueBox)useObj).getValue();
            if(use instanceof Local)
            {
                Local useLocal = (Local)use;
                Object value = beforeSet.contains(className, useLocal.toString());
                if(value != null)
                {
                    Value newValue = CPHelper.createConstant(value);
                    if(newValue != null)
                        ((ValueBox)useObj).setValue(newValue);
                }
            } else
            if(use instanceof FieldRef)
            {
                FieldRef useField = (FieldRef)use;
                SootField usedSootField = useField.getField();
                Object value = beforeSet.contains(usedSootField.getDeclaringClass().getName(), usedSootField.getName().toString());
                if(value != null)
                {
                    Value newValue = CPHelper.createConstant(value);
                    if(newValue != null)
                        ((ValueBox)useObj).setValue(newValue);
                }
            }
        } while(true);
    }

    CP cp;
    String className;
}
