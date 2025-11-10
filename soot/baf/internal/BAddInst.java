// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BAddInst.java

package soot.baf.internal;

import soot.AbstractJasminClass;
import soot.Type;
import soot.baf.AddInst;
import soot.baf.InstSwitch;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst

public class BAddInst extends AbstractOpTypeInst
    implements AddInst
{

    public BAddInst(Type opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BAddInst(getOpType());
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
        return 1;
    }

    public int getOutMachineCount()
    {
        return 1 * AbstractJasminClass.sizeOfType(getOpType());
    }

    public final String getName()
    {
        return "add";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseAddInst(this);
    }
}
