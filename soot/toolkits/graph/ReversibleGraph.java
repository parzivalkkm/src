// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReversibleGraph.java

package soot.toolkits.graph;


// Referenced classes of package soot.toolkits.graph:
//            MutableDirectedGraph

public interface ReversibleGraph
    extends MutableDirectedGraph
{

    public abstract boolean isReversed();

    public abstract ReversibleGraph reverse();
}
