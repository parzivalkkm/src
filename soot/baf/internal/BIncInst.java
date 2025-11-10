// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BIncInst.java

package soot.baf.internal;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.baf.IncInst;
import soot.baf.InstSwitch;
import soot.jimple.Constant;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst, BafLocalBox

public class BIncInst extends AbstractInst
    implements IncInst
{

    public BIncInst(Local local, Constant constant)
    {
        mConstant = constant;
        localBox = new BafLocalBox(local);
        useBoxes = Collections.singletonList(localBox);
        defLocalBox = new BafLocalBox(local);
        mDefBoxes = Collections.singletonList(defLocalBox);
    }

    public Object clone()
    {
        return new BIncInst(getLocal(), getConstant());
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
        return 0;
    }

    public int getOutMachineCount()
    {
        return 0;
    }

    public Constant getConstant()
    {
        return mConstant;
    }

    public void setConstant(Constant aConstant)
    {
        mConstant = aConstant;
    }

    public final String getName()
    {
        return "inc.i";
    }

    final String getParameters()
    {
        return (new StringBuilder()).append(" ").append(localBox.getValue().toString()).toString();
    }

    protected void getParameters(UnitPrinter up)
    {
        up.literal(" ");
        localBox.toString(up);
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseIncInst(this);
    }

    public void setLocal(Local l)
    {
        localBox.setValue(l);
    }

    public Local getLocal()
    {
        return (Local)localBox.getValue();
    }

    public List getUseBoxes()
    {
        return useBoxes;
    }

    public List getDefBoxes()
    {
        return mDefBoxes;
    }

    public String toString()
    {
        return (new StringBuilder()).append("inc.i ").append(getLocal()).append(" ").append(getConstant()).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("inc.i ");
        localBox.toString(up);
        up.literal(" ");
        up.constant(mConstant);
    }

    final ValueBox localBox;
    final ValueBox defLocalBox;
    final List useBoxes;
    final List mDefBoxes;
    Constant mConstant;
}
