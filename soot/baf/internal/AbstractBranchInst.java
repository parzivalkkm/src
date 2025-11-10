// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractBranchInst.java

package soot.baf.internal;

import java.util.Collections;
import java.util.List;
import soot.*;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public abstract class AbstractBranchInst extends AbstractInst
{

    AbstractBranchInst(UnitBox targetBox)
    {
        this.targetBox = targetBox;
        targetBoxes = Collections.singletonList(targetBox);
    }

    public String toString()
    {
        Unit targetUnit = getTarget();
        String target;
        if(this == targetUnit)
            target = getName();
        else
            target = targetUnit.toString();
        return (new StringBuilder()).append(getName()).append(" ").append(target).toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal(getName());
        up.literal(" ");
        targetBox.toString(up);
    }

    public Unit getTarget()
    {
        return targetBox.getUnit();
    }

    public void setTarget(Unit target)
    {
        targetBox.setUnit(target);
    }

    public UnitBox getTargetBox()
    {
        return targetBox;
    }

    public List getUnitBoxes()
    {
        return targetBoxes;
    }

    public boolean branches()
    {
        return true;
    }

    UnitBox targetBox;
    final List targetBoxes;
}
