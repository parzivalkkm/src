// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZonedBlockGraph.java

package soot.toolkits.graph;

import java.util.Iterator;
import java.util.Set;
import soot.Body;
import soot.Trap;
import soot.util.Chain;
import soot.util.PhaseDumper;

// Referenced classes of package soot.toolkits.graph:
//            BlockGraph, BriefUnitGraph, UnitGraph

public class ZonedBlockGraph extends BlockGraph
{

    public ZonedBlockGraph(Body body)
    {
        this(new BriefUnitGraph(body));
    }

    public ZonedBlockGraph(BriefUnitGraph unitGraph)
    {
        super(unitGraph);
        PhaseDumper.v().dumpGraph(this, mBody);
    }

    protected Set computeLeaders(UnitGraph unitGraph)
    {
        Body body = unitGraph.getBody();
        if(body != mBody)
            throw new RuntimeException("ZonedBlockGraph.computeLeaders() called with a UnitGraph that doesn't match its mBody.");
        Set leaders = super.computeLeaders(unitGraph);
        Trap trap;
        for(Iterator iterator = body.getTraps().iterator(); iterator.hasNext(); leaders.add(trap.getEndUnit()))
        {
            trap = (Trap)iterator.next();
            leaders.add(trap.getBeginUnit());
        }

        return leaders;
    }
}
