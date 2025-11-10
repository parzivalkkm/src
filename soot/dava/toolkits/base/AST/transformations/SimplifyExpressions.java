// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimplifyExpressions.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import soot.Value;
import soot.ValueBox;
import soot.dava.internal.javaRep.*;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.jimple.*;

public class SimplifyExpressions extends DepthFirstAdapter
{

    public SimplifyExpressions()
    {
    }

    public SimplifyExpressions(boolean verbose)
    {
        super(verbose);
    }

    public void outExprOrRefValueBox(ValueBox vb)
    {
        Value v = vb.getValue();
        if(!(v instanceof BinopExpr))
            return;
        BinopExpr binop = (BinopExpr)v;
        if(DEBUG)
            System.out.println("calling getResult");
        NumericConstant constant = getResult(binop);
        if(constant == null)
            return;
        if(DEBUG)
            System.out.println((new StringBuilder()).append("Changin").append(vb).append(" to....").append(constant).toString());
        vb.setValue(constant);
    }

    public NumericConstant getResult(BinopExpr binop)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("Binop expr").append(binop).toString());
        Value leftOp = binop.getOp1();
        Value rightOp = binop.getOp2();
        int op = 0;
        if(binop instanceof AddExpr)
            op = 1;
        else
        if((binop instanceof SubExpr) || (binop instanceof DCmpExpr) || (binop instanceof DCmpgExpr) || (binop instanceof DCmplExpr))
            op = 2;
        else
        if(binop instanceof MulExpr)
            op = 3;
        if(op == 0)
        {
            if(DEBUG)
            {
                System.out.println("not add sub or mult");
                System.out.println(binop.getClass().getName());
            }
            return null;
        }
        NumericConstant constant = null;
        if((leftOp instanceof LongConstant) && (rightOp instanceof LongConstant))
        {
            if(DEBUG)
                System.out.println("long constants!!");
            if(op == 1)
                constant = ((LongConstant)leftOp).add((LongConstant)rightOp);
            else
            if(op == 2)
                constant = ((LongConstant)leftOp).subtract((LongConstant)rightOp);
            else
            if(op == 3)
                constant = ((LongConstant)leftOp).multiply((LongConstant)rightOp);
        } else
        if((leftOp instanceof DoubleConstant) && (rightOp instanceof DoubleConstant))
        {
            if(DEBUG)
                System.out.println("double constants!!");
            if(op == 1)
                constant = ((DoubleConstant)leftOp).add((DoubleConstant)rightOp);
            else
            if(op == 2)
                constant = ((DoubleConstant)leftOp).subtract((DoubleConstant)rightOp);
            else
            if(op == 3)
                constant = ((DoubleConstant)leftOp).multiply((DoubleConstant)rightOp);
        } else
        if((leftOp instanceof FloatConstant) && (rightOp instanceof FloatConstant))
        {
            if(DEBUG)
                System.out.println("Float constants!!");
            if(op == 1)
                constant = ((FloatConstant)leftOp).add((FloatConstant)rightOp);
            else
            if(op == 2)
                constant = ((FloatConstant)leftOp).subtract((FloatConstant)rightOp);
            else
            if(op == 3)
                constant = ((FloatConstant)leftOp).multiply((FloatConstant)rightOp);
        } else
        if((leftOp instanceof IntConstant) && (rightOp instanceof IntConstant))
        {
            if(DEBUG)
                System.out.println("Integer constants!!");
            if(op == 1)
                constant = ((IntConstant)leftOp).add((IntConstant)rightOp);
            else
            if(op == 2)
                constant = ((IntConstant)leftOp).subtract((IntConstant)rightOp);
            else
            if(op == 3)
                constant = ((IntConstant)leftOp).multiply((IntConstant)rightOp);
        }
        return constant;
    }

    public static boolean DEBUG = false;

}
