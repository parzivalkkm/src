// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeadCodeEliminator.java

package soot.jimple.infoflow.codeOptimization;

import java.util.*;
import soot.*;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.entryPointCreators.SimulatedCodeElementTag;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;
import soot.jimple.infoflow.util.SystemClassHandler;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.jimple.toolkits.scalar.*;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.infoflow.codeOptimization:
//            InterproceduralConstantValuePropagator, ICodeOptimizer

public class DeadCodeEliminator
    implements ICodeOptimizer
{

    public DeadCodeEliminator()
    {
    }

    public void initialize(InfoflowConfiguration config)
    {
        this.config = config;
    }

    public void run(InfoflowManager manager, Collection entryPoints, ISourceSinkManager sourcesSinks, ITaintPropagationWrapper taintWrapper)
    {
        QueueReader rdr = Scene.v().getReachableMethods().listener();
        do
        {
            if(!rdr.hasNext())
                break;
            MethodOrMethodContext sm = (MethodOrMethodContext)rdr.next();
            SootMethod method = sm.method();
            if(method != null && method.hasActiveBody() && method.getTag("SimulatedCodeElementTag") == null)
            {
                List callSites = getCallsInMethod(method);
                ConstantPropagatorAndFolder.v().transform(method.getActiveBody());
                DeadAssignmentEliminator.v().transform(method.getActiveBody());
                removeDeadCallgraphEdges(method, callSites);
            }
        } while(true);
        InterproceduralConstantValuePropagator ipcvp = new InterproceduralConstantValuePropagator(manager, entryPoints, sourcesSinks, taintWrapper);
        ipcvp.setRemoveSideEffectFreeMethods(config.getCodeEliminationMode() == soot.jimple.infoflow.InfoflowConfiguration.CodeEliminationMode.RemoveSideEffectFreeCode && config.getImplicitFlowMode() != soot.jimple.infoflow.InfoflowConfiguration.ImplicitFlowMode.AllImplicitFlows);
        ipcvp.setExcludeSystemClasses(config.getIgnoreFlowsInSystemPackages());
        ipcvp.transform();
        QueueReader rdr = Scene.v().getReachableMethods().listener();
        do
        {
            if(!rdr.hasNext())
                break;
            MethodOrMethodContext sm = (MethodOrMethodContext)rdr.next();
            SootMethod method = sm.method();
            if(method != null && method.hasActiveBody() && (!config.getIgnoreFlowsInSystemPackages() || !SystemClassHandler.v().isClassInSystemPackage(sm.method().getDeclaringClass().getName())))
            {
                ConditionalBranchFolder.v().transform(method.getActiveBody());
                List callSites = getCallsInMethod(method);
                UnreachableCodeEliminator.v().transform(method.getActiveBody());
                removeDeadCallgraphEdges(method, callSites);
            }
        } while(true);
    }

    static void removeDeadCallgraphEdges(SootMethod method, List oldCallSites)
    {
        List newCallSites = getCallsInMethod(method);
        if(oldCallSites != null)
        {
            Iterator iterator = oldCallSites.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Unit u = (Unit)iterator.next();
                if(newCallSites == null || !newCallSites.contains(u))
                    Scene.v().getCallGraph().removeAllEdgesOutOf(u);
            } while(true);
        }
    }

    static List getCallsInMethod(SootMethod method)
    {
        List callSites = null;
        Iterator iterator = method.getActiveBody().getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(((Stmt)u).containsInvokeExpr())
            {
                if(callSites == null)
                    callSites = new ArrayList();
                callSites.add(u);
            }
        } while(true);
        return callSites;
    }

    private InfoflowConfiguration config;
}
