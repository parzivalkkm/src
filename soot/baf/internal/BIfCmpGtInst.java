// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BIfCmpGtInst.java

package soot.baf.internal;

import soot.*;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeBranchInst

public class BIfCmpGtInst extends AbstractOpTypeBranchInst
    implements IfCmpGtInst
{

    public BIfCmpGtInst(Type opType, Unit target)
    {
        super(opType, Baf.v().newInstBox(target));
    }

    public Object clone()
    {
        return new BIfCmpGtInst(getOpType(), getTarget());
    }

    public int getInCount()
    {
        return 2;
    }

    public int getInMachineCount()
    {
        return 2 * AbstractJasminClass.sizeOfType(getOpType());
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
        return "ifcmpgt";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseIfCmpGtInst(this);
    }
}
