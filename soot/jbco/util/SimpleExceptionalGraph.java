// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleExceptionalGraph.java

package soot.jbco.util;

import java.util.*;
import soot.*;
import soot.toolkits.graph.TrapUnitGraph;
import soot.util.Chain;

public class SimpleExceptionalGraph extends TrapUnitGraph
{

    public SimpleExceptionalGraph(Body body)
    {
        super(body);
        int size = unitChain.size();
        unitToSuccs = new HashMap(size * 2 + 1, 0.7F);
        unitToPreds = new HashMap(size * 2 + 1, 0.7F);
        buildUnexceptionalEdges(unitToSuccs, unitToPreds);
        buildSimpleExceptionalEdges(unitToSuccs, unitToPreds);
        buildHeadsAndTails();
    }

    protected void buildSimpleExceptionalEdges(Map unitToSuccs, Map unitToPreds)
    {
        for(Iterator iterator = body.getTraps().iterator(); iterator.hasNext();)
        {
            Trap trap = (Trap)iterator.next();
            Unit handler = trap.getHandlerUnit();
            Iterator iterator1 = ((List)unitToPreds.get(trap.getBeginUnit())).iterator();
            while(iterator1.hasNext()) 
            {
                Unit pred = (Unit)iterator1.next();
                addEdge(unitToSuccs, unitToPreds, pred, handler);
            }
        }

    }
}
