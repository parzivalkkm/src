// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSwitchInst.java

package soot.baf.internal;

import java.util.*;
import soot.Unit;
import soot.UnitBox;
import soot.baf.Baf;
import soot.baf.SwitchInst;

// Referenced classes of package soot.baf.internal:
//            AbstractInst

public abstract class AbstractSwitchInst extends AbstractInst
    implements SwitchInst
{

    public AbstractSwitchInst(Unit defaultTarget, List targets)
    {
        defaultTargetBox = Baf.v().newInstBox(defaultTarget);
        int numTargets = targets.size();
        UnitBox tgts[] = new UnitBox[numTargets];
        for(int i = 0; i < numTargets; i++)
            tgts[i] = Baf.v().newInstBox((Unit)targets.get(i));

        targetBoxes = tgts;
        List unitBoxes = new ArrayList(numTargets + 1);
        UnitBox aunitbox[] = tgts;
        int j = aunitbox.length;
        for(int k = 0; k < j; k++)
        {
            UnitBox element = aunitbox[k];
            unitBoxes.add(element);
        }

        unitBoxes.add(defaultTargetBox);
        this.unitBoxes = Collections.unmodifiableList(unitBoxes);
    }

    public int getInCount()
    {
        return 1;
    }

    public int getInMachineCount()
    {
        return 1;
    }

    public int getOutCount()
    {
        return 0;
    }

    public int getOutMachineCount()
    {
        return 0;
    }

    public List getUnitBoxes()
    {
        return unitBoxes;
    }

    public boolean fallsThrough()
    {
        return false;
    }

    public boolean branches()
    {
        return true;
    }

    public Unit getDefaultTarget()
    {
        return defaultTargetBox.getUnit();
    }

    public void setDefaultTarget(Unit defaultTarget)
    {
        defaultTargetBox.setUnit(defaultTarget);
    }

    public UnitBox getDefaultTargetBox()
    {
        return defaultTargetBox;
    }

    public int getTargetCount()
    {
        return targetBoxes.length;
    }

    public Unit getTarget(int index)
    {
        return targetBoxes[index].getUnit();
    }

    public void setTarget(int index, Unit target)
    {
        targetBoxes[index].setUnit(target);
    }

    public void setTargets(List targets)
    {
        UnitBox targetBoxes[] = this.targetBoxes;
        for(int i = 0; i < targets.size(); i++)
            targetBoxes[i].setUnit((Unit)targets.get(i));

    }

    public UnitBox getTargetBox(int index)
    {
        return targetBoxes[index];
    }

    public List getTargets()
    {
        List targets = new ArrayList();
        UnitBox aunitbox[] = targetBoxes;
        int i = aunitbox.length;
        for(int j = 0; j < i; j++)
        {
            UnitBox element = aunitbox[j];
            targets.add(element.getUnit());
        }

        return targets;
    }

    UnitBox defaultTargetBox;
    UnitBox targetBoxes[];
    List unitBoxes;
}
