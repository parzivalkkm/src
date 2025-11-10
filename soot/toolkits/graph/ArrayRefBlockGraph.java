// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayRefBlockGraph.java

package soot.toolkits.graph;

import java.util.Iterator;
import java.util.Set;
import soot.*;
import soot.baf.Inst;
import soot.jimple.Stmt;
import soot.util.PhaseDumper;

// Referenced classes of package soot.toolkits.graph:
//            BlockGraph, BriefUnitGraph, UnitGraph

public class ArrayRefBlockGraph extends BlockGraph
{

    public ArrayRefBlockGraph(Body body)
    {
        this(new BriefUnitGraph(body));
    }

    public ArrayRefBlockGraph(BriefUnitGraph unitGraph)
    {
        super(unitGraph);
        PhaseDumper.v().dumpGraph(this, mBody);
    }

    protected Set computeLeaders(UnitGraph unitGraph)
    {
        Body body = unitGraph.getBody();
        if(body != mBody)
            throw new RuntimeException("ArrayRefBlockGraph.computeLeaders() called with a UnitGraph that doesn't match its mBody.");
        Set leaders = super.computeLeaders(unitGraph);
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit unit = (Unit)iterator.next();
            if((unit instanceof Stmt) && ((Stmt)unit).containsArrayRef() || (unit instanceof Inst) && ((Inst)unit).containsArrayRef())
                leaders.add(unit);
        } while(true);
        return leaders;
    }
}
