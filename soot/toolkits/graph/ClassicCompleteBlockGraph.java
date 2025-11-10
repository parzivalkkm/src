// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassicCompleteBlockGraph.java

package soot.toolkits.graph;

import java.util.*;
import soot.*;
import soot.util.PhaseDumper;

// Referenced classes of package soot.toolkits.graph:
//            BlockGraph, ClassicCompleteUnitGraph, Block

public class ClassicCompleteBlockGraph extends BlockGraph
{

    public ClassicCompleteBlockGraph(Body body)
    {
        super(new ClassicCompleteUnitGraph(body));
    }

    public ClassicCompleteBlockGraph(ClassicCompleteUnitGraph unitGraph)
    {
        super(unitGraph);
        Unit entryPoint = getBody().getUnits().getFirst();
        List newHeads = new ArrayList(1);
        Iterator iterator = getBlocks().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Block b = (Block)iterator.next();
            if(b.getHead() != entryPoint)
                continue;
            newHeads.add(b);
            break;
        } while(true);
        mHeads = Collections.unmodifiableList(newHeads);
        mTails = Collections.emptyList();
        PhaseDumper.v().dumpGraph(this, mBody);
    }
}
