// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EndpointPair.java

package com.google.common.graph;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;

// Referenced classes of package com.google.common.graph:
//            Graph, Network, GraphConstants

public abstract class EndpointPair
    implements Iterable
{
    private static final class Unordered extends EndpointPair
    {

        public Object source()
        {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        public Object target()
        {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        public boolean isOrdered()
        {
            return false;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof EndpointPair))
                return false;
            EndpointPair other = (EndpointPair)obj;
            if(isOrdered() != other.isOrdered())
                return false;
            if(nodeU().equals(other.nodeU()))
                return nodeV().equals(other.nodeV());
            else
                return nodeU().equals(other.nodeV()) && nodeV().equals(other.nodeU());
        }

        public int hashCode()
        {
            return nodeU().hashCode() + nodeV().hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("[").append(nodeU()).append(", ").append(nodeV()).append("]").toString();
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private Unordered(Object nodeU, Object nodeV)
        {
            super(nodeU, nodeV, null);
        }

    }

    private static final class Ordered extends EndpointPair
    {

        public Object source()
        {
            return nodeU();
        }

        public Object target()
        {
            return nodeV();
        }

        public boolean isOrdered()
        {
            return true;
        }

        public boolean equals(Object obj)
        {
            if(obj == this)
                return true;
            if(!(obj instanceof EndpointPair))
                return false;
            EndpointPair other = (EndpointPair)obj;
            if(isOrdered() != other.isOrdered())
                return false;
            else
                return source().equals(other.source()) && target().equals(other.target());
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                source(), target()
            });
        }

        public String toString()
        {
            return (new StringBuilder()).append("<").append(source()).append(" -> ").append(target()).append(">").toString();
        }

        public volatile Iterator iterator()
        {
            return iterator();
        }

        private Ordered(Object source, Object target)
        {
            super(source, target, null);
        }

    }


    private EndpointPair(Object nodeU, Object nodeV)
    {
        this.nodeU = Preconditions.checkNotNull(nodeU);
        this.nodeV = Preconditions.checkNotNull(nodeV);
    }

    public static EndpointPair ordered(Object source, Object target)
    {
        return new Ordered(source, target);
    }

    public static EndpointPair unordered(Object nodeU, Object nodeV)
    {
        return new Unordered(nodeV, nodeU);
    }

    static EndpointPair of(Graph graph, Object nodeU, Object nodeV)
    {
        return graph.isDirected() ? ordered(nodeU, nodeV) : unordered(nodeU, nodeV);
    }

    static EndpointPair of(Network network, Object nodeU, Object nodeV)
    {
        return network.isDirected() ? ordered(nodeU, nodeV) : unordered(nodeU, nodeV);
    }

    public abstract Object source();

    public abstract Object target();

    public final Object nodeU()
    {
        return nodeU;
    }

    public final Object nodeV()
    {
        return nodeV;
    }

    public final Object adjacentNode(Object node)
    {
        if(node.equals(nodeU))
            return nodeV;
        if(node.equals(nodeV))
            return nodeU;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("EndpointPair ").append(this).append(" does not contain node ").append(node).toString());
    }

    public abstract boolean isOrdered();

    public final UnmodifiableIterator iterator()
    {
        return Iterators.forArray(new Object[] {
            nodeU, nodeV
        });
    }

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public volatile Iterator iterator()
    {
        return iterator();
    }


    private final Object nodeU;
    private final Object nodeV;
}
