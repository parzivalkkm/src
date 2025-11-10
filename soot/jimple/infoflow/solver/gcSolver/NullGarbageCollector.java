// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullGarbageCollector.java

package soot.jimple.infoflow.solver.gcSolver;

import heros.solver.PathEdge;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            IGarbageCollector

public class NullGarbageCollector
    implements IGarbageCollector
{

    public NullGarbageCollector()
    {
    }

    public void notifyEdgeSchedule(PathEdge pathedge)
    {
    }

    public void notifyTaskProcessed(PathEdge pathedge)
    {
    }

    public void gc()
    {
    }

    public int getGcedMethods()
    {
        return 0;
    }

    public int getGcedEdges()
    {
        return 0;
    }

    public void notifySolverTerminated()
    {
    }
}
