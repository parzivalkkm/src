// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractNetwork.java

package com.google.common.graph;

import com.google.common.base.*;
import com.google.common.collect.*;
import com.google.common.math.IntMath;
import java.util.*;

// Referenced classes of package com.google.common.graph:
//            GraphConstants, Network, EndpointPair, Graph, 
//            AbstractGraph, ElementOrder

public abstract class AbstractNetwork
    implements Network
{

    public AbstractNetwork()
    {
    }

    public Graph asGraph()
    {
        return new AbstractGraph() {

            public Set nodes()
            {
                return AbstractNetwork.this.nodes();
            }

            public Set edges()
            {
                if(allowsParallelEdges())
                    return super.edges();
                else
                    return new AbstractSet() {

                        public Iterator iterator()
                        {
                            return Iterators.transform(edges().iterator(), new Function() {

                                public EndpointPair apply(Object edge)
                                {
                                    return incidentNodes(edge);
                                }

                                public volatile Object apply(Object obj)
                                {
                                    return apply(obj);
                                }

                                final _cls1 this$2;

                        
                        {
                            this.this$2 = _cls1.this;
                            super();
                        }
                            }
);
                        }

                        public int size()
                        {
                            return edges().size();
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

                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                    }
;
            }

            public ElementOrder nodeOrder()
            {
                return AbstractNetwork.this.nodeOrder();
            }

            public boolean isDirected()
            {
                return AbstractNetwork.this.isDirected();
            }

            public boolean allowsSelfLoops()
            {
                return AbstractNetwork.this.allowsSelfLoops();
            }

            public Set adjacentNodes(Object node)
            {
                return AbstractNetwork.this.adjacentNodes(node);
            }

            public Set predecessors(Object node)
            {
                return AbstractNetwork.this.predecessors(node);
            }

            public Set successors(Object node)
            {
                return AbstractNetwork.this.successors(node);
            }

            public volatile Iterable successors(Object obj)
            {
                return successors(obj);
            }

            public volatile Iterable predecessors(Object obj)
            {
                return predecessors(obj);
            }

            final AbstractNetwork this$0;

            
            {
                this.this$0 = AbstractNetwork.this;
                super();
            }
        }
;
    }

    public int degree(Object node)
    {
        if(isDirected())
            return IntMath.saturatedAdd(inEdges(node).size(), outEdges(node).size());
        else
            return IntMath.saturatedAdd(incidentEdges(node).size(), edgesConnecting(node, node).size());
    }

    public int inDegree(Object node)
    {
        return isDirected() ? inEdges(node).size() : degree(node);
    }

    public int outDegree(Object node)
    {
        return isDirected() ? outEdges(node).size() : degree(node);
    }

    public Set adjacentEdges(Object edge)
    {
        EndpointPair endpointPair = incidentNodes(edge);
        Set endpointPairIncidentEdges = Sets.union(incidentEdges(endpointPair.nodeU()), incidentEdges(endpointPair.nodeV()));
        return Sets.difference(endpointPairIncidentEdges, ImmutableSet.of(edge));
    }

    public Set edgesConnecting(Object nodeU, Object nodeV)
    {
        Set outEdgesU = outEdges(nodeU);
        Set inEdgesV = inEdges(nodeV);
        return outEdgesU.size() > inEdgesV.size() ? Collections.unmodifiableSet(Sets.filter(inEdgesV, connectedPredicate(nodeV, nodeU))) : Collections.unmodifiableSet(Sets.filter(outEdgesU, connectedPredicate(nodeU, nodeV)));
    }

    public Set edgesConnecting(EndpointPair endpoints)
    {
        validateEndpoints(endpoints);
        return edgesConnecting(endpoints.nodeU(), endpoints.nodeV());
    }

    private Predicate connectedPredicate(final Object nodePresent, final Object nodeToCheck)
    {
        return new Predicate() {

            public boolean apply(Object edge)
            {
                return incidentNodes(edge).adjacentNode(nodePresent).equals(nodeToCheck);
            }

            final Object val$nodePresent;
            final Object val$nodeToCheck;
            final AbstractNetwork this$0;

            
            {
                this.this$0 = AbstractNetwork.this;
                nodePresent = obj;
                nodeToCheck = obj1;
                super();
            }
        }
;
    }

    public Object edgeConnectingOrNull(Object nodeU, Object nodeV)
    {
        Set edgesConnecting = edgesConnecting(nodeU, nodeV);
        switch(edgesConnecting.size())
        {
        case 0: // '\0'
            return null;

        case 1: // '\001'
            return edgesConnecting.iterator().next();
        }
        throw new IllegalArgumentException(String.format("Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead.", new Object[] {
            nodeU, nodeV
        }));
    }

    public Object edgeConnectingOrNull(EndpointPair endpoints)
    {
        validateEndpoints(endpoints);
        return edgeConnectingOrNull(endpoints.nodeU(), endpoints.nodeV());
    }

    public boolean hasEdgeConnecting(Object nodeU, Object nodeV)
    {
        return !edgesConnecting(nodeU, nodeV).isEmpty();
    }

    public boolean hasEdgeConnecting(EndpointPair endpoints)
    {
        Preconditions.checkNotNull(endpoints);
        if(!isOrderingCompatible(endpoints))
            return false;
        else
            return !edgesConnecting(endpoints.nodeU(), endpoints.nodeV()).isEmpty();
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

    public final boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof Network))
        {
            return false;
        } else
        {
            Network other = (Network)obj;
            return isDirected() == other.isDirected() && nodes().equals(other.nodes()) && edgeIncidentNodesMap(this).equals(edgeIncidentNodesMap(other));
        }
    }

    public final int hashCode()
    {
        return edgeIncidentNodesMap(this).hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("isDirected: ").append(isDirected()).append(", allowsParallelEdges: ").append(allowsParallelEdges()).append(", allowsSelfLoops: ").append(allowsSelfLoops()).append(", nodes: ").append(nodes()).append(", edges: ").append(edgeIncidentNodesMap(this)).toString();
    }

    private static Map edgeIncidentNodesMap(Network network)
    {
        Function edgeToIncidentNodesFn = new Function(network) {

            public EndpointPair apply(Object edge)
            {
                return network.incidentNodes(edge);
            }

            public volatile Object apply(Object obj)
            {
                return apply(obj);
            }

            final Network val$network;

            
            {
                network = network1;
                super();
            }
        }
;
        return Maps.asMap(network.edges(), edgeToIncidentNodesFn);
    }
}
