// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BArrayWriteInst.java

package soot.baf.internal;

import soot.AbstractJasminClass;
import soot.Type;
import soot.baf.ArrayWriteInst;
import soot.baf.InstSwitch;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst

public class BArrayWriteInst extends AbstractOpTypeInst
    implements ArrayWriteInst
{

    public BArrayWriteInst(Type opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BArrayWriteInst(getOpType());
    }

    public int getInCount()
    {
        return 3;
    }

    public int getInMachineCount()
    {
        return 2 + AbstractJasminClass.sizeOfType(getOpType());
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
        return "arraywrite";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseArrayWriteInst(this);
    }

    public boolean containsArrayRef()
    {
        return true;
    }
}
