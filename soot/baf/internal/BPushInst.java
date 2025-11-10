// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BPushInst.java

package soot.baf.internal;

import soot.UnitPrinter;
import soot.baf.InstSwitch;
import soot.baf.PushInst;
import soot.jimple.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BPushInst extends AbstractInst
    implements PushInst
{

    public BPushInst(Constant c)
    {
        constant = c;
    }

    public Object clone()
    {
        return new BPushInst(getConstant());
    }

    public final String getName()
    {
        return "push";
    }

    final String getParameters()
    {
        return (new StringBuilder()).append(" ").append(constant.toString()).toString();
    }

    protected void getParameters(UnitPrinter up)
    {
        up.literal(" ");
        up.constant(constant);
    }

    public int getInCount()
    {
        return 0;
    }

    public int getInMachineCount()
    {
        return 0;
    }

    public int getOutCount()
    {
        return 1;
    }

    public int getOutMachineCount()
    {
        return !(constant instanceof LongConstant) && !(constant instanceof DoubleConstant) ? 1 : 2;
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).casePushInst(this);
    }

    public Constant getConstant()
    {
        return constant;
    }

    public void setConstant(Constant c)
    {
        constant = c;
    }

    private Constant constant;
}
