// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractGarbageCollector.java

package soot.jimple.infoflow.solver.gcSolver;

import soot.jimple.toolkits.ide.icfg.BiDiInterproceduralCFG;
import soot.util.ConcurrentHashMultiMap;

// Referenced classes of package soot.jimple.infoflow.solver.gcSolver:
//            OnDemandReferenceProvider, IGarbageCollector, IGCReferenceProvider

public abstract class AbstractGarbageCollector
    implements IGarbageCollector
{

    public AbstractGarbageCollector(BiDiInterproceduralCFG icfg, ConcurrentHashMultiMap jumpFunctions, IGCReferenceProvider referenceProvider)
    {
        this.icfg = icfg;
        this.referenceProvider = referenceProvider;
        this.jumpFunctions = jumpFunctions;
        initialize();
    }

    public AbstractGarbageCollector(BiDiInterproceduralCFG icfg, ConcurrentHashMultiMap jumpFunctions)
    {
        this.icfg = icfg;
        referenceProvider = createReferenceProvider();
        this.jumpFunctions = jumpFunctions;
        initialize();
    }

    protected void initialize()
    {
    }

    protected IGCReferenceProvider createReferenceProvider()
    {
        return new OnDemandReferenceProvider(icfg);
    }

    protected final BiDiInterproceduralCFG icfg;
    protected final IGCReferenceProvider referenceProvider;
    protected final ConcurrentHashMultiMap jumpFunctions;
}
