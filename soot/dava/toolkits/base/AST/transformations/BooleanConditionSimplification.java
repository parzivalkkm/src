// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanConditionSimplification.java

package soot.dava.toolkits.base.AST.transformations;

import soot.BooleanType;
import soot.Value;
import soot.dava.internal.AST.*;
import soot.dava.internal.javaRep.DIntConstant;
import soot.dava.internal.javaRep.DNotExpr;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.*;

public class BooleanConditionSimplification extends DepthFirstAdapter
{

    public BooleanConditionSimplification(boolean verbose)
    {
        super(verbose);
    }

    public void caseASTStatementSequenceNode(ASTStatementSequenceNode aststatementsequencenode)
    {
    }

    public BooleanConditionSimplification()
    {
    }

    public void outASTIfNode(ASTIfNode node)
    {
        ASTCondition condition = node.get_Condition();
        if(condition instanceof ASTBinaryCondition)
        {
            ConditionExpr condExpr = ((ASTBinaryCondition)condition).getConditionExpr();
            Value unary = checkBooleanUse(condExpr);
            if(unary != null)
                node.set_Condition(new ASTUnaryCondition(unary));
        }
    }

    public void outASTIfElseNode(ASTIfElseNode node)
    {
        ASTCondition condition = node.get_Condition();
        if(condition instanceof ASTBinaryCondition)
        {
            ConditionExpr condExpr = ((ASTBinaryCondition)condition).getConditionExpr();
            Value unary = checkBooleanUse(condExpr);
            if(unary != null)
                node.set_Condition(new ASTUnaryCondition(unary));
        }
    }

    public void outASTWhileNode(ASTWhileNode node)
    {
        ASTCondition condition = node.get_Condition();
        if(condition instanceof ASTBinaryCondition)
        {
            ConditionExpr condExpr = ((ASTBinaryCondition)condition).getConditionExpr();
            Value unary = checkBooleanUse(condExpr);
            if(unary != null)
                node.set_Condition(new ASTUnaryCondition(unary));
        }
    }

    public void outASTDoWhileNode(ASTDoWhileNode node)
    {
        ASTCondition condition = node.get_Condition();
        if(condition instanceof ASTBinaryCondition)
        {
            ConditionExpr condExpr = ((ASTBinaryCondition)condition).getConditionExpr();
            Value unary = checkBooleanUse(condExpr);
            if(unary != null)
                node.set_Condition(new ASTUnaryCondition(unary));
        }
    }

    private Value checkBooleanUse(ConditionExpr condition)
    {
        if((condition instanceof NeExpr) || (condition instanceof EqExpr))
        {
            Value op1 = condition.getOp1();
            Value op2 = condition.getOp2();
            if(op1 instanceof DIntConstant)
            {
                soot.Type op1Type = ((DIntConstant)op1).type;
                if(op1Type instanceof BooleanType)
                    return decideCondition(op2, ((DIntConstant)op1).toString(), condition);
            } else
            if(op2 instanceof DIntConstant)
            {
                soot.Type op2Type = ((DIntConstant)op2).type;
                if(op2Type instanceof BooleanType)
                    return decideCondition(op1, ((DIntConstant)op2).toString(), condition);
            } else
            {
                return null;
            }
        }
        return null;
    }

    private Value decideCondition(Value A, String truthString, ConditionExpr condition)
    {
        int truthValue = 0;
        boolean notEqual = false;
        if(truthString.compareTo("false") == 0)
            truthValue = 0;
        else
        if(truthString.compareTo("true") == 0)
            truthValue = 1;
        else
            throw new RuntimeException();
        if(condition instanceof NeExpr)
            notEqual = true;
        else
        if(condition instanceof EqExpr)
            notEqual = false;
        else
            throw new RuntimeException();
        if(notEqual && truthValue == 0)
            return A;
        if(notEqual && truthValue == 1)
            if(A instanceof DNotExpr)
                return ((DNotExpr)A).getOp();
            else
                return new DNotExpr(A);
        if(!notEqual && truthValue == 0)
            if(A instanceof DNotExpr)
                return ((DNotExpr)A).getOp();
            else
                return new DNotExpr(A);
        if(!notEqual && truthValue == 1)
            return A;
        else
            throw new RuntimeException();
    }
}
