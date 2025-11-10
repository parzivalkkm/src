// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GraphConnections.java

package com.google.common.graph;

import java.util.Set;

interface GraphConnections
{

    public abstract Set adjacentNodes();

    public abstract Set predecessors();

    public abstract Set successors();

    public abstract Object value(Object obj);

    public abstract void removePredecessor(Object obj);

    public abstract Object removeSuccessor(Object obj);

    public abstract void addPredecessor(Object obj, Object obj1);

    public abstract Object addSuccessor(Object obj, Object obj1);
}
