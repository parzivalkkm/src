// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BReturnInst.java

package soot.baf.internal;

import soot.AbstractJasminClass;
import soot.Type;
import soot.baf.InstSwitch;
import soot.baf.ReturnInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst

public class BReturnInst extends AbstractOpTypeInst
    implements ReturnInst
{

    public BReturnInst(Type opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BReturnInst(getOpType());
    }

    public int getInCount()
    {
        return 1;
    }

    public int getInMachineCount()
    {
        return AbstractJasminClass.sizeOfType(getOpType());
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
        return "return";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseReturnInst(this);
    }

    public boolean fallsThrough()
    {
        return false;
    }
}
