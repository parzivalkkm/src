// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BSubInst.java

package soot.baf.internal;

import soot.AbstractJasminClass;
import soot.Type;
import soot.baf.InstSwitch;
import soot.baf.SubInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst

public class BSubInst extends AbstractOpTypeInst
    implements SubInst
{

    public BSubInst(Type opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BSubInst(getOpType());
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
        return "sub";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseSubInst(this);
    }
}
