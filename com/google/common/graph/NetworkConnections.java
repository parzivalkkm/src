// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NetworkConnections.java

package com.google.common.graph;

import java.util.Set;

interface NetworkConnections
{

    public abstract Set adjacentNodes();

    public abstract Set predecessors();

    public abstract Set successors();

    public abstract Set incidentEdges();

    public abstract Set inEdges();

    public abstract Set outEdges();

    public abstract Set edgesConnecting(Object obj);

    public abstract Object adjacentNode(Object obj);

    public abstract Object removeInEdge(Object obj, boolean flag);

    public abstract Object removeOutEdge(Object obj);

    public abstract void addInEdge(Object obj, Object obj1, boolean flag);

    public abstract void addOutEdge(Object obj, Object obj1);
}
