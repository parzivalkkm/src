// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompleteUnitGraph.java

package soot.toolkits.graph;

import soot.Body;
import soot.toolkits.exceptions.PedanticThrowAnalysis;

// Referenced classes of package soot.toolkits.graph:
//            ExceptionalUnitGraph

public class CompleteUnitGraph extends ExceptionalUnitGraph
{

    public CompleteUnitGraph(Body b)
    {
        super(b, PedanticThrowAnalysis.v(), false);
    }
}
