// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BNewArrayInst.java

package soot.baf.internal;

import soot.Type;
import soot.baf.InstSwitch;
import soot.baf.NewArrayInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BNewArrayInst extends AbstractInst
    implements NewArrayInst
{

    public BNewArrayInst(Type opType)
    {
        baseType = opType;
    }

    public Object clone()
    {
        return new BNewArrayInst(baseType);
    }

    public int getInCount()
    {
        return 1;
    }

    public int getOutCount()
    {
        return 1;
    }

    public int getInMachineCount()
    {
        return 1;
    }

    public int getOutMachineCount()
    {
        return 1;
    }

    public final String getName()
    {
        return "newarray";
    }

    public Type getBaseType()
    {
        return baseType;
    }

    public void setBaseType(Type type)
    {
        baseType = type;
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseNewArrayInst(this);
    }

    public boolean containsNewExpr()
    {
        return true;
    }

    protected Type baseType;
}
