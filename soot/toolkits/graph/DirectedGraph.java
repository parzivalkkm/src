// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DirectedGraph.java

package soot.toolkits.graph;

import java.util.Iterator;
import java.util.List;

public interface DirectedGraph
    extends Iterable
{

    public abstract List getHeads();

    public abstract List getTails();

    public abstract List getPredsOf(Object obj);

    public abstract List getSuccsOf(Object obj);

    public abstract int size();

    public abstract Iterator iterator();
}
