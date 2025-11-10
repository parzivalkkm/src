// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BIfNonNullInst.java

package soot.baf.internal;

import soot.Unit;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractBranchInst

public class BIfNonNullInst extends AbstractBranchInst
    implements IfNonNullInst
{

    public BIfNonNullInst(Unit target)
    {
        super(Baf.v().newInstBox(target));
    }

    public Object clone()
    {
        return new BIfNonNullInst(getTarget());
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
        return "ifnonnull";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseIfNonNullInst(this);
    }
}
