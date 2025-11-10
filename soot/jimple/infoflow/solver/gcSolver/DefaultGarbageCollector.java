// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultGarbageCollector.java

package soot.jimple.infoflow.solver.gcSolver;

import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;
import soot.util.ConcurrentHashMultiMap;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            AbstractReferenceCountingGarbageCollector, IGCReferenceProvider

public class DefaultGarbageCollector extends AbstractReferenceCountingGarbageCollector
{

    public DefaultGarbageCollector(BiDiInterproceduralCFG icfg, ConcurrentHashMultiMap jumpFunctions)
    {
        super(icfg, jumpFunctions);
    }

    public DefaultGarbageCollector(BiDiInterproceduralCFG icfg, ConcurrentHashMultiMap jumpFunctions, IGCReferenceProvider referenceProvider)
    {
        super(icfg, jumpFunctions, referenceProvider);
    }

    public void gc()
    {
        gcImmediate();
    }

    public void notifySolverTerminated()
    {
    }
}
