// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IGarbageCollector.java

package soot.jimple.infoflow.solver.gcSolver;

import heros.solver.PathEdge;

public interface IGarbageCollector
{

    public abstract void notifyEdgeSchedule(PathEdge pathedge);

    public abstract void notifyTaskProcessed(PathEdge pathedge);

    public abstract void gc();

    public abstract int getGcedMethods();

    public abstract int getGcedEdges();

    public abstract void notifySolverTerminated();
}
