// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GArrayRef.java

package soot.grimp.internal;

import soot.*;
import soot.grimp.*;
import soot.jimple.internal.JArrayRef;

public class GArrayRef extends JArrayRef
    implements Precedence
{

    public GArrayRef(Value base, Value index)
    {
        super(Grimp.v().newObjExprBox(base), Grimp.v().newExprBox(index));
    }

    public int getPrecedence()
    {
        return 950;
    }

    public void toString(UnitPrinter up)
    {
        boolean needsBrackets = PrecedenceTest.needsBrackets(baseBox, this);
        if(needsBrackets)
            up.literal("(");
        baseBox.toString(up);
        if(needsBrackets)
            up.literal(")");
        up.literal("[");
        indexBox.toString(up);
        up.literal("]");
    }

    public String toString()
    {
        Value op1 = getBase();
        String leftOp = op1.toString();
        if((op1 instanceof Precedence) && ((Precedence)op1).getPrecedence() < getPrecedence())
            leftOp = (new StringBuilder()).append("(").append(leftOp).append(")").toString();
        return (new StringBuilder()).append(leftOp).append("[").append(getIndex().toString()).append("]").toString();
    }

    public Object clone()
    {
        return new GArrayRef(Grimp.cloneIfNecessary(getBase()), Grimp.cloneIfNecessary(getIndex()));
    }
}
