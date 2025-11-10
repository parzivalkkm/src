// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BShrInst.java

package soot.baf.internal;

import soot.AbstractJasminClass;
import soot.Type;
import soot.baf.InstSwitch;
import soot.baf.ShrInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst

public class BShrInst extends AbstractOpTypeInst
    implements ShrInst
{

    public BShrInst(Type opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BShrInst(getOpType());
    }

    public int getInCount()
    {
        return 2;
    }

    public int getInMachineCount()
    {
        return AbstractJasminClass.sizeOfType(getOpType()) + 1;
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
        return "shr";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseShrInst(this);
    }
}
