// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AggressiveGarbageCollector.java

package soot.jimple.infoflow.solver.gcSolver;

import heros.solver.PathEdge;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;
import soot.util.ConcurrentHashMultiMap;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            AbstractGarbageCollector

public class AggressiveGarbageCollector extends AbstractGarbageCollector
{

    public AggressiveGarbageCollector(BiDiInterproceduralCFG icfg, ConcurrentHashMultiMap jumpFunctions)
    {
        super(icfg, jumpFunctions);
        methodThreshold = 0;
    }

    public void notifyEdgeSchedule(PathEdge pathedge)
    {
    }

    public void notifyTaskProcessed(PathEdge pathedge)
    {
    }

    public void gc()
    {
        Iterator it = jumpFunctions.iterator();
        for(; jumpFunctions.size() > methodThreshold; gcedMethods.incrementAndGet())
        {
            it.next();
            it.remove();
        }

    }

    public int getGcedMethods()
    {
        return gcedMethods.get();
    }

    public int getGcedEdges()
    {
        return 0;
    }

    public void setMethodThreshold(int threshold)
    {
        methodThreshold = threshold;
    }

    public void notifySolverTerminated()
    {
    }

    private final AtomicInteger gcedMethods = new AtomicInteger();
    private int methodThreshold;
}
