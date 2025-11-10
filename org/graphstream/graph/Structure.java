// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Structure.java

package org.graphstream.graph;

import java.util.Collection;
import java.util.Iterator;

public interface Structure
{

    public abstract int getNodeCount();

    public abstract int getEdgeCount();

    public abstract Iterator getNodeIterator();

    public abstract Iterator getEdgeIterator();

    public abstract Iterable getEachNode();

    public abstract Iterable getEachEdge();

    public abstract Collection getNodeSet();

    public abstract Collection getEdgeSet();
}
