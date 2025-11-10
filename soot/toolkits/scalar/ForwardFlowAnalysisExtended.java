// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ForwardFlowAnalysisExtended.java

package soot.toolkits.scalar;

import java.util.*;
import soot.Timers;
import soot.toolkits.graph.*;

public abstract class ForwardFlowAnalysisExtended
{

    public ForwardFlowAnalysisExtended(DirectedGraph graph)
    {
        this.graph = graph;
        unitToBeforeFlow = new IdentityHashMap(graph.size() * 2 + 1);
        unitToAfterFlow = new IdentityHashMap(graph.size() * 2 + 1);
    }

    protected Orderer constructOrderer()
    {
        return new PseudoTopologicalOrderer();
    }

    protected abstract Object newInitialFlow();

    protected abstract Object entryInitialFlow();

    protected abstract void copy(Object obj, Object obj1);

    protected abstract void merge(Object obj, Object obj1, Object obj2);

    protected void merge(Object succNode, Object in1, Object in2, Object out)
    {
        merge(in1, in2, out);
    }

    protected void mergeInto(Object succNode, Object inout, Object in)
    {
        Object tmp = newInitialFlow();
        merge(succNode, inout, in, tmp);
        copy(tmp, inout);
    }

    public Object getFromMap(Map map, Object s, Object t)
    {
        Map m = (Map)map.get(s);
        return m == null ? null : m.get(t);
    }

    public void putToMap(Map map, Object s, Object t, Object val)
    {
        Map m = (Map)map.get(s);
        if(m == null)
        {
            m = new IdentityHashMap();
            map.put(s, m);
        }
        m.put(t, val);
    }

    protected void doAnalysis()
    {
        List orderedUnits = constructOrderer().newList(graph, false);
        int n = orderedUnits.size();
        BitSet head = new BitSet();
        BitSet work = new BitSet(n);
        work.set(0, n);
        Map index = new IdentityHashMap(n * 2 + 1);
        int i = 0;
        for(Iterator iterator1 = orderedUnits.iterator(); iterator1.hasNext();)
        {
            Object s = iterator1.next();
            index.put(s, Integer.valueOf(i++));
            Iterator iterator3 = graph.getSuccsOf(s).iterator();
            while(iterator3.hasNext()) 
            {
                Object v = iterator3.next();
                putToMap(unitToBeforeFlow, s, v, newInitialFlow());
                putToMap(unitToAfterFlow, s, v, newInitialFlow());
            }
        }

        for(Iterator iterator = graph.getHeads().iterator(); iterator.hasNext();)
        {
            Object s = iterator.next();
            head.set(((Integer)index.get(s)).intValue());
            Iterator iterator2 = graph.getSuccsOf(s).iterator();
            while(iterator2.hasNext()) 
            {
                Object v = iterator2.next();
                putToMap(unitToBeforeFlow, s, v, entryInitialFlow());
            }
        }

        int numComputations = 0;
        Object previousFlow = newInitialFlow();
        for(int i = work.nextSetBit(0); i >= 0; i = work.nextSetBit(i + 1))
        {
            work.clear(i);
            Object s = orderedUnits.get(i);
            int k = i;
            for(Iterator iterator4 = graph.getSuccsOf(s).iterator(); iterator4.hasNext();)
            {
                Object v = iterator4.next();
                Object beforeFlow = getFromMap(unitToBeforeFlow, s, v);
                Object afterFlow = getFromMap(unitToAfterFlow, s, v);
                copy(afterFlow, previousFlow);
                Iterator it = graph.getPredsOf(s).iterator();
                if(it.hasNext())
                {
                    copy(getFromMap(unitToAfterFlow, it.next(), s), beforeFlow);
                    for(; it.hasNext(); mergeInto(s, beforeFlow, getFromMap(unitToAfterFlow, it.next(), s)));
                    if(head.get(k))
                        mergeInto(s, beforeFlow, entryInitialFlow());
                }
                flowThrough(beforeFlow, s, v, afterFlow);
                boolean hasChanged = !previousFlow.equals(afterFlow);
                if(hasChanged)
                {
                    int j = ((Integer)index.get(v)).intValue();
                    work.set(j);
                    i = Math.min(i, j - 1);
                }
                numComputations++;
            }

        }

        Timers.v().totalFlowNodes += n;
        Timers.v().totalFlowComputations += numComputations;
    }

    protected abstract void flowThrough(Object obj, Object obj1, Object obj2, Object obj3);

    public Object getFlowBefore(Object s)
    {
        Object beforeFlow = null;
        Iterator it = graph.getPredsOf(s).iterator();
        if(it.hasNext())
        {
            beforeFlow = getFromMap(unitToAfterFlow, it.next(), s);
            for(; it.hasNext(); mergeInto(s, beforeFlow, getFromMap(unitToAfterFlow, it.next(), s)));
        }
        return beforeFlow;
    }

    protected Map unitToBeforeFlow;
    protected Map unitToAfterFlow;
    protected DirectedGraph graph;
}
