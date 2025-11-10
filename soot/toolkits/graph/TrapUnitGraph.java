// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrapUnitGraph.java

package soot.toolkits.graph;

import java.util.*;
import soot.*;
import soot.options.Options;
import soot.util.Chain;
import soot.util.PhaseDumper;

// Referenced classes of package soot.toolkits.graph:
//            UnitGraph

public class TrapUnitGraph extends UnitGraph
{

    public TrapUnitGraph(Body body)
    {
        super(body);
        int size = unitChain.size();
        if(Options.v().time())
            Timers.v().graphTimer.start();
        unitToSuccs = new HashMap(size * 2 + 1, 0.7F);
        unitToPreds = new HashMap(size * 2 + 1, 0.7F);
        buildUnexceptionalEdges(unitToSuccs, unitToPreds);
        buildExceptionalEdges(unitToSuccs, unitToPreds);
        buildHeadsAndTails();
        if(Options.v().time())
            Timers.v().graphTimer.end();
        PhaseDumper.v().dumpGraph(this, body);
    }

    protected void buildExceptionalEdges(Map unitToSuccs, Map unitToPreds)
    {
        for(Iterator iterator = body.getTraps().iterator(); iterator.hasNext();)
        {
            Trap trap = (Trap)iterator.next();
            Unit catcher = trap.getHandlerUnit();
            Unit first = trap.getBeginUnit();
            Unit last = (Unit)unitChain.getPredOf(trap.getEndUnit());
            Iterator unitIt = unitChain.iterator(first, last);
            while(unitIt.hasNext()) 
            {
                Unit trapped = (Unit)unitIt.next();
                addEdge(unitToSuccs, unitToPreds, trapped, catcher);
            }
        }

    }
}
