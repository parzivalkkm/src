// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BReturnVoidInst.java

package soot.baf.internal;

import soot.baf.InstSwitch;
import soot.baf.ReturnVoidInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BReturnVoidInst extends AbstractInst
    implements ReturnVoidInst
{

    public BReturnVoidInst()
    {
    }

    public Object clone()
    {
        return new BReturnVoidInst();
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
        return "return";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseReturnVoidInst(this);
    }

    public boolean fallsThrough()
    {
        return false;
    }
}
