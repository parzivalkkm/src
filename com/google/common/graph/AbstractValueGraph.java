// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractValueGraph.java

package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Set;

// Referenced classes of package com.google.common.graph:
//            AbstractBaseGraph, ValueGraph, Graph, EndpointPair, 
//            AbstractGraph, ElementOrder

public abstract class AbstractValueGraph extends AbstractBaseGraph
    implements ValueGraph
{

    public AbstractValueGraph()
    {
    }

    public Graph asGraph()
    {
        return new AbstractGraph() {

            public Set nodes()
            {
                return AbstractValueGraph.this.nodes();
            }

            public Set edges()
            {
                return AbstractValueGraph.this.edges();
            }

            public boolean isDirected()
            {
                return AbstractValueGraph.this.isDirected();
            }

            public boolean allowsSelfLoops()
            {
                return AbstractValueGraph.this.allowsSelfLoops();
            }

            public ElementOrder nodeOrder()
            {
                return AbstractValueGraph.this.nodeOrder();
            }

            public Set adjacentNodes(Object node)
            {
                return AbstractValueGraph.this.adjacentNodes(node);
            }

            public Set predecessors(Object node)
            {
                return AbstractValueGraph.this.predecessors(node);
            }

            public Set successors(Object node)
            {
                return AbstractValueGraph.this.successors(node);
            }

            public int degree(Object node)
            {
                return AbstractValueGraph.this.degree(node);
            }

            public int inDegree(Object node)
            {
                return AbstractValueGraph.this.inDegree(node);
            }

            public int outDegree(Object node)
            {
                return AbstractValueGraph.this.outDegree(node);
            }

            public volatile Iterable successors(Object obj)
            {
                return successors(obj);
            }

            public volatile Iterable predecessors(Object obj)
            {
                return predecessors(obj);
            }

            final AbstractValueGraph this$0;

            
            {
                this.this$0 = AbstractValueGraph.this;
                super();
            }
        }
;
    }

    public final boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ValueGraph))
        {
            return false;
        } else
        {
            ValueGraph other = (ValueGraph)obj;
            return isDirected() == other.isDirected() && nodes().equals(other.nodes()) && edgeValueMap(this).equals(edgeValueMap(other));
        }
    }

    public final int hashCode()
    {
        return edgeValueMap(this).hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("isDirected: ").append(isDirected()).append(", allowsSelfLoops: ").append(allowsSelfLoops()).append(", nodes: ").append(nodes()).append(", edges: ").append(edgeValueMap(this)).toString();
    }

    private static Map edgeValueMap(ValueGraph graph)
    {
        Function edgeToValueFn = new Function(graph) {

            public Object apply(EndpointPair edge)
            {
                return graph.edgeValueOrDefault(edge.nodeU(), edge.nodeV(), null);
            }

            public volatile Object apply(Object obj)
            {
                return apply((EndpointPair)obj);
            }

            final ValueGraph val$graph;

            
            {
                graph = valuegraph;
                super();
            }
        }
;
        return Maps.asMap(graph.edges(), edgeToValueFn);
    }

    public volatile boolean hasEdgeConnecting(EndpointPair endpointpair)
    {
        return super.hasEdgeConnecting(endpointpair);
    }

    public volatile boolean hasEdgeConnecting(Object obj, Object obj1)
    {
        return super.hasEdgeConnecting(obj, obj1);
    }

    public volatile int outDegree(Object obj)
    {
        return super.outDegree(obj);
    }

    public volatile int inDegree(Object obj)
    {
        return super.inDegree(obj);
    }

    public volatile int degree(Object obj)
    {
        return super.degree(obj);
    }

    public volatile Set incidentEdges(Object obj)
    {
        return super.incidentEdges(obj);
    }

    public volatile Set edges()
    {
        return super.edges();
    }
}
