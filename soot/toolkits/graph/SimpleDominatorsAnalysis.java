// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleDominatorsFinder.java

package soot.toolkits.graph;

import java.util.*;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.toolkits.graph:
//            DirectedGraph

class SimpleDominatorsAnalysis extends ForwardFlowAnalysis
{

    SimpleDominatorsAnalysis(DirectedGraph graph)
    {
        super(graph);
        List nodes = new ArrayList(graph.size());
        Object n;
        for(Iterator iterator = graph.iterator(); iterator.hasNext(); nodes.add(n))
            n = iterator.next();

        emptySet = new ArrayPackedSet(new CollectionFlowUniverse(nodes));
        fullSet = (BoundedFlowSet)emptySet.clone();
        fullSet.complement();
        doAnalysis();
    }

    protected FlowSet newInitialFlow()
    {
        return fullSet.clone();
    }

    protected FlowSet entryInitialFlow()
    {
        FlowSet initSet = emptySet.clone();
        Object h;
        for(Iterator iterator = graph.getHeads().iterator(); iterator.hasNext(); initSet.add(h))
            h = iterator.next();

        return initSet;
    }

    protected void flowThrough(FlowSet in, Object block, FlowSet out)
    {
        in.copy(out);
        out.add(block);
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.intersection(in2, out);
    }

    protected void mergeInto(Object block, FlowSet inout, FlowSet in)
    {
        inout.intersection(in);
    }

    protected void copy(FlowSet source, FlowSet dest)
    {
        source.copy(dest);
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((FlowSet)obj, obj1, (FlowSet)obj2);
    }

    protected volatile void mergeInto(Object obj, Object obj1, Object obj2)
    {
        mergeInto(obj, (FlowSet)obj1, (FlowSet)obj2);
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

    private final BoundedFlowSet emptySet;
    private final BoundedFlowSet fullSet;
}
