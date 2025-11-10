// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BArrayReadInst.java

package soot.baf.internal;

import soot.Type;
import soot.baf.ArrayReadInst;
import soot.baf.InstSwitch;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst

public class BArrayReadInst extends AbstractOpTypeInst
    implements ArrayReadInst
{

    public BArrayReadInst(Type opType)
    {
        super(opType);
    }

    public Object clone()
    {
        return new BArrayReadInst(getOpType());
    }

    public int getInCount()
    {
        return 2;
    }

    public int getInMachineCount()
    {
        return 2;
    }

    public int getOutCount()
    {
        return 1;
    }

    public final String getName()
    {
        return "arrayread";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseArrayReadInst(this);
    }

    public boolean containsArrayRef()
    {
        return true;
    }
}
