// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MHGPostDominatorsFinder.java

package soot.toolkits.graph;


// Referenced classes of package soot.toolkits.graph:
//            MHGDominatorsFinder, InverseGraph, DirectedGraph

public class MHGPostDominatorsFinder extends MHGDominatorsFinder
{

    public MHGPostDominatorsFinder(DirectedGraph graph)
    {
        super(new InverseGraph(graph));
    }
}
