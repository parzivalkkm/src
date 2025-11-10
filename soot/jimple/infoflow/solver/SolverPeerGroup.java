// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SolverPeerGroup.java

package soot.jimple.infoflow.solver;

import java.util.HashSet;
import java.util.Set;

// Referenced classes of package soot.jimple.infoflow.solver:
//            IInfoflowSolver

public abstract class SolverPeerGroup
{

    public SolverPeerGroup()
    {
        solvers = new HashSet();
    }

    public void addSolver(IInfoflowSolver solver)
    {
        solvers.add(solver);
    }

    protected Set solvers;
}
