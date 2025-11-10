// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DelayabilityAnalysis.java

package soot.jimple.toolkits.scalar.pre;

import java.util.Iterator;
import java.util.Map;
import soot.EquivalentValue;
import soot.Unit;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.scalar.pre:
//            EarliestnessComputation

public class DelayabilityAnalysis extends ForwardFlowAnalysis
{

    /**
     * @deprecated Method DelayabilityAnalysis is deprecated
     */

    public DelayabilityAnalysis(DirectedGraph dg)
    {
        super(dg);
        throw new RuntimeException("Don't use this Constructor!");
    }

    public DelayabilityAnalysis(DirectedGraph dg, EarliestnessComputation earliest, Map equivRhsMap)
    {
        this(dg, earliest, equivRhsMap, ((BoundedFlowSet) (new ArrayPackedSet(new CollectionFlowUniverse(equivRhsMap.values())))));
    }

    public DelayabilityAnalysis(DirectedGraph dg, EarliestnessComputation earliest, Map equivRhsMap, BoundedFlowSet set)
    {
        super(dg);
        this.set = set;
        unitToKillValue = equivRhsMap;
        this.earliest = earliest;
        doAnalysis();
        Unit currentUnit;
        for(Iterator iterator = dg.iterator(); iterator.hasNext(); ((FlowSet)getFlowBefore(currentUnit)).union(earliest.getFlowBefore(currentUnit)))
            currentUnit = (Unit)iterator.next();

    }

    protected FlowSet newInitialFlow()
    {
        return set.topSet();
    }

    protected FlowSet entryInitialFlow()
    {
        return set.emptySet();
    }

    protected void flowThrough(FlowSet in, Unit u, FlowSet out)
    {
        in.copy(out);
        out.union(earliest.getFlowBefore(u));
        EquivalentValue equiVal = (EquivalentValue)unitToKillValue.get(u);
        if(equiVal != null)
            out.remove(equiVal);
    }

    protected void merge(FlowSet inSet1, FlowSet inSet2, FlowSet outSet)
    {
        inSet1.intersection(inSet2, outSet);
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

    private final EarliestnessComputation earliest;
    private final Map unitToKillValue;
    private final BoundedFlowSet set;
}
