// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BranchedFlowAnalysis.java

package soot.toolkits.scalar;

import java.util.*;
import soot.Unit;
import soot.toolkits.graph.DirectedGraph;

// Referenced classes of package soot.toolkits.scalar:
//            AbstractFlowAnalysis

public abstract class BranchedFlowAnalysis extends AbstractFlowAnalysis
{

    public BranchedFlowAnalysis(DirectedGraph graph)
    {
        super(graph);
        unitToAfterFallFlow = new HashMap(graph.size() * 2 + 1, 0.7F);
        unitToAfterBranchFlow = new HashMap(graph.size() * 2 + 1, 0.7F);
    }

    protected abstract void flowThrough(Object obj, Unit unit, List list, List list1);

    public Object getFallFlowAfter(Unit s)
    {
        List fl = (List)unitToAfterFallFlow.get(s);
        return fl.isEmpty() ? newInitialFlow() : fl.get(0);
    }

    public List getBranchFlowAfter(Unit s)
    {
        return (List)unitToAfterBranchFlow.get(s);
    }

    protected final Map unitToAfterFallFlow;
    protected final Map unitToAfterBranchFlow;
}
