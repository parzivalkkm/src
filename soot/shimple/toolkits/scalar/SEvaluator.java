// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SEvaluator.java

package soot.shimple.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.jimple.Constant;
import soot.jimple.Expr;
import soot.jimple.toolkits.scalar.Evaluator;
import soot.shimple.PhiExpr;
import soot.util.Switch;

public class SEvaluator
{
    public static class BottomConstant extends MetaConstant
    {

        public static Constant v()
        {
            return constant;
        }

        public Type getType()
        {
            return UnknownType.v();
        }

        public void apply(Switch sw)
        {
            throw new RuntimeException("Not implemented.");
        }

        private static final BottomConstant constant = new BottomConstant();


        private BottomConstant()
        {
        }
    }

    public static class TopConstant extends MetaConstant
    {

        public static Constant v()
        {
            return constant;
        }

        public Type getType()
        {
            return UnknownType.v();
        }

        public void apply(Switch sw)
        {
            throw new RuntimeException("Not implemented.");
        }

        private static final TopConstant constant = new TopConstant();


        private TopConstant()
        {
        }
    }

    public static abstract class MetaConstant extends Constant
    {

        public MetaConstant()
        {
        }
    }


    public SEvaluator()
    {
    }

    public static boolean isValueConstantValued(Value op)
    {
label0:
        {
label1:
            {
                if(!(op instanceof PhiExpr))
                    break label0;
                Constant firstConstant = null;
                Value arg;
label2:
                do
                {
                    for(Iterator iterator = ((PhiExpr)op).getValues().iterator(); iterator.hasNext();)
                    {
                        arg = (Value)iterator.next();
                        if(!(arg instanceof Constant))
                            return false;
                        if(firstConstant != null)
                            continue label2;
                        firstConstant = (Constant)arg;
                    }

                    break label1;
                } while(firstConstant.equals(arg));
                return false;
            }
            return true;
        }
        return Evaluator.isValueConstantValued(op);
    }

    public static Value getConstantValueOf(Value op)
    {
        if(op instanceof PhiExpr)
            return isValueConstantValued(op) ? ((PhiExpr)op).getValue(0) : null;
        else
            return Evaluator.getConstantValueOf(op);
    }

    public static Constant getFuzzyConstantValueOf(Value v)
    {
        Constant constant;
label0:
        {
label1:
            {
label2:
                {
                    if(v instanceof Constant)
                        return (Constant)v;
                    if(v instanceof Local)
                        return BottomConstant.v();
                    if(!(v instanceof Expr))
                        return BottomConstant.v();
                    constant = null;
                    if(!(v instanceof PhiExpr))
                        break label1;
                    PhiExpr phi = (PhiExpr)v;
                    Value arg;
label3:
                    do
                    {
                        for(Iterator iterator1 = phi.getValues().iterator(); iterator1.hasNext();)
                        {
                            arg = (Value)iterator1.next();
                            if((arg instanceof Constant) && !(arg instanceof TopConstant))
                            {
                                if(constant != null)
                                    continue label3;
                                constant = (Constant)arg;
                            }
                        }

                        break label2;
                    } while(constant.equals(arg));
                    constant = BottomConstant.v();
                }
                if(constant == null)
                    constant = TopConstant.v();
                break label0;
            }
            Iterator iterator = v.getUseBoxes().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ValueBox name = (ValueBox)iterator.next();
                Value value = name.getValue();
                if(value instanceof BottomConstant)
                {
                    constant = BottomConstant.v();
                    break;
                }
                if(value instanceof TopConstant)
                    constant = TopConstant.v();
            } while(true);
            if(constant == null)
                constant = (Constant)getConstantValueOf(v);
            if(constant == null)
                constant = BottomConstant.v();
        }
        return constant;
    }

    public static Constant getFuzzyConstantValueOf(Value v, Map localToConstant)
    {
        if(v instanceof Constant)
            return (Constant)v;
        if(v instanceof Local)
            return (Constant)localToConstant.get((Local)v);
        if(!(v instanceof Expr))
            return BottomConstant.v();
        Expr expr = (Expr)v.clone();
        Iterator iterator = expr.getUseBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox useBox = (ValueBox)iterator.next();
            Value use = useBox.getValue();
            if(use instanceof Local)
            {
                Constant constant = (Constant)localToConstant.get((Local)use);
                if(useBox.canContainValue(constant))
                    useBox.setValue(constant);
            }
        } while(true);
        if(expr instanceof UnitBoxOwner)
            ((UnitBoxOwner)expr).clearUnitBoxes();
        return getFuzzyConstantValueOf(((Value) (expr)));
    }
}
