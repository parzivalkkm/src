// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DShortcutIf.java

package soot.dava.internal.javaRep;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.jimple.Expr;
import soot.util.Switch;

public class DShortcutIf
    implements Expr
{

    public DShortcutIf(ValueBox test, ValueBox left, ValueBox right)
    {
        testExprBox = test;
        trueExprBox = left;
        falseExprBox = right;
    }

    public Object clone()
    {
        return this;
    }

    public List getUseBoxes()
    {
        List toReturn = new ArrayList();
        toReturn.addAll(testExprBox.getValue().getUseBoxes());
        toReturn.add(testExprBox);
        toReturn.addAll(trueExprBox.getValue().getUseBoxes());
        toReturn.add(trueExprBox);
        toReturn.addAll(falseExprBox.getValue().getUseBoxes());
        toReturn.add(falseExprBox);
        return toReturn;
    }

    public Type getType()
    {
        return exprType;
    }

    public String toString()
    {
        String toReturn = "";
        toReturn = (new StringBuilder()).append(toReturn).append(testExprBox.getValue().toString()).toString();
        toReturn = (new StringBuilder()).append(toReturn).append(" ? ").toString();
        toReturn = (new StringBuilder()).append(toReturn).append(trueExprBox.getValue().toString()).toString();
        toReturn = (new StringBuilder()).append(toReturn).append(" : ").toString();
        toReturn = (new StringBuilder()).append(toReturn).append(falseExprBox.getValue().toString()).toString();
        return toReturn;
    }

    public void toString(UnitPrinter up)
    {
        testExprBox.getValue().toString(up);
        up.literal(" ? ");
        trueExprBox.getValue().toString(up);
        up.literal(" : ");
        falseExprBox.getValue().toString(up);
    }

    public void apply(Switch switch1)
    {
    }

    public boolean equivTo(Object o)
    {
        return false;
    }

    public int equivHashCode()
    {
        int toReturn = 0;
        toReturn += testExprBox.getValue().equivHashCode();
        toReturn += trueExprBox.getValue().equivHashCode();
        toReturn += falseExprBox.getValue().equivHashCode();
        return toReturn;
    }

    ValueBox testExprBox;
    ValueBox trueExprBox;
    ValueBox falseExprBox;
    Type exprType;
}
