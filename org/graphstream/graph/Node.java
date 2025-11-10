// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node.java

package org.graphstream.graph;

import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package org.graphstream.graph:
//            Element, Graph, Edge

public interface Node
    extends Element, Iterable
{

    public abstract Graph getGraph();

    public abstract int getDegree();

    public abstract int getOutDegree();

    public abstract int getInDegree();

    public abstract boolean hasEdgeToward(String s);

    public abstract boolean hasEdgeFrom(String s);

    public abstract boolean hasEdgeBetween(String s);

    public abstract Edge getEdgeToward(String s);

    public abstract Edge getEdgeFrom(String s);

    public abstract Edge getEdgeBetween(String s);

    public abstract Iterator getEdgeIterator();

    public abstract Iterator getEnteringEdgeIterator();

    public abstract Iterator getLeavingEdgeIterator();

    public abstract Iterator getNeighborNodeIterator();

    public abstract Edge getEdge(int i);

    public abstract Edge getEnteringEdge(int i);

    public abstract Edge getLeavingEdge(int i);

    public abstract Iterator getBreadthFirstIterator();

    public abstract Iterator getBreadthFirstIterator(boolean flag);

    public abstract Iterator getDepthFirstIterator();

    public abstract Iterator getDepthFirstIterator(boolean flag);

    public abstract Iterable getEachEdge();

    public abstract Iterable getEachLeavingEdge();

    public abstract Iterable getEachEnteringEdge();

    public abstract Collection getEdgeSet();

    public abstract Collection getLeavingEdgeSet();

    public abstract Collection getEnteringEdgeSet();

    public abstract String toString();

    public abstract boolean hasEdgeToward(Node node);

    public abstract boolean hasEdgeToward(int i)
        throws IndexOutOfBoundsException;

    public abstract boolean hasEdgeFrom(Node node);

    public abstract boolean hasEdgeFrom(int i)
        throws IndexOutOfBoundsException;

    public abstract boolean hasEdgeBetween(Node node);

    public abstract boolean hasEdgeBetween(int i)
        throws IndexOutOfBoundsException;

    public abstract Edge getEdgeToward(Node node);

    public abstract Edge getEdgeToward(int i)
        throws IndexOutOfBoundsException;

    public abstract Edge getEdgeFrom(Node node);

    public abstract Edge getEdgeFrom(int i)
        throws IndexOutOfBoundsException;

    public abstract Edge getEdgeBetween(Node node);

    public abstract Edge getEdgeBetween(int i)
        throws IndexOutOfBoundsException;
}
