// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BCmpInst.java

package soot.baf.internal;

import soot.Type;
import soot.baf.CmpInst;
import soot.baf.InstSwitch;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst

public class BCmpInst extends AbstractOpTypeInst
    implements CmpInst
{

    public BCmpInst(Type opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BCmpInst(getOpType());
    }

    public int getInCount()
    {
        return 2;
    }

    public int getInMachineCount()
    {
        return 4;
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
        return "cmp";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseCmpInst(this);
    }
}
