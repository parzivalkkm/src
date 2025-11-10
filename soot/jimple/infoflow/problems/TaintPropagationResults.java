// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaintPropagationResults.java

package soot.jimple.infoflow.problems;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import soot.SootClass;
import soot.SootMethod;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.collect.MyConcurrentHashMap;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AbstractionAtSink;
import soot.jimple.infoflow.solver.IInfoflowSolver;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.solver.memory.IMemoryManager;
import soot.jimple.infoflow.util.SystemClassHandler;

public class TaintPropagationResults
{
    public static interface OnTaintPropagationResultAdded
    {

        public abstract boolean onResultAvailable(AbstractionAtSink abstractionatsink);
    }


    TaintPropagationResults(InfoflowManager manager)
    {
        this.manager = manager;
    }

    public boolean addResult(AbstractionAtSink resultAbs)
    {
        if(manager.getConfig().getIgnoreFlowsInSystemPackages() && SystemClassHandler.v().isClassInSystemPackage(((SootMethod)manager.getICFG().getMethodOf(resultAbs.getSinkStmt())).getDeclaringClass().getName()))
            return true;
        Abstraction abs = resultAbs.getAbstraction();
        abs = abs.deriveNewAbstraction(abs.getAccessPath(), resultAbs.getSinkStmt());
        abs.setCorrespondingCallSite(resultAbs.getSinkStmt());
        IMemoryManager memoryManager = manager.getForwardSolver().getMemoryManager();
        if(memoryManager != null)
        {
            abs = (Abstraction)memoryManager.handleMemoryObject(abs);
            if(abs == null)
                return true;
        }
        resultAbs = new AbstractionAtSink(resultAbs.getSinkDefinition(), abs, resultAbs.getSinkStmt());
        Abstraction newAbs = (Abstraction)results.putIfAbsentElseGet(resultAbs, resultAbs.getAbstraction());
        if(newAbs != resultAbs.getAbstraction())
            newAbs.addNeighbor(resultAbs.getAbstraction());
        boolean continueAnalysis = true;
        Iterator iterator = resultAddedHandlers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            OnTaintPropagationResultAdded handler = (OnTaintPropagationResultAdded)iterator.next();
            if(!handler.onResultAvailable(resultAbs))
                continueAnalysis = false;
        } while(true);
        return continueAnalysis;
    }

    public boolean isEmpty()
    {
        return results.isEmpty();
    }

    public Set getResults()
    {
        return results.keySet();
    }

    public void addResultAvailableHandler(OnTaintPropagationResultAdded handler)
    {
        resultAddedHandlers.add(handler);
    }

    public int size()
    {
        return results != null ? results.size() : 0;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (results != null ? results.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        TaintPropagationResults other = (TaintPropagationResults)obj;
        if(results == null)
        {
            if(other.results != null)
                return false;
        } else
        if(!results.equals(other.results))
            return false;
        return true;
    }

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        if(results != null && !results.isEmpty())
        {
            for(Iterator iterator = results.keySet().iterator(); iterator.hasNext(); sb.append("\n"))
            {
                AbstractionAtSink aas = (AbstractionAtSink)iterator.next();
                sb.append("Abstraction: ");
                sb.append(aas.getAbstraction());
                sb.append(" at ");
                sb.append(aas.getSinkStmt());
            }

        }
        return sb.toString();
    }

    protected final InfoflowManager manager;
    protected final MyConcurrentHashMap results = new MyConcurrentHashMap();
    protected final Set resultAddedHandlers = new HashSet();
}
