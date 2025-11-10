// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassicCompleteUnitGraph.java

package soot.toolkits.graph;

import java.util.*;
import soot.*;
import soot.util.Chain;

// Referenced classes of package soot.toolkits.graph:
//            TrapUnitGraph

public class ClassicCompleteUnitGraph extends TrapUnitGraph
{

    public ClassicCompleteUnitGraph(Body body)
    {
        super(body);
    }

    protected void buildExceptionalEdges(Map unitToSuccs, Map unitToPreds)
    {
        super.buildExceptionalEdges(unitToSuccs, unitToPreds);
        for(Iterator iterator = body.getTraps().iterator(); iterator.hasNext();)
        {
            Trap trap = (Trap)iterator.next();
            Unit catcher = trap.getHandlerUnit();
            Iterator iterator1 = (new ArrayList(getPredsOf(trap.getBeginUnit()))).iterator();
            while(iterator1.hasNext()) 
            {
                Unit pred = (Unit)iterator1.next();
                addEdge(unitToSuccs, unitToPreds, pred, catcher);
            }
        }

    }
}
