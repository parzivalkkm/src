// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RemoveRedundantPushStores.java

package soot.jbco.bafTransformations;

import java.util.*;
import soot.*;
import soot.baf.PushInst;
import soot.baf.StoreInst;
import soot.jbco.IJbcoTransform;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.util.Chain;

public class RemoveRedundantPushStores extends BodyTransformer
    implements IJbcoTransform
{

    public RemoveRedundantPushStores()
    {
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    public void outputSummary()
    {
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        boolean changed = true;
        PatchingChain units = b.getUnits();
label0:
        do
        {
            if(changed)
            {
                changed = false;
                Unit prevprevprev = null;
                Unit prevprev = null;
                Unit prev = null;
                ExceptionalUnitGraph eug = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
                Iterator it = units.snapshotIterator();
                do
                {
                    if(!it.hasNext())
                        continue label0;
                    Unit u = (Unit)it.next();
                    if(prev != null && (prev instanceof PushInst) && (u instanceof StoreInst) && prevprev != null && (prevprev instanceof StoreInst) && prevprevprev != null && (prevprevprev instanceof PushInst))
                    {
                        soot.Local lprev = ((StoreInst)prevprev).getLocal();
                        soot.Local l = ((StoreInst)u).getLocal();
                        if(l == lprev && eug.getSuccsOf(prevprevprev).size() == 1 && eug.getSuccsOf(prevprev).size() == 1)
                        {
                            fixJumps(prevprevprev, prev, b.getTraps());
                            fixJumps(prevprev, u, b.getTraps());
                            units.remove(prevprevprev);
                            units.remove(prevprev);
                            changed = true;
                            continue label0;
                        }
                    }
                    prevprevprev = prevprev;
                    prevprev = prev;
                    prev = u;
                } while(true);
            }
            return;
        } while(true);
    }

    private void fixJumps(Unit from, Unit to, Chain t)
    {
        from.redirectJumpsToThisTo(to);
        Iterator iterator = t.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap trap = (Trap)iterator.next();
            if(trap.getBeginUnit() == from)
                trap.setBeginUnit(to);
            if(trap.getEndUnit() == from)
                trap.setEndUnit(to);
            if(trap.getHandlerUnit() == from)
                trap.setHandlerUnit(to);
        } while(true);
    }

    public static String dependancies[] = {
        "bb.jbco_rrps"
    };
    public static String name = "bb.jbco_rrps";

}
