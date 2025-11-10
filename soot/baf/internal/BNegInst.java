// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BNegInst.java

package soot.baf.internal;

import soot.AbstractJasminClass;
import soot.Type;
import soot.baf.InstSwitch;
import soot.baf.NegInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst

public class BNegInst extends AbstractOpTypeInst
    implements NegInst
{

    public BNegInst(Type opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BNegInst(getOpType());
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
        return AbstractJasminClass.sizeOfType(getOpType());
    }

    public int getOutMachineCount()
    {
        return AbstractJasminClass.sizeOfType(getOpType());
    }

    public final String getName()
    {
        return "neg";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseNegInst(this);
    }
}
