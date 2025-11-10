// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractOpTypeBranchInst.java

package soot.baf.internal;

import soot.*;
import soot.baf.Baf;

// Referenced classes of package soot.baf.internal:
//            AbstractBranchInst

public abstract class AbstractOpTypeBranchInst extends AbstractBranchInst
{

    AbstractOpTypeBranchInst(Type opType, UnitBox targetBox)
    {
        super(targetBox);
        setOpType(opType);
    }

    public Type getOpType()
    {
        return opType;
    }

    public void setOpType(Type t)
    {
        opType = Baf.getDescriptorTypeOf(t);
    }

    public int getInCount()
    {
        return 2;
    }

    public int getOutCount()
    {
        return 0;
    }

    public String toString()
    {
        return (new StringBuilder()).append(getName()).append(".").append(Baf.bafDescriptorOf(opType)).append(" ").append(getTarget()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal(getName());
        up.literal(".");
        up.literal(Baf.bafDescriptorOf(opType));
        up.literal(" ");
        targetBox.toString(up);
    }

    protected Type opType;
}
