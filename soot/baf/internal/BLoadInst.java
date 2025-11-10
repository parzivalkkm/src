// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BLoadInst.java

package soot.baf.internal;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.baf.InstSwitch;
import soot.baf.LoadInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst, BafLocalBox

public class BLoadInst extends AbstractOpTypeInst
    implements LoadInst
{

    public BLoadInst(Type opType, Local local)
    {
        super(opType);
        localBox = new BafLocalBox(local);
        useBoxes = Collections.singletonList(localBox);
    }

    public Object clone()
    {
        return new BLoadInst(getOpType(), getLocal());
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

    public final String getName()
    {
        return "load";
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
        ((InstSwitch)sw).caseLoadInst(this);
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

    ValueBox localBox;
    List useBoxes;
}
