// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BDup2_x2Inst.java

package soot.baf.internal;

import java.util.ArrayList;
import java.util.List;
import soot.Type;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            BDupInst

public class BDup2_x2Inst extends BDupInst
    implements Dup2_x2Inst
{

    public BDup2_x2Inst(Type aOp1Type, Type aOp2Type, Type aUnder1Type, Type aUnder2Type)
    {
        mOp1Type = Baf.getDescriptorTypeOf(aOp1Type);
        mOp2Type = Baf.getDescriptorTypeOf(aOp2Type);
        mUnder1Type = Baf.getDescriptorTypeOf(aUnder1Type);
        mUnder2Type = Baf.getDescriptorTypeOf(aUnder2Type);
    }

    public Type getOp1Type()
    {
        return mOp1Type;
    }

    public Type getOp2Type()
    {
        return mOp2Type;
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
        res.add(mOp1Type);
        if(mOp2Type != null)
            res.add(mOp2Type);
        return res;
    }

    public List getUnderTypes()
    {
        List res = new ArrayList();
        res.add(mUnder1Type);
        if(mUnder2Type != null)
            res.add(mUnder2Type);
        return res;
    }

    public final String getName()
    {
        return "dup2_x2";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseDup2_x2Inst(this);
    }

    public String toString()
    {
        String optypes = Baf.bafDescriptorOf(mOp1Type);
        if(mOp2Type != null)
            optypes = (new StringBuilder()).append(optypes).append(".").append(Baf.bafDescriptorOf(mOp2Type)).toString();
        String undertypes = Baf.bafDescriptorOf(mUnder1Type);
        if(mUnder2Type != null)
            optypes = (new StringBuilder()).append(optypes).append(".").append(Baf.bafDescriptorOf(mUnder2Type)).toString();
        return (new StringBuilder()).append("dup2_x2.").append(optypes).append("_").append(undertypes).toString();
    }

    private final Type mOp1Type;
    private final Type mOp2Type;
    private final Type mUnder1Type;
    private final Type mUnder2Type;
}
