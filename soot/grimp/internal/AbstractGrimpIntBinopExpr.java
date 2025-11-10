// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractGrimpIntBinopExpr.java

package soot.grimp.internal;

import soot.Value;
import soot.ValueBox;
import soot.dava.internal.javaRep.*;
import soot.grimp.Grimp;
import soot.grimp.Precedence;
import soot.jimple.DivExpr;
import soot.jimple.SubExpr;
import soot.jimple.internal.AbstractIntBinopExpr;

public abstract class AbstractGrimpIntBinopExpr extends AbstractIntBinopExpr
    implements Precedence
{

    public AbstractGrimpIntBinopExpr(Value op1, Value op2)
    {
        this(Grimp.v().newArgBox(op1), Grimp.v().newArgBox(op2));
    }

    protected AbstractGrimpIntBinopExpr(ValueBox op1Box, ValueBox op2Box)
    {
        super(op1Box, op2Box);
    }

    public abstract int getPrecedence();

    public String toString()
    {
        Value op1 = op1Box.getValue();
        String leftOp = op1.toString();
        if((op1 instanceof Precedence) && ((Precedence)op1).getPrecedence() < getPrecedence())
            leftOp = (new StringBuilder()).append("(").append(leftOp).append(")").toString();
        Value op2 = op2Box.getValue();
        String rightOp = op2.toString();
        if(op2 instanceof Precedence)
        {
            int opPrec = ((Precedence)op2).getPrecedence();
            int myPrec = getPrecedence();
            if(opPrec < myPrec || opPrec == myPrec && ((this instanceof SubExpr) || (this instanceof DivExpr) || (this instanceof DCmpExpr) || (this instanceof DCmpgExpr) || (this instanceof DCmplExpr)))
                rightOp = (new StringBuilder()).append("(").append(rightOp).append(")").toString();
        }
        return (new StringBuilder()).append(leftOp).append(getSymbol()).append(rightOp).toString();
    }
}
