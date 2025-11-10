// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractBaseGraph.java

package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.*;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            GraphConstants, BaseGraph, EndpointPair, EndpointPairIterator

abstract class AbstractBaseGraph
    implements BaseGraph
{
    private static abstract class IncidentEdgeSet extends AbstractSet
    {
        private static final class Undirected extends IncidentEdgeSet
        {

            public UnmodifiableIterator iterator()
            {
                return Iterators.unmodifiableIterator(Iterators.transform(graph.adjacentNodes(node).iterator(), new Function() {

                    public EndpointPair apply(Object adjacentNode)
                    {
                        return EndpointPair.unordered(node, adjacentNode);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply(obj);
                    }

                    final Undirected this$0;

                    
                    {
                        this.this$0 = Undirected.this;
                        super();
                    }
                }
));
            }

            public int size()
            {
                return graph.adjacentNodes(node).size();
            }

            public boolean contains(Object obj)
            {
                if(!(obj instanceof EndpointPair))
                    return false;
                EndpointPair endpointPair = (EndpointPair)obj;
                if(endpointPair.isOrdered())
                {
                    return false;
                } else
                {
                    Set adjacent = graph.adjacentNodes(node);
                    Object nodeU = endpointPair.nodeU();
                    Object nodeV = endpointPair.nodeV();
                    return node.equals(nodeV) && adjacent.contains(nodeU) || node.equals(nodeU) && adjacent.contains(nodeV);
                }
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            private Undirected(BaseGraph graph, Object node)
            {
                super(graph, node, null);
            }

        }

        private static final class Directed extends IncidentEdgeSet
        {

            public UnmodifiableIterator iterator()
            {
                return Iterators.unmodifiableIterator(Iterators.concat(Iterators.transform(graph.predecessors(node).iterator(), new Function() {

                    public EndpointPair apply(Object predecessor)
                    {
                        return EndpointPair.ordered(predecessor, node);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply(obj);
                    }

                    final Directed this$0;

                    
                    {
                        this.this$0 = Directed.this;
                        super();
                    }
                }
), Iterators.transform(Sets.difference(graph.successors(node), ImmutableSet.of(node)).iterator(), new Function() {

                    public EndpointPair apply(Object successor)
                    {
                        return EndpointPair.ordered(node, successor);
                    }

                    public volatile Object apply(Object obj)
                    {
                        return apply(obj);
                    }

                    final Directed this$0;

                    
                    {
                        this.this$0 = Directed.this;
                        super();
                    }
                }
)));
            }

            public int size()
            {
                return (graph.inDegree(node) + graph.outDegree(node)) - (graph.successors(node).contains(node) ? 1 : 0);
            }

            public boolean contains(Object obj)
            {
                if(!(obj instanceof EndpointPair))
                    return false;
                EndpointPair endpointPair = (EndpointPair)obj;
                if(!endpointPair.isOrdered())
                {
                    return false;
                } else
                {
                    Object source = endpointPair.source();
                    Object target = endpointPair.target();
                    return node.equals(source) && graph.successors(node).contains(target) || node.equals(target) && graph.predecessors(node).contains(source);
                }
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            private Directed(BaseGraph graph, Object node)
            {
                super(graph, node, null);
            }

        }


        public static IncidentEdgeSet of(BaseGraph graph, Object node)
        {
            return ((IncidentEdgeSet) (graph.isDirected() ? new Directed(graph, node) : new Undirected(graph, node)));
        }

        public boolean remove(Object o)
        {
            throw new UnsupportedOperationException();
        }

        protected final Object node;
        protected final BaseGraph graph;

        private IncidentEdgeSet(BaseGraph graph, Object node)
        {
            this.graph = graph;
            this.node = node;
        }

    }


    AbstractBaseGraph()
    {
    }

    protected long edgeCount()
    {
        long degreeSum = 0L;
        for(Iterator iterator = nodes().iterator(); iterator.hasNext();)
        {
            Object node = iterator.next();
            degreeSum += degree(node);
        }

        Preconditions.checkState((degreeSum & 1L) == 0L);
        return degreeSum >>> 1;
    }

    public Set edges()
    {
        return new AbstractSet() {

            public UnmodifiableIterator iterator()
            {
                return EndpointPairIterator.of(AbstractBaseGraph.this);
            }

            public int size()
            {
                return Ints.saturatedCast(edgeCount());
            }

            public boolean remove(Object o)
            {
                throw new UnsupportedOperationException();
            }

            public boolean contains(Object obj)
            {
                if(!(obj instanceof EndpointPair))
                {
                    return false;
                } else
                {
                    EndpointPair endpointPair = (EndpointPair)obj;
                    return isOrderingCompatible(endpointPair) && nodes().contains(endpointPair.nodeU()) && successors(endpointPair.nodeU()).contains(endpointPair.nodeV());
                }
            }

            public volatile Iterator iterator()
            {
                return iterator();
            }

            final AbstractBaseGraph this$0;

            
            {
                this.this$0 = AbstractBaseGraph.this;
                super();
            }
        }
;
    }

    public Set incidentEdges(Object node)
    {
        Preconditions.checkNotNull(node);
        Preconditions.checkArgument(nodes().contains(node), "Node %s is not an element of this graph.", node);
        return IncidentEdgeSet.of(this, node);
    }

    public int degree(Object node)
    {
        if(isDirected())
        {
            return IntMath.saturatedAdd(predecessors(node).size(), successors(node).size());
        } else
        {
            Set neighbors = adjacentNodes(node);
            int selfLoopCount = !allowsSelfLoops() || !neighbors.contains(node) ? 0 : 1;
            return IntMath.saturatedAdd(neighbors.size(), selfLoopCount);
        }
    }

    public int inDegree(Object node)
    {
        return isDirected() ? predecessors(node).size() : degree(node);
    }

    public int outDegree(Object node)
    {
        return isDirected() ? successors(node).size() : degree(node);
    }

    public boolean hasEdgeConnecting(Object nodeU, Object nodeV)
    {
        Preconditions.checkNotNull(nodeU);
        Preconditions.checkNotNull(nodeV);
        return nodes().contains(nodeU) && successors(nodeU).contains(nodeV);
    }

    public boolean hasEdgeConnecting(EndpointPair endpoints)
    {
        Preconditions.checkNotNull(endpoints);
        if(!isOrderingCompatible(endpoints))
        {
            return false;
        } else
        {
            Object nodeU = endpoints.nodeU();
            Object nodeV = endpoints.nodeV();
            return nodes().contains(nodeU) && successors(nodeU).contains(nodeV);
        }
    }

    protected final void validateEndpoints(EndpointPair endpoints)
    {
        Preconditions.checkNotNull(endpoints);
        Preconditions.checkArgument(isOrderingCompatible(endpoints), "Mismatch: unordered endpoints cannot be used with directed graphs");
    }

    protected final boolean isOrderingCompatible(EndpointPair endpoints)
    {
        return endpoints.isOrdered() || !isDirected();
    }
}
