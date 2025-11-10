// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BEnterMonitorInst.java

package soot.baf.internal;

import soot.baf.EnterMonitorInst;
import soot.baf.InstSwitch;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BEnterMonitorInst extends AbstractInst
    implements EnterMonitorInst
{

    public BEnterMonitorInst()
    {
    }

    public Object clone()
    {
        return new BEnterMonitorInst();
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
        return 0;
    }

    public int getOutMachineCount()
    {
        return 0;
    }

    public final String getName()
    {
        return "entermonitor";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseEnterMonitorInst(this);
    }
}
