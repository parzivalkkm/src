// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractOpTypeInst.java

package soot.baf.internal;

import soot.*;
import soot.baf.Baf;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public abstract class AbstractOpTypeInst extends AbstractInst
{

    protected AbstractOpTypeInst(Type opType)
    {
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

    public String toString()
    {
        return (new StringBuilder()).append(getName()).append(".").append(Baf.bafDescriptorOf(opType)).append(getParameters()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal(getName());
        up.literal(".");
        up.literal(Baf.bafDescriptorOf(opType));
        getParameters(up);
    }

    public int getOutMachineCount()
    {
        return AbstractJasminClass.sizeOfType(getOpType());
    }

    protected Type opType;
}
