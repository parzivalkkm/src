// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EndpointPairIterator.java

package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import java.util.Iterator;
import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            BaseGraph, EndpointPair

abstract class EndpointPairIterator extends AbstractIterator
{
    private static final class Undirected extends EndpointPairIterator
    {

        protected EndpointPair computeNext()
        {
            do
            {
                while(successorIterator.hasNext()) 
                {
                    Object otherNode = successorIterator.next();
                    if(!visitedNodes.contains(otherNode))
                        return EndpointPair.unordered(node, otherNode);
                }
                visitedNodes.add(node);
            } while(advance());
            visitedNodes = null;
            return (EndpointPair)endOfData();
        }

        protected volatile Object computeNext()
        {
            return computeNext();
        }

        private Set visitedNodes;

        private Undirected(BaseGraph graph)
        {
            super(graph, null);
            visitedNodes = Sets.newHashSetWithExpectedSize(graph.nodes().size());
        }

    }

    private static final class Directed extends EndpointPairIterator
    {

        protected EndpointPair computeNext()
        {
            do
                if(successorIterator.hasNext())
                    return EndpointPair.ordered(node, successorIterator.next());
            while(advance());
            return (EndpointPair)endOfData();
        }

        protected volatile Object computeNext()
        {
            return computeNext();
        }

        private Directed(BaseGraph graph)
        {
            super(graph, null);
        }

    }


    static EndpointPairIterator of(BaseGraph graph)
    {
        return ((EndpointPairIterator) (graph.isDirected() ? new Directed(graph) : new Undirected(graph)));
    }

    private EndpointPairIterator(BaseGraph graph)
    {
        node = null;
        successorIterator = ImmutableSet.of().iterator();
        this.graph = graph;
        nodeIterator = graph.nodes().iterator();
    }

    protected final boolean advance()
    {
        Preconditions.checkState(!successorIterator.hasNext());
        if(!nodeIterator.hasNext())
        {
            return false;
        } else
        {
            node = nodeIterator.next();
            successorIterator = graph.successors(node).iterator();
            return true;
        }
    }


    private final BaseGraph graph;
    private final Iterator nodeIterator;
    protected Object node;
    protected Iterator successorIterator;
}
