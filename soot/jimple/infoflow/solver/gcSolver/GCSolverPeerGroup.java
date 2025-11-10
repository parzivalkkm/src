// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GCSolverPeerGroup.java

package soot.jimple.infoflow.solver.gcSolver;

import soot.jimple.infoflow.solver.SolverPeerGroup;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            GarbageCollectorPeerGroup

public class GCSolverPeerGroup extends SolverPeerGroup
{

    public GCSolverPeerGroup()
    {
        gcPeerGroup = null;
    }

    public GarbageCollectorPeerGroup getGCPeerGroup()
    {
        if(gcPeerGroup == null)
            gcPeerGroup = new GarbageCollectorPeerGroup();
        return gcPeerGroup;
    }

    private GarbageCollectorPeerGroup gcPeerGroup;
}
