// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrapManager.java

package soot;

import com.google.common.base.Optional;
import java.util.*;
import soot.util.Chain;

// Referenced classes of package soot:
//            Trap, Unit, Hierarchy, RefType, 
//            Scene, Body, ModuleUtil, SootClass, 
//            ModuleRefType

public class TrapManager
{

    public TrapManager()
    {
    }

    public static boolean isExceptionCaughtAt(SootClass e, Unit u, Body b)
    {
        Hierarchy h;
        Chain units;
        Iterator iterator;
        h = Scene.v().getActiveHierarchy();
        units = b.getUnits();
        iterator = b.getTraps().iterator();
_L2:
        Iterator it;
        Trap t;
        do
        {
            if(!iterator.hasNext())
                break MISSING_BLOCK_LABEL_120;
            t = (Trap)iterator.next();
        } while(!h.isClassSubclassOfIncluding(e, t.getException()));
        it = units.iterator(t.getBeginUnit(), units.getPredOf(t.getEndUnit()));
_L4:
        if(!it.hasNext()) goto _L2; else goto _L1
_L1:
        if(!u.equals(it.next())) goto _L4; else goto _L3
_L3:
        return true;
        return false;
    }

    public static List getTrapsAt(Unit unit, Body b)
    {
        Chain units = b.getUnits();
        List trapsList = new ArrayList();
        for(Iterator iterator = b.getTraps().iterator(); iterator.hasNext();)
        {
            Trap t = (Trap)iterator.next();
            Iterator it = units.iterator(t.getBeginUnit(), units.getPredOf(t.getEndUnit()));
            while(it.hasNext()) 
                if(unit.equals(it.next()))
                    trapsList.add(t);
        }

        return trapsList;
    }

    public static Set getTrappedUnitsOf(Body b)
    {
        Chain units = b.getUnits();
        Set trapsSet = new HashSet();
        for(Iterator iterator = b.getTraps().iterator(); iterator.hasNext();)
        {
            Trap t = (Trap)iterator.next();
            Iterator it = units.iterator(t.getBeginUnit(), units.getPredOf(t.getEndUnit()));
            while(it.hasNext()) 
                trapsSet.add(it.next());
        }

        return trapsSet;
    }

    public static void splitTrapsAgainst(Body b, Unit rangeStart, Unit rangeEnd)
    {
        Chain traps;
        Chain units;
        Iterator trapsIt;
        traps = b.getTraps();
        units = b.getUnits();
        trapsIt = traps.snapshotIterator();
_L2:
        Trap t;
        boolean insideRange;
        Iterator unitIt;
        if(!trapsIt.hasNext())
            break MISSING_BLOCK_LABEL_260;
        t = (Trap)trapsIt.next();
        insideRange = false;
        unitIt = units.iterator(t.getBeginUnit(), t.getEndUnit());
_L4:
        if(!unitIt.hasNext()) goto _L2; else goto _L1
_L1:
        Unit u;
        u = (Unit)unitIt.next();
        if(rangeStart.equals(u))
            insideRange = true;
        if(unitIt.hasNext())
            break MISSING_BLOCK_LABEL_154;
        if(!insideRange) goto _L2; else goto _L3
_L3:
        Trap newTrap = (Trap)t.clone();
        t.setBeginUnit(rangeStart);
        newTrap.setEndUnit(rangeStart);
        traps.insertAfter(newTrap, t);
        if(rangeEnd.equals(u))
        {
            if(!insideRange)
                throw new RuntimeException("inversed range?");
            Trap firstTrap = (Trap)t.clone();
            Trap secondTrap = (Trap)t.clone();
            firstTrap.setEndUnit(rangeStart);
            secondTrap.setBeginUnit(rangeStart);
            secondTrap.setEndUnit(rangeEnd);
            t.setBeginUnit(rangeEnd);
            traps.insertAfter(firstTrap, t);
            traps.insertAfter(secondTrap, t);
        }
          goto _L4
    }

    public static List getExceptionTypesOf(Unit u, Body body)
    {
        boolean module_mode = ModuleUtil.module_mode();
        List possibleTypes = new ArrayList();
        Iterator iterator = body.getTraps().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap trap = (Trap)iterator.next();
            if(trap.getHandlerUnit() == u)
            {
                RefType type;
                if(module_mode)
                    type = ModuleRefType.v(trap.getException().getName(), Optional.fromNullable(trap.getException().moduleName));
                else
                    type = RefType.v(trap.getException().getName());
                possibleTypes.add(type);
            }
        } while(true);
        return possibleTypes;
    }
}
