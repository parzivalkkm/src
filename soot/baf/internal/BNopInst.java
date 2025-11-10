// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BNopInst.java

package soot.baf.internal;

import soot.baf.InstSwitch;
import soot.baf.NopInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BNopInst extends AbstractInst
    implements NopInst
{

    public BNopInst()
    {
    }

    public Object clone()
    {
        return new BNopInst();
    }

    public int getInCount()
    {
        return 0;
    }

    public int getInMachineCount()
    {
        return 0;
    }

    public int getOutCount()
    {
        return 0;
    }

    public int getOutMachineCount()
    {
        return 0;
    }

    public final String getName()
    {
        return "nop";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseNopInst(this);
    }
}
