// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BOrInst.java

package soot.baf.internal;

import soot.AbstractJasminClass;
import soot.Type;
import soot.baf.InstSwitch;
import soot.baf.OrInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst

public class BOrInst extends AbstractOpTypeInst
    implements OrInst
{

    public BOrInst(Type opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BOrInst(getOpType());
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
        return "or";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseOrInst(this);
    }
}
