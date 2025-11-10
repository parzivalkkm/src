// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BriefUnitGraph.java

package soot.toolkits.graph;

import java.util.HashMap;
import soot.*;
import soot.options.Options;
import soot.util.Chain;
import soot.util.PhaseDumper;

// Referenced classes of package soot.toolkits.graph:
//            UnitGraph

public class BriefUnitGraph extends UnitGraph
{

    public BriefUnitGraph(Body body)
    {
        super(body);
        int size = unitChain.size();
        if(Options.v().time())
            Timers.v().graphTimer.start();
        unitToSuccs = new HashMap(size * 2 + 1, 0.7F);
        unitToPreds = new HashMap(size * 2 + 1, 0.7F);
        buildUnexceptionalEdges(unitToSuccs, unitToPreds);
        buildHeadsAndTails();
        if(Options.v().time())
            Timers.v().graphTimer.end();
        PhaseDumper.v().dumpGraph(this, body);
    }
}
