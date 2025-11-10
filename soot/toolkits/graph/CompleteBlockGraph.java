// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompleteBlockGraph.java

package soot.toolkits.graph;

import soot.Body;

// Referenced classes of package soot.toolkits.graph:
//            ExceptionalBlockGraph, CompleteUnitGraph

public class CompleteBlockGraph extends ExceptionalBlockGraph
{

    public CompleteBlockGraph(Body b)
    {
        super(new CompleteUnitGraph(b));
    }
}
