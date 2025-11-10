// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleDominatorsFinder.java

package soot.toolkits.graph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.toolkits.graph:
//            SimpleDominatorsAnalysis, DominatorsFinder, DirectedGraph

public class SimpleDominatorsFinder
    implements DominatorsFinder
{

    public SimpleDominatorsFinder(DirectedGraph graph)
    {
        this.graph = graph;
        nodeToDominators = new HashMap(graph.size() * 2 + 1, 0.7F);
        SimpleDominatorsAnalysis analysis = new SimpleDominatorsAnalysis(graph);
        Object node;
        for(Iterator iterator = graph.iterator(); iterator.hasNext(); nodeToDominators.put(node, analysis.getFlowAfter(node)))
            node = iterator.next();

    }

    public DirectedGraph getGraph()
    {
        return graph;
    }

    public List getDominators(Object node)
    {
        return ((FlowSet)nodeToDominators.get(node)).toList();
    }

    public Object getImmediateDominator(Object node)
    {
        if(getGraph().getHeads().contains(node))
            return null;
        FlowSet head = ((FlowSet)nodeToDominators.get(node)).clone();
        head.remove(node);
        for(Iterator iterator = head.iterator(); iterator.hasNext();)
        {
            Object dominator = iterator.next();
            if(((FlowSet)nodeToDominators.get(dominator)).isSubSet(head))
                return dominator;
        }

        return null;
    }

    public boolean isDominatedBy(Object node, Object dominator)
    {
        return ((FlowSet)nodeToDominators.get(node)).contains(dominator);
    }

    public boolean isDominatedByAll(Object node, Collection dominators)
    {
        FlowSet f = (FlowSet)nodeToDominators.get(node);
        for(Iterator iterator = dominators.iterator(); iterator.hasNext();)
        {
            Object n = iterator.next();
            if(!f.contains(n))
                return false;
        }

        return true;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/graph/SimpleDominatorsFinder);
    protected final DirectedGraph graph;
    protected final Map nodeToDominators;

}
