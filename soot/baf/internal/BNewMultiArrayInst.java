// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BNewMultiArrayInst.java

package soot.baf.internal;

import soot.ArrayType;
import soot.UnitPrinter;
import soot.baf.InstSwitch;
import soot.baf.NewMultiArrayInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BNewMultiArrayInst extends AbstractInst
    implements NewMultiArrayInst
{

    public BNewMultiArrayInst(ArrayType opType, int dimensionCount)
    {
        this.dimensionCount = dimensionCount;
        baseType = opType;
    }

    public Object clone()
    {
        return new BNewMultiArrayInst(getBaseType(), getDimensionCount());
    }

    public int getInCount()
    {
        return dimensionCount;
    }

    public int getOutCount()
    {
        return 1;
    }

    public int getInMachineCount()
    {
        return dimensionCount;
    }

    public int getOutMachineCount()
    {
        return 1;
    }

    public final String getName()
    {
        return "newmultiarray";
    }

    final String getParameters()
    {
        return (new StringBuilder()).append(" ").append(dimensionCount).toString();
    }

    protected void getParameters(UnitPrinter up)
    {
        up.literal(" ");
        up.literal(Integer.toString(dimensionCount));
    }

    public ArrayType getBaseType()
    {
        return baseType;
    }

    public void setBaseType(ArrayType type)
    {
        baseType = type;
    }

    public int getDimensionCount()
    {
        return dimensionCount;
    }

    public void setDimensionCount(int x)
    {
        dimensionCount = x;
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseNewMultiArrayInst(this);
    }

    public boolean containsNewExpr()
    {
        return true;
    }

    int dimensionCount;
    ArrayType baseType;
}
