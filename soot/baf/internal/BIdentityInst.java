// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BIdentityInst.java

package soot.baf.internal;

import java.util.*;
import soot.*;
import soot.baf.*;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public class BIdentityInst extends AbstractInst
    implements IdentityInst
{

    protected BIdentityInst(ValueBox localBox, ValueBox identityValueBox)
    {
        leftBox = localBox;
        rightBox = identityValueBox;
        defBoxes = Collections.singletonList(localBox);
    }

    public BIdentityInst(Value local, Value identityValue)
    {
        this(Baf.v().newLocalBox(local), Baf.v().newIdentityRefBox(identityValue));
    }

    public Object clone()
    {
        return new BIdentityInst(getLeftOp(), getRightOp());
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

    public Value getLeftOp()
    {
        return leftBox.getValue();
    }

    public Value getRightOp()
    {
        return rightBox.getValue();
    }

    public ValueBox getLeftOpBox()
    {
        return leftBox;
    }

    public ValueBox getRightOpBox()
    {
        return rightBox;
    }

    public List getDefBoxes()
    {
        return defBoxes;
    }

    public List getUseBoxes()
    {
        List list = new ArrayList();
        list.addAll(rightBox.getValue().getUseBoxes());
        list.add(rightBox);
        list.addAll(leftBox.getValue().getUseBoxes());
        return list;
    }

    public String toString()
    {
        return (new StringBuilder()).append(leftBox.getValue().toString()).append(" := ").append(rightBox.getValue().toString()).toString();
    }

    public void toString(UnitPrinter up)
    {
        leftBox.toString(up);
        up.literal(" := ");
        rightBox.toString(up);
    }

    public final String getName()
    {
        return ":=";
    }

    public void setLeftOp(Value local)
    {
        leftBox.setValue(local);
    }

    public void setRightOp(Value identityRef)
    {
        rightBox.setValue(identityRef);
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseIdentityInst(this);
    }

    ValueBox leftBox;
    ValueBox rightBox;
    List defBoxes;
}
