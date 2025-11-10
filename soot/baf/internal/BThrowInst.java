// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BThrowInst.java

package soot.baf.internal;

import soot.baf.InstSwitch;
import soot.baf.ThrowInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BThrowInst extends AbstractInst
    implements ThrowInst
{

    public BThrowInst()
    {
    }

    public Object clone()
    {
        return new BThrowInst();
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
        return "athrow";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseThrowInst(this);
    }

    public boolean fallsThrough()
    {
        return false;
    }
}
