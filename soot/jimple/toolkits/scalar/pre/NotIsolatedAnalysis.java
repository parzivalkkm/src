// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotIsolatedAnalysis.java

package soot.jimple.toolkits.scalar.pre;

import java.util.Map;
import soot.EquivalentValue;
import soot.Unit;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.scalar.pre:
//            LatestComputation

public class NotIsolatedAnalysis extends BackwardFlowAnalysis
{

    public NotIsolatedAnalysis(DirectedGraph dg, LatestComputation latest, Map equivRhsMap)
    {
        this(dg, latest, equivRhsMap, ((BoundedFlowSet) (new ArrayPackedSet(new CollectionFlowUniverse(equivRhsMap.values())))));
    }

    public NotIsolatedAnalysis(DirectedGraph dg, LatestComputation latest, Map equivRhsMap, BoundedFlowSet set)
    {
        super(dg);
        this.set = set;
        unitToGen = equivRhsMap;
        unitToLatest = latest;
        doAnalysis();
    }

    protected FlowSet newInitialFlow()
    {
        return set.emptySet();
    }

    protected FlowSet entryInitialFlow()
    {
        return newInitialFlow();
    }

    protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
    {
        in.copy(out);
        EquivalentValue rhs = (EquivalentValue)unitToGen.get(unit);
        if(rhs != null)
            out.add(rhs);
        FlowSet latest = unitToLatest.getFlowBefore(unit);
        out.difference(latest);
    }

    protected void merge(FlowSet inSet1, FlowSet inSet2, FlowSet outSet)
    {
        inSet1.union(inSet2, outSet);
    }

    protected void copy(FlowSet sourceSet, FlowSet destSet)
    {
        sourceSet.copy(destSet);
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((FlowSet)obj, (Unit)obj1, (FlowSet)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((FlowSet)obj, (FlowSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((FlowSet)obj, (FlowSet)obj1, (FlowSet)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private final LatestComputation unitToLatest;
    private final Map unitToGen;
    private final FlowSet set;
}
