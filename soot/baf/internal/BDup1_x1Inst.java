// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BDup1_x1Inst.java

package soot.baf.internal;

import java.util.ArrayList;
import java.util.List;
import soot.Type;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            BDupInst

public class BDup1_x1Inst extends BDupInst
    implements Dup1_x1Inst
{

    public BDup1_x1Inst(Type aOpType, Type aUnderType)
    {
        mOpType = Baf.getDescriptorTypeOf(aOpType);
        mUnderType = Baf.getDescriptorTypeOf(aUnderType);
    }

    public Type getOp1Type()
    {
        return mOpType;
    }

    public Type getUnder1Type()
    {
        return mUnderType;
    }

    public List getOpTypes()
    {
        List res = new ArrayList();
        res.add(mOpType);
        return res;
    }

    public List getUnderTypes()
    {
        List res = new ArrayList();
        res.add(mUnderType);
        return res;
    }

    public final String getName()
    {
        return "dup1_x1";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseDup1_x1Inst(this);
    }

    public String toString()
    {
        return (new StringBuilder()).append("dup1_x1.").append(Baf.bafDescriptorOf(mOpType)).append("_").append(Baf.bafDescriptorOf(mUnderType)).toString();
    }

    private final Type mOpType;
    private final Type mUnderType;
}
