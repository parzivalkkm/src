// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BSwapInst.java

package soot.baf.internal;

import soot.*;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BSwapInst extends AbstractInst
    implements SwapInst
{

    public BSwapInst(Type fromType, Type toType)
    {
        if((fromType instanceof LongType) || (fromType instanceof DoubleType))
            throw new RuntimeException("fromType is LongType or DoubleType !");
        if((toType instanceof LongType) || (toType instanceof DoubleType))
        {
            throw new RuntimeException("toType is LongType or DoubleType !");
        } else
        {
            mFromType = Baf.getDescriptorTypeOf(fromType);
            mToType = Baf.getDescriptorTypeOf(toType);
            return;
        }
    }

    public Type getFromType()
    {
        return mFromType;
    }

    public void setFromType(Type fromType)
    {
        mFromType = fromType;
    }

    public Type getToType()
    {
        return mToType;
    }

    public void setToType(Type toType)
    {
        mToType = toType;
    }

    public int getInCount()
    {
        return 2;
    }

    public int getInMachineCount()
    {
        return 2;
    }

    public int getOutCount()
    {
        return 2;
    }

    public int getOutMachineCount()
    {
        return 2;
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseSwapInst(this);
    }

    public String toString()
    {
        return (new StringBuilder()).append("swap.").append(Baf.bafDescriptorOf(mFromType)).append(Baf.bafDescriptorOf(mToType)).toString();
    }

    public String getName()
    {
        return "swap";
    }

    protected Type mFromType;
    protected Type mToType;
}
