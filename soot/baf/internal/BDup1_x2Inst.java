// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BDup1_x2Inst.java

package soot.baf.internal;

import java.util.ArrayList;
import java.util.List;
import soot.Type;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            BDupInst

public class BDup1_x2Inst extends BDupInst
    implements Dup1_x2Inst
{

    public BDup1_x2Inst(Type aOpType, Type aUnder1Type, Type aUnder2Type)
    {
        mOpType = Baf.getDescriptorTypeOf(aOpType);
        mUnder1Type = Baf.getDescriptorTypeOf(aUnder1Type);
        mUnder2Type = Baf.getDescriptorTypeOf(aUnder2Type);
    }

    public Type getOp1Type()
    {
        return mOpType;
    }

    public Type getUnder1Type()
    {
        return mUnder1Type;
    }

    public Type getUnder2Type()
    {
        return mUnder2Type;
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
        res.add(mUnder1Type);
        res.add(mUnder2Type);
        return res;
    }

    public final String getName()
    {
        return "dup1_x2";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseDup1_x2Inst(this);
    }

    public String toString()
    {
        return (new StringBuilder()).append("dup1_x2.").append(Baf.bafDescriptorOf(mOpType)).append("_").append(Baf.bafDescriptorOf(mUnder1Type)).append(".").append(Baf.bafDescriptorOf(mUnder2Type)).toString();
    }

    private final Type mOpType;
    private final Type mUnder1Type;
    private final Type mUnder2Type;
}
