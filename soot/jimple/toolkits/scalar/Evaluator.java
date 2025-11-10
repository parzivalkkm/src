// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Evaluator.java

package soot.jimple.toolkits.scalar;

import soot.Value;
import soot.jimple.*;

public class Evaluator
{

    public Evaluator()
    {
    }

    public static boolean isValueConstantValued(Value op)
    {
        if(op instanceof Constant)
            return true;
        if(op instanceof UnopExpr)
        {
            Value innerOp = ((UnopExpr)op).getOp();
            if(innerOp == NullConstant.v())
                return false;
            if(isValueConstantValued(innerOp))
                return true;
        } else
        if(op instanceof BinopExpr)
        {
            BinopExpr binExpr = (BinopExpr)op;
            Value op1 = binExpr.getOp1();
            Value op2 = binExpr.getOp2();
            boolean isOp1Constant = isValueConstantValued(op1);
            boolean isOp2Constant = isValueConstantValued(op2);
            if((op instanceof DivExpr) || (op instanceof RemExpr))
            {
                if(!isOp1Constant || !isOp2Constant)
                    return false;
                Value c2 = getConstantValueOf(op2);
                if((c2 instanceof IntConstant) && ((IntConstant)c2).value == 0 || (c2 instanceof LongConstant) && ((LongConstant)c2).value == 0L)
                    return false;
            }
            if(isOp1Constant && isOp2Constant)
                return true;
        }
        return false;
    }

    public static Value getConstantValueOf(Value op)
    {
        if(!isValueConstantValued(op))
            return null;
        if(op instanceof Constant)
            return op;
        if(op instanceof UnopExpr)
        {
            Value c = getConstantValueOf(((UnopExpr)op).getOp());
            if(op instanceof NegExpr)
                return ((NumericConstant)c).negate();
        } else
        if(op instanceof BinopExpr)
        {
            BinopExpr binExpr = (BinopExpr)op;
            Value c1 = getConstantValueOf(binExpr.getOp1());
            Value c2 = getConstantValueOf(binExpr.getOp2());
            if(op instanceof AddExpr)
                return ((NumericConstant)c1).add((NumericConstant)c2);
            if(op instanceof SubExpr)
                return ((NumericConstant)c1).subtract((NumericConstant)c2);
            if(op instanceof MulExpr)
                return ((NumericConstant)c1).multiply((NumericConstant)c2);
            if(op instanceof DivExpr)
                return ((NumericConstant)c1).divide((NumericConstant)c2);
            if(op instanceof RemExpr)
                return ((NumericConstant)c1).remainder((NumericConstant)c2);
            if((op instanceof EqExpr) || (op instanceof NeExpr))
            {
                if(c1 instanceof NumericConstant)
                {
                    if(!(c2 instanceof NumericConstant))
                        return IntConstant.v(0);
                    if(op instanceof EqExpr)
                        return ((NumericConstant)c1).equalEqual((NumericConstant)c2);
                    if(op instanceof NeExpr)
                        return ((NumericConstant)c1).notEqual((NumericConstant)c2);
                } else
                if((c1 instanceof StringConstant) || (c1 instanceof NullConstant) || (c1 instanceof ClassConstant))
                {
                    boolean equality = c1.equals(c2);
                    boolean truth = (op instanceof EqExpr) ? equality : !equality;
                    return IntConstant.v(truth ? 1 : 0);
                }
                throw new RuntimeException("constant neither numeric nor string");
            }
            if(op instanceof GtExpr)
                return ((NumericConstant)c1).greaterThan((NumericConstant)c2);
            if(op instanceof GeExpr)
                return ((NumericConstant)c1).greaterThanOrEqual((NumericConstant)c2);
            if(op instanceof LtExpr)
                return ((NumericConstant)c1).lessThan((NumericConstant)c2);
            if(op instanceof LeExpr)
                return ((NumericConstant)c1).lessThanOrEqual((NumericConstant)c2);
            if(op instanceof AndExpr)
                return ((ArithmeticConstant)c1).and((ArithmeticConstant)c2);
            if(op instanceof OrExpr)
                return ((ArithmeticConstant)c1).or((ArithmeticConstant)c2);
            if(op instanceof XorExpr)
                return ((ArithmeticConstant)c1).xor((ArithmeticConstant)c2);
            if(op instanceof ShlExpr)
                return ((ArithmeticConstant)c1).shiftLeft((ArithmeticConstant)c2);
            if(op instanceof ShrExpr)
                return ((ArithmeticConstant)c1).shiftRight((ArithmeticConstant)c2);
            if(op instanceof UshrExpr)
                return ((ArithmeticConstant)c1).unsignedShiftRight((ArithmeticConstant)c2);
            if(op instanceof CmpExpr)
                if((c1 instanceof LongConstant) && (c2 instanceof LongConstant))
                    return ((LongConstant)c1).cmp((LongConstant)c2);
                else
                    throw new IllegalArgumentException("CmpExpr: LongConstant(s) expected");
            if((op instanceof CmpgExpr) || (op instanceof CmplExpr))
            {
                if((c1 instanceof RealConstant) && (c2 instanceof RealConstant))
                {
                    if(op instanceof CmpgExpr)
                        return ((RealConstant)c1).cmpg((RealConstant)c2);
                    if(op instanceof CmplExpr)
                        return ((RealConstant)c1).cmpl((RealConstant)c2);
                } else
                {
                    throw new IllegalArgumentException("CmpExpr: RealConstant(s) expected");
                }
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("unknown binop: ").append(op).toString());
            }
        }
        throw new RuntimeException((new StringBuilder()).append("couldn't getConstantValueOf of: ").append(op).toString());
    }
}
