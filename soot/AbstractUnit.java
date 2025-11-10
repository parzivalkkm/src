// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnit.java

package soot;

import java.util.*;
import soot.tagkit.AbstractHost;
import soot.util.Switch;

// Referenced classes of package soot:
//            UnitBox, Unit

public abstract class AbstractUnit extends AbstractHost
    implements Unit
{

    public AbstractUnit()
    {
        boxesPointingToThis = null;
    }

    public abstract Object clone();

    public List getUseBoxes()
    {
        return Collections.emptyList();
    }

    public List getDefBoxes()
    {
        return Collections.emptyList();
    }

    public List getUnitBoxes()
    {
        return Collections.emptyList();
    }

    public List getBoxesPointingToThis()
    {
        List ref = boxesPointingToThis;
        return ref != null ? Collections.unmodifiableList(ref) : Collections.emptyList();
    }

    public void addBoxPointingToThis(UnitBox b)
    {
        List ref = boxesPointingToThis;
        if(ref == null)
            boxesPointingToThis = ref = new ArrayList();
        ref.add(b);
    }

    public void removeBoxPointingToThis(UnitBox b)
    {
        List ref = boxesPointingToThis;
        if(ref != null)
            ref.remove(b);
    }

    public void clearUnitBoxes()
    {
        UnitBox ub;
        for(Iterator iterator = getUnitBoxes().iterator(); iterator.hasNext(); ub.setUnit(null))
            ub = (UnitBox)iterator.next();

    }

    public List getUseAndDefBoxes()
    {
        List useBoxes = getUseBoxes();
        List defBoxes = getDefBoxes();
        if(useBoxes.isEmpty())
            return defBoxes;
        if(defBoxes.isEmpty())
        {
            return useBoxes;
        } else
        {
            List valueBoxes = new ArrayList(defBoxes.size() + useBoxes.size());
            valueBoxes.addAll(defBoxes);
            valueBoxes.addAll(useBoxes);
            return valueBoxes;
        }
    }

    public void apply(Switch switch1)
    {
    }

    public void redirectJumpsToThisTo(Unit newLocation)
    {
        Iterator iterator = (new ArrayList(getBoxesPointingToThis())).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            UnitBox box = (UnitBox)iterator.next();
            if(box.getUnit() != this)
                throw new RuntimeException("Something weird's happening");
            if(box.isBranchTarget())
                box.setUnit(newLocation);
        } while(true);
    }

    protected List boxesPointingToThis;
}
