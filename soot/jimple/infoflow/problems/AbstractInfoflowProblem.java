// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractInfoflowProblem.java

package soot.jimple.infoflow.problems;

import heros.InterproceduralCFG;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.CaughtExceptionRef;
import soot.jimple.DefinitionStmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.cfg.FlowDroidEssentialMethodTag;
import soot.jimple.infoflow.collect.ConcurrentHashSet;
import soot.jimple.infoflow.collect.MyConcurrentHashMap;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.handlers.TaintPropagationHandler;
import soot.jimple.infoflow.nativeCallHandler.INativeCallHandler;
import soot.jimple.infoflow.solver.IInfoflowSolver;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.jimple.toolkits.ide.DefaultJimpleIFDSTabulationProblem;

public abstract class AbstractInfoflowProblem extends DefaultJimpleIFDSTabulationProblem
{

    public AbstractInfoflowProblem(InfoflowManager manager)
    {
        super(manager.getICFG());
        zeroValue = null;
        solver = null;
        taintPropagationHandler = null;
        activationUnitsToCallSites = new MyConcurrentHashMap();
        this.manager = manager;
    }

    public void setSolver(IInfoflowSolver solver)
    {
        this.solver = solver;
    }

    public void setZeroValue(Abstraction zeroValue)
    {
        this.zeroValue = zeroValue;
    }

    public boolean followReturnsPastSeeds()
    {
        return true;
    }

    public void setTaintWrapper(ITaintPropagationWrapper wrapper)
    {
        taintWrapper = wrapper;
    }

    public void setNativeCallHandler(INativeCallHandler handler)
    {
        ncHandler = handler;
    }

    protected boolean isInitialMethod(SootMethod sm)
    {
        for(Iterator iterator = initialSeeds.keySet().iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            if(interproceduralCFG().getMethodOf(u) == sm)
                return true;
        }

        return false;
    }

    public Map initialSeeds()
    {
        return initialSeeds;
    }

    public boolean autoAddZero()
    {
        return false;
    }

    protected boolean isCallSiteActivatingTaint(Unit callSite, Unit activationUnit)
    {
        if(!manager.getConfig().getFlowSensitiveAliasing())
            return false;
        if(activationUnit == null)
        {
            return false;
        } else
        {
            Set callSites = (Set)activationUnitsToCallSites.get(activationUnit);
            return callSites != null && callSites.contains(callSite);
        }
    }

    protected boolean registerActivationCallSite(Unit callSite, SootMethod callee, Abstraction activationAbs)
    {
        if(!manager.getConfig().getFlowSensitiveAliasing())
            return false;
        Unit activationUnit = activationAbs.getActivationUnit();
        if(activationUnit == null)
            return false;
        Set callSites = (Set)activationUnitsToCallSites.putIfAbsentElseGet(activationUnit, new ConcurrentHashSet());
        if(callSites.contains(callSite))
            return false;
        if(!activationAbs.isAbstractionActive() && !callee.getActiveBody().getUnits().contains(activationUnit))
        {
            boolean found = false;
            Iterator iterator = callSites.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit au = (Unit)iterator.next();
                if(!callee.getActiveBody().getUnits().contains(au))
                    continue;
                found = true;
                break;
            } while(true);
            if(!found)
                return false;
        }
        return callSites.add(callSite);
    }

    public void setActivationUnitsToCallSites(AbstractInfoflowProblem other)
    {
        activationUnitsToCallSites = other.activationUnitsToCallSites;
    }

    public IInfoflowCFG interproceduralCFG()
    {
        return (IInfoflowCFG)super.interproceduralCFG();
    }

    public void addInitialSeeds(Unit unit, Set seeds)
    {
        if(initialSeeds.containsKey(unit))
            ((Set)initialSeeds.get(unit)).addAll(seeds);
        else
            initialSeeds.put(unit, new HashSet(seeds));
    }

    public boolean hasInitialSeeds()
    {
        return !initialSeeds.isEmpty();
    }

    public Map getInitialSeeds()
    {
        return initialSeeds;
    }

    public void setTaintPropagationHandler(TaintPropagationHandler handler)
    {
        taintPropagationHandler = handler;
    }

    public Abstraction createZeroValue()
    {
        if(zeroValue == null)
            zeroValue = Abstraction.getZeroAbstraction(manager.getConfig().getFlowSensitiveAliasing());
        return zeroValue;
    }

    protected Abstraction getZeroValue()
    {
        return zeroValue;
    }

    protected boolean isExceptionHandler(Unit u)
    {
        if(u instanceof DefinitionStmt)
        {
            DefinitionStmt defStmt = (DefinitionStmt)u;
            return defStmt.getRightOp() instanceof CaughtExceptionRef;
        } else
        {
            return false;
        }
    }

    protected Set notifyOutFlowHandlers(Unit stmt, Abstraction d1, Abstraction incoming, Set outgoing, soot.jimple.infoflow.handlers.TaintPropagationHandler.FlowFunctionType functionType)
    {
        if(taintPropagationHandler != null && outgoing != null && !outgoing.isEmpty())
            outgoing = taintPropagationHandler.notifyFlowOut(stmt, d1, incoming, outgoing, manager, functionType);
        return outgoing;
    }

    public boolean computeValues()
    {
        return false;
    }

    public InfoflowManager getManager()
    {
        return manager;
    }

    protected boolean isExcluded(SootMethod sm)
    {
        if(sm.hasTag("fd_essential_method"))
            return false;
        if(manager.getConfig().getExcludeSootLibraryClasses())
        {
            SootClass declClass = sm.getDeclaringClass();
            if(declClass != null && declClass.isLibraryClass())
                return true;
        }
        if(manager.getConfig().getIgnoreFlowsInSystemPackages())
        {
            SootClass declClass = sm.getDeclaringClass();
            if(declClass != null && SystemClassHandler.v().isClassInSystemPackage(declClass.getName()))
                return true;
        }
        return false;
    }

    public volatile InterproceduralCFG interproceduralCFG()
    {
        return interproceduralCFG();
    }

    public volatile Object createZeroValue()
    {
        return createZeroValue();
    }

    protected final InfoflowManager manager;
    protected final Map initialSeeds = new HashMap();
    protected ITaintPropagationWrapper taintWrapper;
    protected INativeCallHandler ncHandler;
    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected Abstraction zeroValue;
    protected IInfoflowSolver solver;
    protected TaintPropagationHandler taintPropagationHandler;
    private MyConcurrentHashMap activationUnitsToCallSites;
}
