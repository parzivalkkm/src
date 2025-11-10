// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BDup2_x1Inst.java

package soot.baf.internal;

import java.util.ArrayList;
import java.util.List;
import soot.Type;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            BDupInst

public class BDup2_x1Inst extends BDupInst
    implements Dup2_x1Inst
{

    public BDup2_x1Inst(Type aOp1Type, Type aOp2Type, Type aUnderType)
    {
        mOp1Type = Baf.getDescriptorTypeOf(aOp1Type);
        mOp2Type = Baf.getDescriptorTypeOf(aOp2Type);
        mUnderType = Baf.getDescriptorTypeOf(aUnderType);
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
        return mUnderType;
    }

    public List getOpTypes()
    {
        List res = new ArrayList();
        res.add(mOp1Type);
        res.add(mOp2Type);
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
        return "dup2_x1";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseDup2_x1Inst(this);
    }

    public String toString()
    {
        return (new StringBuilder()).append("dup2_x1.").append(Baf.bafDescriptorOf(mOp1Type)).append(".").append(Baf.bafDescriptorOf(mOp2Type)).append("_").append(Baf.bafDescriptorOf(mUnderType)).toString();
    }

    private final Type mOp1Type;
    private final Type mOp2Type;
    private final Type mUnderType;
}
