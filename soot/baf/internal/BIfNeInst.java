// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BIfNeInst.java

package soot.baf.internal;

import soot.Unit;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractBranchInst

public class BIfNeInst extends AbstractBranchInst
    implements IfNeInst
{

    public BIfNeInst(Unit target)
    {
        super(Baf.v().newInstBox(target));
    }

    public Object clone()
    {
        return new BIfNeInst(getTarget());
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

    public String getName()
    {
        return "ifne";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseIfNeInst(this);
    }
}
