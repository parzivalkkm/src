// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BArrayLengthInst.java

package soot.baf.internal;

import soot.baf.ArrayLengthInst;
import soot.baf.InstSwitch;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BArrayLengthInst extends AbstractInst
    implements ArrayLengthInst
{

    public BArrayLengthInst()
    {
    }

    public Object clone()
    {
        return new BArrayLengthInst();
    }

    public int getInCount()
    {
        return 1;
    }

    public int getInMachineCount()
    {
        return 1;
    }

    public int getOutCount()
    {
        return 1;
    }

    public int getOutMachineCount()
    {
        return 1;
    }

    public final String getName()
    {
        return "arraylength";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseArrayLengthInst(this);
    }
}
