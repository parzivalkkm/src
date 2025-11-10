// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractRefTypeInst.java

package soot.baf.internal;

import soot.*;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public abstract class AbstractRefTypeInst extends AbstractInst
{

    protected AbstractRefTypeInst(RefType opType)
    {
        this.opType = opType;
    }

    public Type getOpType()
    {
        return opType;
    }

    public void setOpType(Type t)
    {
        opType = t;
    }

    public RefType getBaseType()
    {
        return (RefType)opType;
    }

    public void setBaseType(RefType type)
    {
        opType = type;
    }

    String getParameters()
    {
        return (new StringBuilder()).append(" ").append(opType.toString()).toString();
    }

    protected void getParameters(UnitPrinter up)
    {
        up.literal(" ");
        up.type(opType);
    }

    Type opType;
}
