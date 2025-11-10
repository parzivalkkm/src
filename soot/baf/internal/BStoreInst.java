// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BStoreInst.java

package soot.baf.internal;

import java.util.Collections;
import java.util.List;
import soot.*;
import soot.baf.InstSwitch;
import soot.baf.StoreInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractOpTypeInst, BafLocalBox

public class BStoreInst extends AbstractOpTypeInst
    implements StoreInst
{

    public BStoreInst(Type opType, Local local)
    {
        super(opType);
        localBox = new BafLocalBox(local);
        defBoxes = Collections.singletonList(localBox);
    }

    public Object clone()
    {
        return new BStoreInst(getOpType(), getLocal());
    }

    public int getInCount()
    {
        return 1;
    }

    public int getInMachineCount()
    {
        return AbstractJasminClass.sizeOfType(getOpType());
    }

    public int getOutCount()
    {
        return 0;
    }

    public int getOutMachineCount()
    {
        return 0;
    }

    public final String getName()
    {
        return "store";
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
        ((InstSwitch)sw).caseStoreInst(this);
    }

    public void setLocal(Local l)
    {
        localBox.setValue(l);
    }

    public Local getLocal()
    {
        return (Local)localBox.getValue();
    }

    public List getDefBoxes()
    {
        return defBoxes;
    }

    ValueBox localBox;
    List defBoxes;
}
