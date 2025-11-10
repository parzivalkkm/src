// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextSensitiveInfo.java

package soot.jimple.spark.ondemand.pautil;

import java.io.PrintWriter;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootMethod;
import soot.jimple.InvokeExpr;
import soot.jimple.spark.ondemand.genericutil.ArraySet;
import soot.jimple.spark.ondemand.genericutil.ArraySetMultiMap;
import soot.jimple.spark.pag.*;
import soot.toolkits.scalar.Pair;
import soot.util.ArrayNumberer;
import soot.util.HashMultiMap;

// Referenced classes of package soot.jimple.spark.ondemand.pautil:
//            AssignEdge, SootUtil

public class ContextSensitiveInfo
{

    public ContextSensitiveInfo(PAG pag)
    {
        Iterator iter = pag.getVarNodeNumberer().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            VarNode varNode = (VarNode)iter.next();
            if(varNode instanceof LocalVarNode)
            {
                LocalVarNode local = (LocalVarNode)varNode;
                SootMethod method = local.getMethod();
                if(!$assertionsDisabled && method == null)
                    throw new AssertionError(local);
                methodToNodes.put(method, local);
                if(SootUtil.isRetNode(local))
                    methodToOutPorts.put(method, local);
                if(SootUtil.isParamNode(local))
                    methodToInPorts.put(method, local);
            }
        } while(true);
        int callSiteNum = 0;
        Set assignSources = pag.simpleSources();
        Iterator iter = assignSources.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            VarNode assignSource = (VarNode)iter.next();
            if(!skipNode(assignSource))
            {
                boolean sourceGlobal = assignSource instanceof GlobalVarNode;
                soot.jimple.spark.pag.Node assignTargets[] = pag.simpleLookup(assignSource);
                int i = 0;
                while(i < assignTargets.length) 
                {
                    VarNode assignTarget = (VarNode)assignTargets[i];
                    if(!skipNode(assignTarget))
                    {
                        boolean isFinalizerNode = false;
                        if(assignTarget instanceof LocalVarNode)
                        {
                            LocalVarNode local = (LocalVarNode)assignTarget;
                            SootMethod method = local.getMethod();
                            if(method.toString().indexOf("finalize()") != -1 && SootUtil.isThisNode(local))
                                isFinalizerNode = true;
                        }
                        boolean targetGlobal = assignTarget instanceof GlobalVarNode;
                        AssignEdge assignEdge = new AssignEdge(assignSource, assignTarget);
                        if(isFinalizerNode)
                        {
                            assignEdge.setParamEdge();
                            Integer callSite = new Integer(callSiteNum++);
                            assignEdge.setCallSite(callSite);
                        }
                        addAssignEdge(assignEdge);
                        if(sourceGlobal)
                        {
                            if(!targetGlobal)
                            {
                                SootMethod method = ((LocalVarNode)assignTarget).getMethod();
                                if(!methodToInPorts.get(method).contains(assignTarget))
                                    methodToInPorts.put(method, assignSource);
                            }
                        } else
                        if(targetGlobal)
                        {
                            SootMethod method = ((LocalVarNode)assignSource).getMethod();
                            if(!methodToOutPorts.get(method).contains(assignSource))
                                methodToOutPorts.put(method, assignTarget);
                        }
                    }
                    i++;
                }
            }
        } while(true);
        HashMultiMap callAssigns = pag.callAssigns;
        PrintWriter callSiteWriter = null;
        for(Iterator iter = callAssigns.keySet().iterator(); iter.hasNext();)
        {
            InvokeExpr ie = (InvokeExpr)iter.next();
            Integer callSite = new Integer(callSiteNum++);
            callSiteToInvokedMethod.put(callSite, ie.getMethod());
            SootMethod invokingMethod = (SootMethod)pag.callToMethod.get(ie);
            callSiteToInvokingMethod.put(callSite, invokingMethod);
            if(pag.virtualCallsToReceivers.containsKey(ie))
            {
                LocalVarNode receiver = (LocalVarNode)pag.virtualCallsToReceivers.get(ie);
                if(!$assertionsDisabled && receiver == null)
                    throw new AssertionError();
                virtCallSiteToReceiver.put(callSite, receiver);
                receiverToVirtCallSites.put(receiver, callSite);
            }
            Set curEdges = callAssigns.get(ie);
            Iterator iterator = curEdges.iterator();
            while(iterator.hasNext()) 
            {
                Pair callAssign = (Pair)iterator.next();
                if(callAssign.getO1() instanceof VarNode)
                {
                    VarNode src = (VarNode)callAssign.getO1();
                    VarNode dst = (VarNode)callAssign.getO2();
                    if(!skipNode(src))
                    {
                        ArraySet edges = getAssignBarEdges(src);
                        AssignEdge edge = null;
                        for(int i = 0; i < edges.size() && edge == null; i++)
                        {
                            AssignEdge curEdge = (AssignEdge)edges.get(i);
                            if(curEdge.getDst() == dst)
                                edge = curEdge;
                        }

                        if(!$assertionsDisabled && edge == null)
                            throw new AssertionError((new StringBuilder()).append("no edge from ").append(src).append(" to ").append(dst).toString());
                        boolean edgeFromOtherCallSite = edge.isCallEdge();
                        if(edgeFromOtherCallSite)
                            edge = new AssignEdge(src, dst);
                        edge.setCallSite(callSite);
                        callSiteToEdges.put(callSite, edge);
                        if(SootUtil.isParamNode(dst))
                        {
                            edge.setParamEdge();
                            SootMethod invokedMethod = ((LocalVarNode)dst).getMethod();
                            callSiteToTargets.put(callSite, invokedMethod);
                            callSitesInvokingMethod.put(invokedMethod, callSite);
                            if(src instanceof LocalVarNode)
                                callSitesInMethod.put(((LocalVarNode)src).getMethod(), callSite);
                        } else
                        if(SootUtil.isRetNode(src))
                        {
                            edge.setReturnEdge();
                            SootMethod invokedMethod = ((LocalVarNode)src).getMethod();
                            callSiteToTargets.put(callSite, invokedMethod);
                            callSitesInvokingMethod.put(invokedMethod, callSite);
                            if(dst instanceof LocalVarNode)
                                callSitesInMethod.put(((LocalVarNode)dst).getMethod(), callSite);
                        } else
                        if(!$assertionsDisabled)
                            throw new AssertionError((new StringBuilder()).append("weird call edge ").append(callAssign).toString());
                        if(edgeFromOtherCallSite)
                            addAssignEdge(edge);
                    }
                }
            }
        }

        if(!$assertionsDisabled && !callEdgesReasonable())
            throw new AssertionError();
        else
            return;
    }

    private boolean callEdgesReasonable()
    {
        Set vars = contextSensitiveAssignEdges.keySet();
        Iterator iterator = vars.iterator();
        AssignEdge edge;
label0:
        do
            if(iterator.hasNext())
            {
                VarNode node = (VarNode)iterator.next();
                ArraySet assigns = contextSensitiveAssignEdges.get(node);
                Iterator iterator1 = assigns.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    edge = (AssignEdge)iterator1.next();
                } while(!edge.isCallEdge() || edge.getCallSite() != null);
                break;
            } else
            {
                return true;
            }
        while(true);
        logger.debug((new StringBuilder()).append("").append(edge).append(" is weird!!").toString());
        return false;
    }

    private String assignEdgesWellFormed(PAG pag)
    {
        Iterator iter = pag.getVarNodeNumberer().iterator();
        VarNode v;
        AssignEdge edge;
label0:
        do
            if(iter.hasNext())
            {
                v = (VarNode)iter.next();
                Set outgoingAssigns = getAssignBarEdges(v);
                for(Iterator iterator = outgoingAssigns.iterator(); iterator.hasNext();)
                {
                    AssignEdge edge = (AssignEdge)iterator.next();
                    if(edge.getSrc() != v)
                        return (new StringBuilder()).append(edge).append(" src should be ").append(v).toString();
                }

                Set incomingAssigns = getAssignEdges(v);
                Iterator iterator1 = incomingAssigns.iterator();
                do
                {
                    if(!iterator1.hasNext())
                        continue label0;
                    edge = (AssignEdge)iterator1.next();
                } while(edge.getDst() == v);
                break;
            } else
            {
                return null;
            }
        while(true);
        return (new StringBuilder()).append(edge).append(" dst should be ").append(v).toString();
    }

    private boolean skipNode(VarNode node)
    {
        return false;
    }

    private void addAssignEdge(AssignEdge assignEdge)
    {
        contextSensitiveAssignEdges.put(assignEdge.getSrc(), assignEdge);
        contextSensitiveAssignBarEdges.put(assignEdge.getDst(), assignEdge);
    }

    public ArraySet getAssignBarEdges(VarNode node)
    {
        return contextSensitiveAssignEdges.get(node);
    }

    public ArraySet getAssignEdges(VarNode node)
    {
        return contextSensitiveAssignBarEdges.get(node);
    }

    public Set methods()
    {
        return methodToNodes.keySet();
    }

    public ArraySet getNodesForMethod(SootMethod method)
    {
        return methodToNodes.get(method);
    }

    public ArraySet getInPortsForMethod(SootMethod method)
    {
        return methodToInPorts.get(method);
    }

    public ArraySet getOutPortsForMethod(SootMethod method)
    {
        return methodToOutPorts.get(method);
    }

    public ArraySet getCallSitesInMethod(SootMethod method)
    {
        return callSitesInMethod.get(method);
    }

    public Set getCallSitesInvokingMethod(SootMethod method)
    {
        return callSitesInvokingMethod.get(method);
    }

    public ArraySet getCallSiteEdges(Integer callSite)
    {
        return callSiteToEdges.get(callSite);
    }

    public ArraySet getCallSiteTargets(Integer callSite)
    {
        return callSiteToTargets.get(callSite);
    }

    public LocalVarNode getReceiverForVirtCallSite(Integer callSite)
    {
        LocalVarNode ret = (LocalVarNode)virtCallSiteToReceiver.get(callSite);
        if(!$assertionsDisabled && ret == null)
            throw new AssertionError();
        else
            return ret;
    }

    public Set getVirtCallSitesForReceiver(LocalVarNode receiver)
    {
        return receiverToVirtCallSites.get(receiver);
    }

    public SootMethod getInvokedMethod(Integer callSite)
    {
        return (SootMethod)callSiteToInvokedMethod.get(callSite);
    }

    public SootMethod getInvokingMethod(Integer callSite)
    {
        return (SootMethod)callSiteToInvokingMethod.get(callSite);
    }

    public boolean isVirtCall(Integer callSite)
    {
        return virtCallSiteToReceiver.containsKey(callSite);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/ondemand/pautil/ContextSensitiveInfo);
    private static final boolean SKIP_STRING_NODES = false;
    private static final boolean SKIP_EXCEPTION_NODES = false;
    private static final boolean SKIP_THREAD_GLOBALS = false;
    private static final boolean PRINT_CALL_SITE_INFO = false;
    private final ArraySetMultiMap contextSensitiveAssignEdges = new ArraySetMultiMap();
    private final ArraySetMultiMap contextSensitiveAssignBarEdges = new ArraySetMultiMap();
    private final ArraySetMultiMap methodToNodes = new ArraySetMultiMap();
    private final ArraySetMultiMap methodToOutPorts = new ArraySetMultiMap();
    private final ArraySetMultiMap methodToInPorts = new ArraySetMultiMap();
    private final ArraySetMultiMap callSitesInMethod = new ArraySetMultiMap();
    private final ArraySetMultiMap callSitesInvokingMethod = new ArraySetMultiMap();
    private final ArraySetMultiMap callSiteToTargets = new ArraySetMultiMap();
    private final ArraySetMultiMap callSiteToEdges = new ArraySetMultiMap();
    private final Map virtCallSiteToReceiver = new HashMap();
    private final Map callSiteToInvokedMethod = new HashMap();
    private final Map callSiteToInvokingMethod = new HashMap();
    private final ArraySetMultiMap receiverToVirtCallSites = new ArraySetMultiMap();
    static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/pautil/ContextSensitiveInfo.desiredAssertionStatus();

}
