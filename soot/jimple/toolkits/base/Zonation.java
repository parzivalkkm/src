// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Zonation.java

package soot.jimple.toolkits.base;

import java.util.*;
import soot.Trap;
import soot.Unit;
import soot.jimple.StmtBody;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.base:
//            Zone

public class Zonation
{

    public Zonation(StmtBody body)
    {
        Chain units = body.getUnits();
        zoneCount = 0;
        unitToZone = new HashMap(units.size() * 2 + 1, 0.7F);
        Map unitToTrapBoundaries = new HashMap();
        Trap t;
        for(Iterator iterator = body.getTraps().iterator(); iterator.hasNext(); addTrapBoundary(t.getEndUnit(), t, unitToTrapBoundaries))
        {
            t = (Trap)iterator.next();
            addTrapBoundary(t.getBeginUnit(), t, unitToTrapBoundaries);
        }

        Map trapListToZone = new HashMap(10, 0.7F);
        List currentTraps = new ArrayList();
        Zone currentZone = new Zone("0");
        trapListToZone.put(new ArrayList(), currentZone);
        Unit u;
        for(Iterator iterator1 = units.iterator(); iterator1.hasNext(); unitToZone.put(u, currentZone))
        {
            u = (Unit)iterator1.next();
            List trapBoundaries = (List)unitToTrapBoundaries.get(u);
            if(trapBoundaries == null || trapBoundaries.isEmpty())
                continue;
            for(Iterator iterator2 = trapBoundaries.iterator(); iterator2.hasNext();)
            {
                Trap trap = (Trap)iterator2.next();
                if(currentTraps.contains(trap))
                    currentTraps.remove(trap);
                else
                    currentTraps.add(trap);
            }

            if(trapListToZone.containsKey(currentTraps))
            {
                currentZone = (Zone)trapListToZone.get(currentTraps);
            } else
            {
                zoneCount++;
                currentZone = new Zone(Integer.toString(zoneCount));
                trapListToZone.put(currentTraps, currentZone);
            }
        }

    }

    private void addTrapBoundary(Unit unit, Trap t, Map unitToTrapBoundaries)
    {
        List boundary = (List)unitToTrapBoundaries.get(unit);
        if(boundary == null)
        {
            boundary = new ArrayList();
            unitToTrapBoundaries.put(unit, boundary);
        }
        boundary.add(t);
    }

    public Zone getZoneOf(Unit u)
    {
        Zone z = (Zone)unitToZone.get(u);
        if(z == null)
            throw new RuntimeException("null zone!");
        else
            return z;
    }

    public int getZoneCount()
    {
        return zoneCount;
    }

    private final Map unitToZone;
    private int zoneCount;
}
