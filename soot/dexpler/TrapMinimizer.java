// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrapMinimizer.java

package soot.dexpler;

import java.util.*;
import soot.*;
import soot.jimple.Jimple;
import soot.options.Options;
import soot.toolkits.exceptions.ThrowableSet;
import soot.toolkits.exceptions.TrapTransformer;
import soot.toolkits.graph.*;
import soot.util.Chain;

// Referenced classes of package soot.dexpler:
//            DalvikThrowAnalysis

public class TrapMinimizer extends TrapTransformer
{

    public TrapMinimizer(soot.Singletons.Global g)
    {
    }

    public static TrapMinimizer v()
    {
        return G.v().soot_dexpler_TrapMinimizer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(b.getTraps().size() == 0)
            return;
        ExceptionalUnitGraph eug = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b, DalvikThrowAnalysis.v(), Options.v().omit_excepting_unit_edges());
        Set unitsWithMonitor = getUnitsWithMonitor(eug);
        Map replaceTrapBy = new HashMap(b.getTraps().size());
        boolean updateTrap = false;
        Iterator iterator = b.getTraps().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap tr = (Trap)iterator.next();
            List newTraps = new ArrayList();
            Unit firstTrapStmt = tr.getBeginUnit();
            boolean goesToHandler = false;
            updateTrap = false;
            for(Unit u = tr.getBeginUnit(); u != tr.getEndUnit(); u = b.getUnits().getSuccOf(u))
            {
label0:
                {
                    if(goesToHandler)
                        goesToHandler = false;
                    else
                        firstTrapStmt = u;
                    if(tr.getException().getName().equals("java.lang.Throwable") && unitsWithMonitor.contains(u))
                        goesToHandler = true;
                    if(goesToHandler || !DalvikThrowAnalysis.v().mightThrow(u).catchableAs(tr.getException().getType()))
                        break label0;
                    Iterator iterator2 = eug.getExceptionDests(u).iterator();
                    soot.toolkits.graph.ExceptionalGraph.ExceptionDest ed;
                    do
                    {
                        if(!iterator2.hasNext())
                            break label0;
                        ed = (soot.toolkits.graph.ExceptionalGraph.ExceptionDest)iterator2.next();
                    } while(ed.getTrap() != tr);
                    goesToHandler = true;
                }
                if(!goesToHandler)
                {
                    updateTrap = true;
                    if(firstTrapStmt != u)
                    {
                        Trap t = Jimple.v().newTrap(tr.getException(), firstTrapStmt, u, tr.getHandlerUnit());
                        newTraps.add(t);
                    }
                    continue;
                }
                if(b.getUnits().getSuccOf(u) == tr.getEndUnit() && updateTrap)
                {
                    Trap t = Jimple.v().newTrap(tr.getException(), firstTrapStmt, tr.getEndUnit(), tr.getHandlerUnit());
                    newTraps.add(t);
                }
            }

            if(updateTrap)
                replaceTrapBy.put(tr, newTraps);
        } while(true);
        Trap k;
        for(Iterator iterator1 = replaceTrapBy.keySet().iterator(); iterator1.hasNext(); b.getTraps().remove(k))
        {
            k = (Trap)iterator1.next();
            b.getTraps().insertAfter((List)replaceTrapBy.get(k), k);
        }

    }
}
