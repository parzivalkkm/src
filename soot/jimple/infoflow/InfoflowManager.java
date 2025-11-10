// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowManager.java

package soot.jimple.infoflow;

import soot.FastHierarchy;
import soot.jimple.infoflow.aliasing.Aliasing;
import soot.jimple.infoflow.data.AccessPathFactory;
import soot.jimple.infoflow.globalTaints.GlobalTaintManager;
import soot.jimple.infoflow.memory.IMemoryBoundedSolver;
import soot.jimple.infoflow.solver.IInfoflowSolver;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.util.TypeUtils;

// Referenced classes of package soot.jimple.infoflow:
//            InfoflowConfiguration

public class InfoflowManager
{

    protected InfoflowManager(InfoflowConfiguration config, IInfoflowSolver forwardSolver, IInfoflowCFG icfg, ISourceSinkManager sourceSinkManager, ITaintPropagationWrapper taintWrapper, FastHierarchy hierarchy, AccessPathFactory accessPathFactory, 
            GlobalTaintManager globalTaintManager)
    {
        this.config = config;
        this.forwardSolver = forwardSolver;
        this.icfg = icfg;
        this.sourceSinkManager = sourceSinkManager;
        this.taintWrapper = taintWrapper;
        this.hierarchy = hierarchy;
        this.accessPathFactory = accessPathFactory;
        this.globalTaintManager = globalTaintManager;
    }

    public InfoflowConfiguration getConfig()
    {
        return config;
    }

    public void setForwardSolver(IInfoflowSolver solver)
    {
        forwardSolver = solver;
    }

    public IInfoflowSolver getForwardSolver()
    {
        return forwardSolver;
    }

    public IInfoflowCFG getICFG()
    {
        return icfg;
    }

    public ISourceSinkManager getSourceSinkManager()
    {
        return sourceSinkManager;
    }

    public ITaintPropagationWrapper getTaintWrapper()
    {
        return taintWrapper;
    }

    public TypeUtils getTypeUtils()
    {
        return typeUtils;
    }

    public FastHierarchy getHierarchy()
    {
        return hierarchy;
    }

    public AccessPathFactory getAccessPathFactory()
    {
        return accessPathFactory;
    }

    public boolean isAnalysisAborted()
    {
        if(forwardSolver instanceof IMemoryBoundedSolver)
            return ((IMemoryBoundedSolver)forwardSolver).isKilled();
        else
            return false;
    }

    public void cleanup()
    {
        forwardSolver = null;
        aliasing = null;
    }

    public void setAliasing(Aliasing aliasing)
    {
        this.aliasing = aliasing;
    }

    public Aliasing getAliasing()
    {
        return aliasing;
    }

    public GlobalTaintManager getGlobalTaintManager()
    {
        return globalTaintManager;
    }

    private final InfoflowConfiguration config;
    private IInfoflowSolver forwardSolver;
    private final IInfoflowCFG icfg;
    private final ISourceSinkManager sourceSinkManager;
    private final ITaintPropagationWrapper taintWrapper;
    private final TypeUtils typeUtils = new TypeUtils(this);
    private final FastHierarchy hierarchy;
    private final AccessPathFactory accessPathFactory;
    private final GlobalTaintManager globalTaintManager;
    private Aliasing aliasing;
}
