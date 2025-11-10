// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BriefBlockGraph.java

package soot.toolkits.graph;

import soot.Body;
import soot.util.PhaseDumper;

// Referenced classes of package soot.toolkits.graph:
//            BlockGraph, BriefUnitGraph

public class BriefBlockGraph extends BlockGraph
{

    public BriefBlockGraph(Body body)
    {
        this(new BriefUnitGraph(body));
    }

    public BriefBlockGraph(BriefUnitGraph unitGraph)
    {
        super(unitGraph);
        PhaseDumper.v().dumpGraph(this, mBody);
    }
}
