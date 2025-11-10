// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BDup1Inst.java

package soot.baf.internal;

import java.util.ArrayList;
import java.util.List;
import soot.Type;
import soot.UnitPrinter;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            BDupInst

public class BDup1Inst extends BDupInst
    implements Dup1Inst
{

    public BDup1Inst(Type aOpType)
    {
        mOpType = Baf.getDescriptorTypeOf(aOpType);
    }

    public Type getOp1Type()
    {
        return mOpType;
    }

    public List getOpTypes()
    {
        List res = new ArrayList();
        res.add(mOpType);
        return res;
    }

    public List getUnderTypes()
    {
        return new ArrayList();
    }

    public final String getName()
    {
        return "dup1";
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseDup1Inst(this);
    }

    public String toString()
    {
        return (new StringBuilder()).append("dup1.").append(Baf.bafDescriptorOf(mOpType)).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("dup1.");
        up.literal(Baf.bafDescriptorOf(mOpType));
    }

    private final Type mOpType;
}
