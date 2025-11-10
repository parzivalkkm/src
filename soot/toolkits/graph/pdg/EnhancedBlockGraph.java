// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnhancedBlockGraph.java

package soot.toolkits.graph.pdg;

import soot.Body;
import soot.toolkits.graph.BlockGraph;
import soot.util.PhaseDumper;

// Referenced classes of package soot.toolkits.graph.pdg:
//            EnhancedUnitGraph

public class EnhancedBlockGraph extends BlockGraph
{

    public EnhancedBlockGraph(Body body)
    {
        this(new EnhancedUnitGraph(body));
    }

    public EnhancedBlockGraph(EnhancedUnitGraph unitGraph)
    {
        super(unitGraph);
        PhaseDumper.v().dumpGraph(this, mBody);
    }
}
