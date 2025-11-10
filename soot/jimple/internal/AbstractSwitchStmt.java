// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSwitchStmt.java

package soot.jimple.internal;

import java.util.*;
import java.util.function.Function;
import soot.*;
import soot.jimple.SwitchStmt;

// Referenced classes of package soot.jimple.internal:
//            AbstractStmt

public abstract class AbstractSwitchStmt extends AbstractStmt
    implements SwitchStmt
{

    protected transient AbstractSwitchStmt(ValueBox keyBox, UnitBox defaultTargetBox, UnitBox targetBoxes[])
    {
        this.keyBox = keyBox;
        this.defaultTargetBox = defaultTargetBox;
        this.targetBoxes = targetBoxes;
        List list = new ArrayList();
        Collections.addAll(list, targetBoxes);
        list.add(defaultTargetBox);
        stmtBoxes = Collections.unmodifiableList(list);
    }

    protected static UnitBox[] getTargetBoxesArray(List targets, Function stmtBoxWrap)
    {
        UnitBox targetBoxes[] = new UnitBox[targets.size()];
        for(ListIterator it = targets.listIterator(); it.hasNext();)
        {
            Unit u = (Unit)it.next();
            targetBoxes[it.previousIndex()] = (UnitBox)stmtBoxWrap.apply(u);
        }

        return targetBoxes;
    }

    public final Unit getDefaultTarget()
    {
        return defaultTargetBox.getUnit();
    }

    public final void setDefaultTarget(Unit defaultTarget)
    {
        defaultTargetBox.setUnit(defaultTarget);
    }

    public final UnitBox getDefaultTargetBox()
    {
        return defaultTargetBox;
    }

    public final Value getKey()
    {
        return keyBox.getValue();
    }

    public final void setKey(Value key)
    {
        keyBox.setValue(key);
    }

    public final ValueBox getKeyBox()
    {
        return keyBox;
    }

    public final List getUseBoxes()
    {
        List list = new ArrayList(keyBox.getValue().getUseBoxes());
        list.add(keyBox);
        return list;
    }

    public final int getTargetCount()
    {
        return targetBoxes.length;
    }

    public final Unit getTarget(int index)
    {
        return targetBoxes[index].getUnit();
    }

    public final UnitBox getTargetBox(int index)
    {
        return targetBoxes[index];
    }

    public final void setTarget(int index, Unit target)
    {
        targetBoxes[index].setUnit(target);
    }

    public final List getTargets()
    {
        UnitBox boxes[] = targetBoxes;
        List targets = new ArrayList(boxes.length);
        UnitBox aunitbox[] = boxes;
        int i = aunitbox.length;
        for(int j = 0; j < i; j++)
        {
            UnitBox element = aunitbox[j];
            targets.add(element.getUnit());
        }

        return targets;
    }

    public final void setTargets(List targets)
    {
        Unit u;
        for(ListIterator it = targets.listIterator(); it.hasNext(); targetBoxes[it.previousIndex()].setUnit(u))
            u = (Unit)it.next();

    }

    public final void setTargets(Unit targets[])
    {
        int i = 0;
        for(int e = targets.length; i < e; i++)
            targetBoxes[i].setUnit(targets[i]);

    }

    public final List getUnitBoxes()
    {
        return stmtBoxes;
    }

    public final boolean fallsThrough()
    {
        return false;
    }

    public final boolean branches()
    {
        return true;
    }

    protected final ValueBox keyBox;
    protected final UnitBox defaultTargetBox;
    protected final UnitBox targetBoxes[];
    protected final List stmtBoxes;
}
