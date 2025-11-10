// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimplifyConditions.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import soot.BooleanType;
import soot.Value;
import soot.dava.internal.AST.*;
import soot.dava.internal.javaRep.DIntConstant;
import soot.dava.internal.javaRep.DNotExpr;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.*;

public class SimplifyConditions extends DepthFirstAdapter
{

    public SimplifyConditions()
    {
        changed = false;
    }

    public SimplifyConditions(boolean verbose)
    {
        super(verbose);
        changed = false;
    }

    public void fixedPoint(ASTControlFlowNode node)
    {
        do
        {
            if(DEBUG)
                System.out.println("Invoking simplify");
            changed = false;
            ASTCondition cond = node.get_Condition();
            ASTCondition returned = simplifyTheCondition(cond);
            if(returned != null)
                node.set_Condition(returned);
        } while(changed);
    }

    public void outASTIfNode(ASTIfNode node)
    {
        fixedPoint(node);
    }

    public void outASTIfElseNode(ASTIfElseNode node)
    {
        fixedPoint(node);
    }

    public void outASTWhileNode(ASTWhileNode node)
    {
        fixedPoint(node);
    }

    public void outASTDoWhileNode(ASTDoWhileNode node)
    {
        fixedPoint(node);
    }

    public void outASTForLoopNode(ASTForLoopNode node)
    {
        fixedPoint(node);
    }

    public ASTCondition applyDeMorgans(ASTAggregatedCondition aggCond)
    {
        ASTCondition left = aggCond.getLeftOp();
        ASTCondition right = aggCond.getRightOp();
        if(aggCond.isNotted() && (left instanceof ASTBinaryCondition) && (right instanceof ASTBinaryCondition))
        {
            left.flip();
            right.flip();
            if(aggCond instanceof ASTAndCondition)
                aggCond = new ASTOrCondition(left, right);
            else
                aggCond = new ASTAndCondition(left, right);
            return aggCond;
        }
        if(left.isNotted() && right.isNotted() && !(left instanceof ASTBinaryCondition) && !(right instanceof ASTBinaryCondition) || left.isNotted() && aggCond.isNotted() && !(left instanceof ASTBinaryCondition) || right.isNotted() && aggCond.isNotted() && !(right instanceof ASTBinaryCondition))
        {
            left.flip();
            right.flip();
            ASTAggregatedCondition newCond;
            if(aggCond instanceof ASTAndCondition)
                newCond = new ASTOrCondition(left, right);
            else
                newCond = new ASTAndCondition(left, right);
            if(aggCond.isNotted())
            {
                return newCond;
            } else
            {
                newCond.flip();
                return newCond;
            }
        } else
        {
            return null;
        }
    }

    public ASTCondition simplifyIfAtleastOneConstant(ASTAggregatedCondition aggCond)
    {
        ASTCondition left = aggCond.getLeftOp();
        ASTCondition right = aggCond.getRightOp();
        Boolean leftBool = null;
        Boolean rightBool = null;
        if(left instanceof ASTUnaryCondition)
            leftBool = isBooleanConstant(((ASTUnaryCondition)left).getValue());
        if(right instanceof ASTUnaryCondition)
            rightBool = isBooleanConstant(((ASTUnaryCondition)right).getValue());
        if(leftBool == null && rightBool == null)
            return null;
        if(aggCond instanceof ASTAndCondition)
        {
            if(leftBool != null && rightBool != null)
                if(leftBool.booleanValue() && rightBool.booleanValue())
                    return new ASTUnaryCondition(DIntConstant.v(1, BooleanType.v()));
                else
                    return new ASTUnaryCondition(DIntConstant.v(0, BooleanType.v()));
            if(leftBool != null)
                if(leftBool.booleanValue())
                    return right;
                else
                    return new ASTUnaryCondition(DIntConstant.v(0, BooleanType.v()));
            if(rightBool != null)
                if(rightBool.booleanValue())
                    return left;
                else
                    return aggCond;
        } else
        if(aggCond instanceof ASTOrCondition)
        {
            if(leftBool != null && rightBool != null)
                if(!leftBool.booleanValue() && !rightBool.booleanValue())
                    return new ASTUnaryCondition(DIntConstant.v(0, BooleanType.v()));
                else
                    return new ASTUnaryCondition(DIntConstant.v(1, BooleanType.v()));
            if(leftBool != null)
                if(leftBool.booleanValue())
                    return new ASTUnaryCondition(DIntConstant.v(1, BooleanType.v()));
                else
                    return right;
            if(rightBool != null)
                if(rightBool.booleanValue())
                    return aggCond;
                else
                    return left;
        } else
        {
            throw new RuntimeException("Found unknown aggregated condition");
        }
        return null;
    }

    public Boolean isBooleanConstant(Value internal)
    {
        if(!(internal instanceof DIntConstant))
            return null;
        if(DEBUG)
            System.out.println("Found Constant");
        DIntConstant intConst = (DIntConstant)internal;
        if(!(intConst.type instanceof BooleanType))
            return null;
        if(DEBUG)
            System.out.println("Found Boolean Constant");
        if(intConst.value == 1)
            return new Boolean(true);
        if(intConst.value == 0)
            return new Boolean(false);
        else
            throw new RuntimeException("BooleanType found with value different than 0 or 1");
    }

    public ASTCondition simplifyTheCondition(ASTCondition cond)
    {
        if(cond instanceof ASTAggregatedCondition)
        {
            ASTAggregatedCondition aggCond = (ASTAggregatedCondition)cond;
            ASTCondition leftCond = simplifyTheCondition(aggCond.getLeftOp());
            ASTCondition rightCond = simplifyTheCondition(aggCond.getRightOp());
            if(leftCond != null)
                aggCond.setLeftOp(leftCond);
            if(rightCond != null)
                aggCond.setRightOp(rightCond);
            ASTCondition returned = simplifyIfAtleastOneConstant(aggCond);
            if(returned != null)
            {
                changed = true;
                return returned;
            }
            returned = applyDeMorgans(aggCond);
            if(returned != null)
            {
                changed = true;
                return returned;
            } else
            {
                return aggCond;
            }
        }
        if(cond instanceof ASTUnaryCondition)
        {
            ASTUnaryCondition unary = (ASTUnaryCondition)cond;
            Value unaryVal = unary.getValue();
            if(unaryVal instanceof DNotExpr)
            {
                if(DEBUG)
                    System.out.println((new StringBuilder()).append("Found NotExpr in unary COndition").append(unaryVal).toString());
                DNotExpr notted = (DNotExpr)unaryVal;
                Value internal = notted.getOp();
                Boolean isIt = isBooleanConstant(internal);
                if(isIt != null)
                {
                    if(isIt.booleanValue())
                    {
                        if(DEBUG)
                            System.out.println("CONVERTED !true to false");
                        changed = true;
                        return new ASTUnaryCondition(DIntConstant.v(0, BooleanType.v()));
                    }
                    if(!isIt.booleanValue())
                    {
                        if(DEBUG)
                            System.out.println("CONVERTED !false to true");
                        changed = true;
                        return new ASTUnaryCondition(DIntConstant.v(1, BooleanType.v()));
                    } else
                    {
                        throw new RuntimeException("BooleanType found with value different than 0 or 1");
                    }
                }
                if(DEBUG)
                    System.out.println("Not boolean type");
            }
            return unary;
        }
        if(cond instanceof ASTBinaryCondition)
        {
            ASTBinaryCondition binary = (ASTBinaryCondition)cond;
            ConditionExpr expr = binary.getConditionExpr();
            ASTUnaryCondition temp = evaluateBinaryCondition(expr);
            if(DEBUG)
                System.out.println((new StringBuilder()).append("changed binary condition ").append(cond).append(" to").append(temp).toString());
            if(temp != null)
                changed = true;
            return temp;
        } else
        {
            throw new RuntimeException("Method getUseList in ASTUsesAndDefs encountered unknown condition type");
        }
    }

    public ASTUnaryCondition evaluateBinaryCondition(ConditionExpr expr)
    {
        String symbol = expr.getSymbol();
        int op = -1;
        if(symbol.indexOf("==") > -1)
        {
            if(DEBUG)
                System.out.println("==");
            op = 1;
        } else
        if(symbol.indexOf(">=") > -1)
        {
            if(DEBUG)
                System.out.println(">=");
            op = 2;
        } else
        if(symbol.indexOf('>') > -1)
        {
            if(DEBUG)
                System.out.println(">");
            op = 3;
        } else
        if(symbol.indexOf("<=") > -1)
        {
            if(DEBUG)
                System.out.println("<=");
            op = 4;
        } else
        if(symbol.indexOf('<') > -1)
        {
            if(DEBUG)
                System.out.println("<");
            op = 5;
        } else
        if(symbol.indexOf("!=") > -1)
        {
            if(DEBUG)
                System.out.println("!=");
            op = 6;
        }
        Value leftOp = expr.getOp1();
        Value rightOp = expr.getOp2();
        Boolean result = null;
        if((leftOp instanceof LongConstant) && (rightOp instanceof LongConstant))
        {
            if(DEBUG)
                System.out.println("long constants!!");
            long left = ((LongConstant)leftOp).value;
            long right = ((LongConstant)rightOp).value;
            result = longSwitch(op, left, right);
        } else
        if((leftOp instanceof DoubleConstant) && (rightOp instanceof DoubleConstant))
        {
            double left = ((DoubleConstant)leftOp).value;
            double right = ((DoubleConstant)rightOp).value;
            result = doubleSwitch(op, left, right);
        } else
        if((leftOp instanceof FloatConstant) && (rightOp instanceof FloatConstant))
        {
            float left = ((FloatConstant)leftOp).value;
            float right = ((FloatConstant)rightOp).value;
            result = floatSwitch(op, left, right);
        } else
        if((leftOp instanceof IntConstant) && (rightOp instanceof IntConstant))
        {
            int left = ((IntConstant)leftOp).value;
            int right = ((IntConstant)rightOp).value;
            result = intSwitch(op, left, right);
        }
        if(result != null)
        {
            if(result.booleanValue())
                return new ASTUnaryCondition(DIntConstant.v(1, BooleanType.v()));
            else
                return new ASTUnaryCondition(DIntConstant.v(0, BooleanType.v()));
        } else
        {
            return null;
        }
    }

    public Boolean longSwitch(int op, long l, long r)
    {
        switch(op)
        {
        case 1: // '\001'
            if(l == r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 2: // '\002'
            if(l >= r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 3: // '\003'
            if(l > r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 4: // '\004'
            if(l <= r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 5: // '\005'
            if(l < r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 6: // '\006'
            if(l != r)
                return new Boolean(true);
            else
                return new Boolean(false);
        }
        if(DEBUG)
            System.out.println("got here");
        return null;
    }

    public Boolean doubleSwitch(int op, double l, double r)
    {
        switch(op)
        {
        case 1: // '\001'
            if(l == r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 2: // '\002'
            if(l >= r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 3: // '\003'
            if(l > r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 4: // '\004'
            if(l <= r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 5: // '\005'
            if(l < r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 6: // '\006'
            if(l != r)
                return new Boolean(true);
            else
                return new Boolean(false);
        }
        return null;
    }

    public Boolean floatSwitch(int op, float l, float r)
    {
        switch(op)
        {
        case 1: // '\001'
            if(l == r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 2: // '\002'
            if(l >= r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 3: // '\003'
            if(l > r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 4: // '\004'
            if(l <= r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 5: // '\005'
            if(l < r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 6: // '\006'
            if(l != r)
                return new Boolean(true);
            else
                return new Boolean(false);
        }
        return null;
    }

    public Boolean intSwitch(int op, int l, int r)
    {
        switch(op)
        {
        case 1: // '\001'
            if(l == r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 2: // '\002'
            if(l >= r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 3: // '\003'
            if(l > r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 4: // '\004'
            if(l <= r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 5: // '\005'
            if(l < r)
                return new Boolean(true);
            else
                return new Boolean(false);

        case 6: // '\006'
            if(l != r)
                return new Boolean(true);
            else
                return new Boolean(false);
        }
        return null;
    }

    public static boolean DEBUG = false;
    public boolean changed;

}
