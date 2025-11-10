// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LatestComputation.java

package soot.jimple.toolkits.scalar.pre;

import java.util.*;
import soot.Unit;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.scalar.pre:
//            DelayabilityAnalysis

public class LatestComputation
{

    public LatestComputation(UnitGraph unitGraph, DelayabilityAnalysis delayed, Map equivRhsMap)
    {
        this(unitGraph, delayed, equivRhsMap, ((BoundedFlowSet) (new ArrayPackedSet(new CollectionFlowUniverse(equivRhsMap.values())))));
    }

    public LatestComputation(UnitGraph unitGraph, DelayabilityAnalysis delayed, Map equivRhsMap, BoundedFlowSet set)
    {
        unitToLatest = new HashMap(unitGraph.size() + 1, 0.7F);
        Unit currentUnit;
        FlowSet latest;
        for(Iterator iterator = unitGraph.iterator(); iterator.hasNext(); unitToLatest.put(currentUnit, latest))
        {
            currentUnit = (Unit)iterator.next();
            FlowSet delaySet = (FlowSet)delayed.getFlowBefore(currentUnit);
            FlowSet succCompSet = set.topSet();
            Unit successor;
            for(Iterator iterator1 = unitGraph.getSuccsOf(currentUnit).iterator(); iterator1.hasNext(); succCompSet.intersection((FlowSet)delayed.getFlowBefore(successor), succCompSet))
                successor = (Unit)iterator1.next();

            if(equivRhsMap.get(currentUnit) != null)
                succCompSet.remove(equivRhsMap.get(currentUnit));
            latest = delaySet.emptySet();
            delaySet.difference(succCompSet, latest);
        }

    }

    public FlowSet getFlowBefore(Object node)
    {
        return (FlowSet)unitToLatest.get(node);
    }

    private final Map unitToLatest;
}
