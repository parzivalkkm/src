// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BNewInst.java

package soot.baf.internal;

import soot.RefType;
import soot.baf.InstSwitch;
import soot.baf.NewInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractRefTypeInst

public class BNewInst extends AbstractRefTypeInst
    implements NewInst
{

    public BNewInst(RefType opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BNewInst(getBaseType());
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
        return 1;
    }

    public int getOutMachineCount()
    {
        return 1;
    }

    public final String getName()
    {
        return "new";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseNewInst(this);
    }

    public boolean containsNewExpr()
    {
        return true;
    }
}
