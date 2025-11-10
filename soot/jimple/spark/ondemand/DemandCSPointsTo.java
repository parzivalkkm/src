// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DemandCSPointsTo.java

package soot.jimple.spark.ondemand;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.ondemand.genericutil.ArraySet;
import soot.jimple.spark.ondemand.genericutil.HashSetMultiMap;
import soot.jimple.spark.ondemand.genericutil.ImmutableStack;
import soot.jimple.spark.ondemand.genericutil.Predicate;
import soot.jimple.spark.ondemand.genericutil.Propagator;
import soot.jimple.spark.ondemand.genericutil.Stack;
import soot.jimple.spark.ondemand.pautil.AssignEdge;
import soot.jimple.spark.ondemand.pautil.ContextSensitiveInfo;
import soot.jimple.spark.ondemand.pautil.OTFMethodSCCManager;
import soot.jimple.spark.ondemand.pautil.SootUtil;
import soot.jimple.spark.ondemand.pautil.ValidMatches;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.*;
import soot.jimple.toolkits.callgraph.VirtualCalls;
import soot.toolkits.scalar.Pair;

// Referenced classes of package soot.jimple.spark.ondemand:
//            LazyContextSensitivePointsToSet, WrappedPointsToSet, AllocAndContextSet, TerminateEarlyException, 
//            AllocAndContext, DotPointerGraph, CallSiteException, HeuristicType, 
//            FieldCheckHeuristic

public final class DemandCSPointsTo
    implements PointsToAnalysis
{
    protected static final class VarContextAndUp extends VarAndContext
    {

        public boolean equals(Object o)
        {
            if(o != null && o.getClass() == soot/jimple/spark/ondemand/DemandCSPointsTo$VarContextAndUp)
            {
                VarContextAndUp other = (VarContextAndUp)o;
                return var.equals(other.var) && context.equals(other.context) && upContext.equals(other.upContext);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return var.hashCode() + context.hashCode() + upContext.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append(var).append(" ").append(context).append(" up ").append(upContext).toString();
        }

        final ImmutableStack upContext;

        public VarContextAndUp(VarNode var, ImmutableStack context, ImmutableStack upContext)
        {
            super(var, context);
            this.upContext = upContext;
        }
    }

    protected static class VarAndContext
    {

        public boolean equals(Object o)
        {
            if(o != null && o.getClass() == soot/jimple/spark/ondemand/DemandCSPointsTo$VarAndContext)
            {
                VarAndContext other = (VarAndContext)o;
                return var.equals(other.var) && context.equals(other.context);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return var.hashCode() + context.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append(var).append(" ").append(context).toString();
        }

        final ImmutableStack context;
        final VarNode var;
        static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/DemandCSPointsTo.desiredAssertionStatus();


        public VarAndContext(VarNode var, ImmutableStack context)
        {
            if(!$assertionsDisabled && var == null)
                throw new AssertionError();
            if(!$assertionsDisabled && context == null)
            {
                throw new AssertionError();
            } else
            {
                this.var = var;
                this.context = context;
                return;
            }
        }
    }

    protected static abstract class IncomingEdgeHandler
    {

        public abstract void handleAlloc(AllocNode allocnode, VarAndContext varandcontext);

        public abstract void handleMatchSrc(VarNode varnode, PointsToSetInternal pointstosetinternal, VarNode varnode1, VarNode varnode2, VarAndContext varandcontext, SparkField sparkfield, boolean flag);

        abstract Object getResult();

        abstract void handleAssignSrc(VarAndContext varandcontext, VarAndContext varandcontext1, AssignEdge assignedge);

        abstract boolean shouldHandleSrc(VarNode varnode);

        boolean terminate()
        {
            return false;
        }

        protected IncomingEdgeHandler()
        {
        }
    }

    protected static final class CallSiteToTargetsMap extends HashSetMultiMap
    {

        protected CallSiteToTargetsMap()
        {
        }
    }

    protected static final class CallSiteAndContext extends Pair
    {

        public CallSiteAndContext(Integer callSite, ImmutableStack callingContext)
        {
            super(callSite, callingContext);
        }
    }

    protected static final class CallingContextSet extends ArraySet
    {

        protected CallingContextSet()
        {
        }
    }

    protected static final class AllocAndContextCache extends HashMap
    {

        protected AllocAndContextCache()
        {
        }
    }


    public static DemandCSPointsTo makeDefault()
    {
        return makeWithBudget(0x124f8, 10, true);
    }

    public static DemandCSPointsTo makeWithBudget(int maxTraversal, int maxPasses, boolean lazy)
    {
        PAG pag = (PAG)Scene.v().getPointsToAnalysis();
        ContextSensitiveInfo csInfo = new ContextSensitiveInfo(pag);
        return new DemandCSPointsTo(csInfo, pag, maxTraversal, maxPasses, lazy);
    }

    public DemandCSPointsTo(ContextSensitiveInfo csInfo, PAG pag)
    {
        this(csInfo, pag, 0x124f8, 10, true);
    }

    public DemandCSPointsTo(ContextSensitiveInfo csInfo, PAG pag, int maxTraversal, int maxPasses, boolean lazy)
    {
        refineCallGraph = true;
        allocAndContextCache = new AllocAndContextCache();
        callGraphStack = new Stack();
        callSiteToResolvedTargets = new CallSiteToTargetsMap();
        callTargetsArgCache = new HashMap();
        contextForAllocsStack = new Stack();
        contextsForAllocsCache = new HashMap();
        nesting = 0;
        numPasses = 0;
        pointsTo = null;
        queriedCallSites = new HashSet();
        recursionDepth = -1;
        refiningCallSite = false;
        upContextCache = new HashMap();
        this.csInfo = csInfo;
        this.pag = pag;
        this.maxPasses = maxPasses;
        this.lazy = lazy;
        maxNodesPerPass = maxTraversal / maxPasses;
        heuristicType = HeuristicType.INCR;
        reachingObjectsCache = new HashMap();
        reachingObjectsCacheNoCGRefinement = new HashMap();
        useCache = true;
    }

    private void init()
    {
        fieldToStores = SootUtil.storesOnField(pag);
        fieldToLoads = SootUtil.loadsOnField(pag);
        vMatches = new ValidMatches(pag, fieldToStores);
    }

    public PointsToSet reachingObjects(Local l)
    {
        if(lazy)
            return new LazyContextSensitivePointsToSet(l, new WrappedPointsToSet((PointsToSetInternal)pag.reachingObjects(l)), this);
        else
            return doReachingObjects(l);
    }

    public PointsToSet doReachingObjects(Local l)
    {
        if(fieldToStores == null)
            init();
        Map cache;
        if(refineCallGraph)
            cache = reachingObjectsCache;
        else
            cache = reachingObjectsCacheNoCGRefinement;
        PointsToSet result = (PointsToSet)cache.get(l);
        if(result == null)
        {
            result = computeReachingObjects(l);
            if(useCache)
                cache.put(l, result);
        }
        if(!$assertionsDisabled && !consistentResult(l, result))
            throw new AssertionError();
        else
            return result;
    }

    private boolean consistentResult(Local l, PointsToSet result)
    {
        PointsToSet result2 = computeReachingObjects(l);
        if(!(result instanceof EqualsSupportingPointsToSet) || !(result2 instanceof EqualsSupportingPointsToSet))
        {
            return true;
        } else
        {
            EqualsSupportingPointsToSet eq1 = (EqualsSupportingPointsToSet)result;
            EqualsSupportingPointsToSet eq2 = (EqualsSupportingPointsToSet)result2;
            return (new PointsToSetEqualsWrapper(eq1)).equals(new PointsToSetEqualsWrapper(eq2));
        }
    }

    protected PointsToSet computeReachingObjects(Local l)
    {
        VarNode v = pag.findLocalVarNode(l);
        if(v == null)
            return EmptyPointsToSet.v();
        PointsToSet contextSensitiveResult = computeRefinedReachingObjects(v);
        if(contextSensitiveResult == null)
            return new WrappedPointsToSet(v.getP2Set());
        else
            return contextSensitiveResult;
    }

    protected PointsToSet computeRefinedReachingObjects(VarNode v)
    {
        fieldCheckHeuristic = HeuristicType.getHeuristic(heuristicType, pag.getTypeManager(), getMaxPasses());
        doPointsTo = true;
        numPasses = 0;
        PointsToSet contextSensitiveResult = null;
        do
        {
            numPasses++;
            if(numPasses > maxPasses)
                break;
            if(DEBUG)
            {
                logger.debug((new StringBuilder()).append("PASS ").append(numPasses).toString());
                logger.debug((new StringBuilder()).append("").append(fieldCheckHeuristic).toString());
            }
            clearState();
            pointsTo = new AllocAndContextSet();
            try
            {
                refineP2Set(new VarAndContext(v, EMPTY_CALLSTACK), null);
                contextSensitiveResult = pointsTo;
            }
            catch(TerminateEarlyException e)
            {
                logger.debug(e.getMessage(), e);
            }
        } while(fieldCheckHeuristic.runNewPass());
        return contextSensitiveResult;
    }

    protected boolean callEdgeInSCC(AssignEdge assignEdge)
    {
        boolean sameSCCAlready = false;
        if(!$assertionsDisabled && !assignEdge.isCallEdge())
            throw new AssertionError();
        if(!(assignEdge.getSrc() instanceof LocalVarNode) || !(assignEdge.getDst() instanceof LocalVarNode))
            return false;
        LocalVarNode src = (LocalVarNode)assignEdge.getSrc();
        LocalVarNode dst = (LocalVarNode)assignEdge.getDst();
        if(sccManager.inSameSCC(src.getMethod(), dst.getMethod()))
            sameSCCAlready = true;
        return sameSCCAlready;
    }

    protected CallingContextSet checkAllocAndContextCache(AllocAndContext allocAndContext, VarNode targetVar)
    {
        if(allocAndContextCache.containsKey(allocAndContext))
        {
            Map m = (Map)allocAndContextCache.get(allocAndContext);
            if(m.containsKey(targetVar))
                return (CallingContextSet)m.get(targetVar);
        } else
        {
            allocAndContextCache.put(allocAndContext, new HashMap());
        }
        return null;
    }

    protected PointsToSetInternal checkContextsForAllocsCache(VarAndContext varAndContext, AllocAndContextSet ret, PointsToSetInternal locs)
    {
        PointsToSetInternal retSet = null;
        if(contextsForAllocsCache.containsKey(varAndContext))
        {
            final PointsToSetInternal oldLocs = ((AllocAndContextSet)((Pair)contextsForAllocsCache.get(varAndContext)).getO2()).iterator();
            do
            {
                if(!oldLocs.hasNext())
                    break;
                AllocAndContext allocAndContext = (AllocAndContext)oldLocs.next();
                if(locs.contains(allocAndContext.alloc))
                    ret.add(allocAndContext);
            } while(true);
            oldLocs = (PointsToSetInternal)((Pair)contextsForAllocsCache.get(varAndContext)).getO1();
            final PointsToSetInternal tmpSet = HybridPointsToSet.getFactory().newSet(locs.getType(), pag);
            locs.forall(new P2SetVisitor() {

                public void visit(Node n)
                {
                    if(!oldLocs.contains(n))
                        tmpSet.add(n);
                }

                final PointsToSetInternal val$oldLocs;
                final PointsToSetInternal val$tmpSet;
                final DemandCSPointsTo this$0;

            
            {
                this.this$0 = DemandCSPointsTo.this;
                oldLocs = pointstosetinternal;
                tmpSet = pointstosetinternal1;
                super();
            }
            }
);
            retSet = tmpSet;
            oldLocs.addAll(tmpSet, null);
        } else
        {
            PointsToSetInternal storedSet = HybridPointsToSet.getFactory().newSet(locs.getType(), pag);
            storedSet.addAll(locs, null);
            contextsForAllocsCache.put(varAndContext, new Pair(storedSet, new AllocAndContextSet()));
            retSet = locs;
        }
        return retSet;
    }

    protected boolean checkP2Set(VarNode v, HeuristicType heuristic, Predicate p2setPred)
    {
        doPointsTo = true;
        fieldCheckHeuristic = HeuristicType.getHeuristic(heuristic, pag.getTypeManager(), getMaxPasses());
        numPasses = 0;
label0:
        do
        {
            do
            {
                numPasses++;
                if(numPasses > maxPasses)
                    return true;
                if(DEBUG)
                {
                    logger.debug((new StringBuilder()).append("PASS ").append(numPasses).toString());
                    logger.debug((new StringBuilder()).append("").append(fieldCheckHeuristic).toString());
                }
                clearState();
                pointsTo = new AllocAndContextSet();
                boolean success = false;
                try
                {
                    success = refineP2Set(new VarAndContext(v, EMPTY_CALLSTACK), null);
                }
                catch(TerminateEarlyException e)
                {
                    success = false;
                }
                if(!success)
                    continue label0;
            } while(!p2setPred.test(pointsTo));
            return false;
        } while(fieldCheckHeuristic.runNewPass());
        return true;
    }

    protected CallingContextSet checkUpContextCache(VarContextAndUp varContextAndUp, AllocAndContext allocAndContext)
    {
        if(upContextCache.containsKey(varContextAndUp))
        {
            Map allocAndContextMap = (Map)upContextCache.get(varContextAndUp);
            if(allocAndContextMap.containsKey(allocAndContext))
                return (CallingContextSet)allocAndContextMap.get(allocAndContext);
        } else
        {
            upContextCache.put(varContextAndUp, new HashMap());
        }
        return null;
    }

    protected void clearState()
    {
        allocAndContextCache.clear();
        callGraphStack.clear();
        callSiteToResolvedTargets.clear();
        queriedCallSites.clear();
        contextsForAllocsCache.clear();
        contextForAllocsStack.clear();
        upContextCache.clear();
        callTargetsArgCache.clear();
        sccManager = new OTFMethodSCCManager();
        numNodesTraversed = 0;
        nesting = 0;
        recursionDepth = -1;
    }

    protected Set computeFlowsTo(AllocNode alloc, HeuristicType heuristic)
    {
        fieldCheckHeuristic = HeuristicType.getHeuristic(heuristic, pag.getTypeManager(), getMaxPasses());
        numPasses = 0;
        Set smallest = null;
        do
        {
            numPasses++;
            if(numPasses > maxPasses)
                return smallest;
            if(DEBUG)
            {
                logger.debug((new StringBuilder()).append("PASS ").append(numPasses).toString());
                logger.debug((new StringBuilder()).append("").append(fieldCheckHeuristic).toString());
            }
            clearState();
            Set result = null;
            try
            {
                result = getFlowsToHelper(new AllocAndContext(alloc, EMPTY_CALLSTACK));
            }
            catch(TerminateEarlyException e)
            {
                logger.debug(e.getMessage(), e);
            }
            if(result != null && (smallest == null || result.size() < smallest.size()))
                smallest = result;
        } while(fieldCheckHeuristic.runNewPass());
        return smallest;
    }

    protected void debugPrint(String str)
    {
        if(nesting <= 15)
            logger.debug((new StringBuilder()).append(":").append(nesting).append(" ").append(str).toString());
    }

    protected void dumpPathForLoc(VarNode v, final AllocNode badLoc, String filePrefix)
    {
        final HashSet visited = new HashSet();
        final DotPointerGraph dotGraph = new DotPointerGraph();
        final class _cls1Helper
        {

            boolean handle(VarNode curNode)
            {
                if(!$assertionsDisabled && !curNode.getP2Set().contains(badLoc))
                    throw new AssertionError();
                visited.add(curNode);
                Node newEdges[] = pag.allocInvLookup(curNode);
                for(int i = 0; i < newEdges.length; i++)
                {
                    AllocNode alloc = (AllocNode)newEdges[i];
                    if(alloc.equals(badLoc))
                    {
                        dotGraph.addNew(alloc, curNode);
                        return true;
                    }
                }

                for(Iterator iterator = csInfo.getAssignEdges(curNode).iterator(); iterator.hasNext();)
                {
                    AssignEdge assignEdge = (AssignEdge)iterator.next();
                    VarNode other = assignEdge.getSrc();
                    if(other.getP2Set().contains(badLoc) && !visited.contains(other) && handle(other))
                    {
                        if(assignEdge.isCallEdge())
                            dotGraph.addCall(other, curNode, assignEdge.getCallSite());
                        else
                            dotGraph.addAssign(other, curNode);
                        return true;
                    }
                }

                Node loadEdges[] = pag.loadInvLookup(curNode);
                int i = 0;
                do
                {
                    if(i >= loadEdges.length)
                        break;
                    FieldRefNode frNode = (FieldRefNode)loadEdges[i];
                    SparkField field = frNode.getField();
                    VarNode base = frNode.getBase();
                    PointsToSetInternal baseP2Set = base.getP2Set();
                    for(Iterator iterator1 = fieldToStores.get(field).iterator(); iterator1.hasNext();)
                    {
                        Pair store = (Pair)iterator1.next();
                        if(((VarNode)store.getO2()).getP2Set().hasNonEmptyIntersection(baseP2Set))
                        {
                            VarNode matchSrc = (VarNode)store.getO1();
                            if(matchSrc.getP2Set().contains(badLoc) && !visited.contains(matchSrc) && handle(matchSrc))
                            {
                                dotGraph.addMatch(matchSrc, curNode);
                                return true;
                            }
                        }
                    }

                    i++;
                } while(true);
                return false;
            }

            static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/DemandCSPointsTo.desiredAssertionStatus();
            final AllocNode val$badLoc;
            final HashSet val$visited;
            final DotPointerGraph val$dotGraph;
            final DemandCSPointsTo this$0;


            _cls1Helper()
            {
                this.this$0 = DemandCSPointsTo.this;
                badLoc = allocnode;
                visited = hashset;
                dotGraph = dotpointergraph;
                super();
            }
        }

        _cls1Helper h = new _cls1Helper();
        h.handle(v);
        dotGraph.dump((new StringBuilder()).append("tmp/").append(filePrefix).append(v.getNumber()).append("_").append(badLoc.getNumber()).append(".dot").toString());
    }

    protected Collection filterAssigns(VarNode v, ImmutableStack callingContext, boolean forward, boolean refineVirtCalls)
    {
        Set assigns = forward ? ((Set) (csInfo.getAssignEdges(v))) : ((Set) (csInfo.getAssignBarEdges(v)));
        boolean exitNode = forward ? SootUtil.isParamNode(v) : SootUtil.isRetNode(v);
        boolean backward = !forward;
        Collection realAssigns;
        if(exitNode && !callingContext.isEmpty())
        {
            Integer topCallSite = (Integer)callingContext.peek();
            realAssigns = new ArrayList();
            Iterator iterator1 = assigns.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                AssignEdge assignEdge = (AssignEdge)iterator1.next();
                if(!$assertionsDisabled && (!forward || !assignEdge.isParamEdge()) && (!backward || !assignEdge.isReturnEdge()))
                    throw new AssertionError(assignEdge);
                Integer assignEdgeCallSite = assignEdge.getCallSite();
                if(!$assertionsDisabled && !csInfo.getCallSiteTargets(assignEdgeCallSite).contains(((LocalVarNode)v).getMethod()))
                    throw new AssertionError(assignEdge);
                if(topCallSite.equals(assignEdgeCallSite) || callEdgeInSCC(assignEdge))
                    realAssigns.add(assignEdge);
            } while(true);
        } else
        if(assigns.size() > 1)
        {
            realAssigns = new ArrayList();
            Iterator iterator = assigns.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AssignEdge assignEdge = (AssignEdge)iterator.next();
                boolean enteringCall = forward ? assignEdge.isReturnEdge() : assignEdge.isParamEdge();
                if(enteringCall)
                {
                    Integer callSite = assignEdge.getCallSite();
                    if(csInfo.isVirtCall(callSite) && refineVirtCalls)
                    {
                        Set targets = refineCallSite(assignEdge.getCallSite(), callingContext);
                        LocalVarNode nodeInTargetMethod = forward ? (LocalVarNode)assignEdge.getSrc() : (LocalVarNode)assignEdge.getDst();
                        if(targets.contains(nodeInTargetMethod.getMethod()))
                            realAssigns.add(assignEdge);
                    } else
                    {
                        realAssigns.add(assignEdge);
                    }
                } else
                {
                    realAssigns.add(assignEdge);
                }
            } while(true);
        } else
        {
            realAssigns = assigns;
        }
        return realAssigns;
    }

    protected AllocAndContextSet findContextsForAllocs(VarAndContext varAndContext, PointsToSetInternal locs)
    {
        final AllocAndContextSet ret;
        final PointsToSetInternal realLocs;
        if(contextForAllocsStack.contains(varAndContext))
        {
            int oldIndex = contextForAllocsStack.indexOf(varAndContext);
            if(oldIndex != contextForAllocsStack.size() - 1)
                if(recursionDepth == -1)
                {
                    recursionDepth = oldIndex + 1;
                    if(DEBUG)
                        debugPrint((new StringBuilder()).append("RECURSION depth = ").append(recursionDepth).toString());
                } else
                if(contextForAllocsStack.size() - oldIndex > 5)
                    throw new TerminateEarlyException();
        }
        contextForAllocsStack.push(varAndContext);
        ret = new AllocAndContextSet();
        realLocs = checkContextsForAllocsCache(varAndContext, ret, locs);
        if(realLocs.isEmpty())
        {
            if(DEBUG)
                debugPrint((new StringBuilder()).append("cached result ").append(ret).toString());
            contextForAllocsStack.pop();
            return ret;
        }
        nesting++;
        if(DEBUG)
            debugPrint((new StringBuilder()).append("finding alloc contexts for ").append(varAndContext).toString());
        AllocAndContextSet allocandcontextset;
        try
        {
            Set marked = new HashSet();
            Stack worklist = new Stack();
            final Propagator p = new Propagator(marked, worklist);
            p.prop(varAndContext);
            IncomingEdgeHandler edgeHandler = new IncomingEdgeHandler() {

                public void handleAlloc(AllocNode allocNode, VarAndContext origVarAndContext)
                {
                    if(realLocs.contains(allocNode))
                    {
                        if(DemandCSPointsTo.DEBUG)
                            debugPrint((new StringBuilder()).append("found alloc ").append(allocNode).toString());
                        ret.add(new AllocAndContext(allocNode, origVarAndContext.context));
                    }
                }

                public void handleMatchSrc(VarNode matchSrc, PointsToSetInternal intersection, VarNode loadBase, VarNode storeBase, VarAndContext origVarAndContext, SparkField field, boolean refine)
                {
                    if(DemandCSPointsTo.DEBUG)
                    {
                        debugPrint((new StringBuilder()).append("handling src ").append(matchSrc).toString());
                        debugPrint((new StringBuilder()).append("intersection ").append(intersection).toString());
                    }
                    if(!refine)
                    {
                        p.prop(new VarAndContext(matchSrc, DemandCSPointsTo.EMPTY_CALLSTACK));
                        return;
                    }
                    AllocAndContextSet allocContexts = findContextsForAllocs(new VarAndContext(loadBase, origVarAndContext.context), intersection);
                    if(DemandCSPointsTo.DEBUG)
                        debugPrint((new StringBuilder()).append("alloc contexts ").append(allocContexts).toString());
                    for(Iterator iterator = allocContexts.iterator(); iterator.hasNext();)
                    {
                        AllocAndContext allocAndContext = (AllocAndContext)iterator.next();
                        if(DemandCSPointsTo.DEBUG)
                            debugPrint((new StringBuilder()).append("alloc and context ").append(allocAndContext).toString());
                        CallingContextSet matchSrcContexts;
                        if(fieldCheckHeuristic.validFromBothEnds(field))
                            matchSrcContexts = findUpContextsForVar(allocAndContext, new VarContextAndUp(storeBase, DemandCSPointsTo.EMPTY_CALLSTACK, DemandCSPointsTo.EMPTY_CALLSTACK));
                        else
                            matchSrcContexts = findVarContextsFromAlloc(allocAndContext, storeBase);
                        Iterator iterator1 = matchSrcContexts.iterator();
                        while(iterator1.hasNext()) 
                        {
                            ImmutableStack matchSrcContext = (ImmutableStack)iterator1.next();
                            p.prop(new VarAndContext(matchSrc, matchSrcContext));
                        }
                    }

                }

                Object getResult()
                {
                    return ret;
                }

                void handleAssignSrc(VarAndContext newVarAndContext, VarAndContext origVarAndContext, AssignEdge assignEdge)
                {
                    p.prop(newVarAndContext);
                }

                boolean shouldHandleSrc(VarNode src)
                {
                    return realLocs.hasNonEmptyIntersection(src.getP2Set());
                }

                final PointsToSetInternal val$realLocs;
                final AllocAndContextSet val$ret;
                final Propagator val$p;
                final DemandCSPointsTo this$0;

            
            {
                this.this$0 = DemandCSPointsTo.this;
                realLocs = pointstosetinternal;
                ret = allocandcontextset;
                p = propagator;
                super();
            }
            }
;
            processIncomingEdges(edgeHandler, worklist);
            if(recursionDepth != -1)
            {
                if(contextForAllocsStack.size() > recursionDepth)
                {
                    if(DEBUG)
                    {
                        debugPrint((new StringBuilder()).append("REMOVING ").append(varAndContext).toString());
                        debugPrint(contextForAllocsStack.toString());
                    }
                    contextsForAllocsCache.remove(varAndContext);
                } else
                {
                    if(!$assertionsDisabled && contextForAllocsStack.size() != recursionDepth)
                        throw new AssertionError((new StringBuilder()).append(recursionDepth).append(" ").append(contextForAllocsStack).toString());
                    recursionDepth = -1;
                    if(contextsForAllocsCache.containsKey(varAndContext))
                    {
                        ((AllocAndContextSet)((Pair)contextsForAllocsCache.get(varAndContext)).getO2()).addAll(ret);
                    } else
                    {
                        PointsToSetInternal storedSet = HybridPointsToSet.getFactory().newSet(locs.getType(), pag);
                        storedSet.addAll(locs, null);
                        contextsForAllocsCache.put(varAndContext, new Pair(storedSet, ret));
                    }
                }
            } else
            if(contextsForAllocsCache.containsKey(varAndContext))
            {
                ((AllocAndContextSet)((Pair)contextsForAllocsCache.get(varAndContext)).getO2()).addAll(ret);
            } else
            {
                PointsToSetInternal storedSet = HybridPointsToSet.getFactory().newSet(locs.getType(), pag);
                storedSet.addAll(locs, null);
                contextsForAllocsCache.put(varAndContext, new Pair(storedSet, ret));
            }
            nesting--;
            allocandcontextset = ret;
        }
        catch(CallSiteException e)
        {
            contextsForAllocsCache.remove(varAndContext);
            throw e;
        }
        contextForAllocsStack.pop();
        return allocandcontextset;
        Exception exception;
        exception;
        contextForAllocsStack.pop();
        throw exception;
    }

    protected CallingContextSet findUpContextsForVar(AllocAndContext allocAndContext, VarContextAndUp varContextAndUp)
    {
        final AllocNode alloc = allocAndContext.alloc;
        final ImmutableStack allocContext = allocAndContext.context;
        CallingContextSet tmpSet = checkUpContextCache(varContextAndUp, allocAndContext);
        if(tmpSet != null)
            return tmpSet;
        final CallingContextSet ret = new CallingContextSet();
        ((Map)upContextCache.get(varContextAndUp)).put(allocAndContext, ret);
        nesting++;
        if(DEBUG)
            debugPrint((new StringBuilder()).append("finding up context for ").append(varContextAndUp).append(" to ").append(alloc).append(" ").append(allocContext).toString());
        try
        {
            Set marked = new HashSet();
            Stack worklist = new Stack();
            final Propagator p = new Propagator(marked, worklist);
            p.prop(varContextAndUp);
            class _cls1UpContextEdgeHandler extends IncomingEdgeHandler
            {

                public void handleAlloc(AllocNode allocNode, VarAndContext origVarAndContext)
                {
                    VarContextAndUp contextAndUp = (VarContextAndUp)origVarAndContext;
                    if(allocNode == alloc)
                        if(allocContext.topMatches(contextAndUp.context))
                        {
                            ImmutableStack reverse = contextAndUp.upContext.reverse();
                            ImmutableStack toAdd = allocContext.popAll(contextAndUp.context).pushAll(reverse);
                            if(DemandCSPointsTo.DEBUG)
                                debugPrint((new StringBuilder()).append("found up context ").append(toAdd).toString());
                            ret.add(toAdd);
                        } else
                        if(contextAndUp.context.topMatches(allocContext))
                        {
                            ImmutableStack toAdd = contextAndUp.upContext.reverse();
                            if(DemandCSPointsTo.DEBUG)
                                debugPrint((new StringBuilder()).append("found up context ").append(toAdd).toString());
                            ret.add(toAdd);
                        }
                }

                public void handleMatchSrc(VarNode matchSrc, PointsToSetInternal intersection, VarNode loadBase, VarNode storeBase, VarAndContext origVarAndContext, SparkField field, boolean refine)
                {
                    VarContextAndUp contextAndUp = (VarContextAndUp)origVarAndContext;
                    if(DemandCSPointsTo.DEBUG)
                        debugPrint((new StringBuilder()).append("CHECKING ").append(alloc).toString());
                    PointsToSetInternal tmp = HybridPointsToSet.getFactory().newSet(alloc.getType(), pag);
                    tmp.add(alloc);
                    AllocAndContextSet allocContexts = findContextsForAllocs(new VarAndContext(matchSrc, DemandCSPointsTo.EMPTY_CALLSTACK), tmp);
                    if(!refine)
                    {
                        if(!allocContexts.isEmpty())
                            ret.add(contextAndUp.upContext.reverse());
                    } else
                    if(!allocContexts.isEmpty())
                    {
                        for(Iterator iterator = allocContexts.iterator(); iterator.hasNext();)
                        {
                            AllocAndContext t = (AllocAndContext)iterator.next();
                            ImmutableStack discoveredAllocContext = t.context;
                            if(allocContext.topMatches(discoveredAllocContext))
                            {
                                ImmutableStack trueAllocContext = allocContext.popAll(discoveredAllocContext);
                                AllocAndContextSet allocAndContexts = findContextsForAllocs(new VarAndContext(storeBase, trueAllocContext), intersection);
                                Iterator iterator1 = allocAndContexts.iterator();
                                while(iterator1.hasNext()) 
                                {
                                    AllocAndContext allocAndContext = (AllocAndContext)iterator1.next();
                                    if(fieldCheckHeuristic.validFromBothEnds(field))
                                    {
                                        ret.addAll(findUpContextsForVar(allocAndContext, new VarContextAndUp(loadBase, contextAndUp.context, contextAndUp.upContext)));
                                    } else
                                    {
                                        CallingContextSet tmpContexts = findVarContextsFromAlloc(allocAndContext, loadBase);
                                        Iterator iterator2 = tmpContexts.iterator();
                                        while(iterator2.hasNext()) 
                                        {
                                            ImmutableStack tmpContext = (ImmutableStack)iterator2.next();
                                            if(tmpContext.topMatches(contextAndUp.context))
                                            {
                                                ImmutableStack reverse = contextAndUp.upContext.reverse();
                                                ImmutableStack toAdd = tmpContext.popAll(contextAndUp.context).pushAll(reverse);
                                                ret.add(toAdd);
                                            }
                                        }
                                    }
                                }
                            }
                        }

                    }
                }

                Object getResult()
                {
                    return ret;
                }

                void handleAssignSrc(VarAndContext newVarAndContext, VarAndContext origVarAndContext, AssignEdge assignEdge)
                {
                    VarContextAndUp contextAndUp = (VarContextAndUp)origVarAndContext;
                    ImmutableStack upContext = contextAndUp.upContext;
                    ImmutableStack newUpContext = upContext;
                    if(assignEdge.isParamEdge() && contextAndUp.context.isEmpty() && upContext.size() < ImmutableStack.getMaxSize())
                        newUpContext = pushWithRecursionCheck(upContext, assignEdge);
                    p.prop(new VarContextAndUp(newVarAndContext.var, newVarAndContext.context, newUpContext));
                }

                boolean shouldHandleSrc(VarNode src)
                {
                    if(src instanceof GlobalVarNode)
                        throw new TerminateEarlyException();
                    else
                        return src.getP2Set().contains(alloc);
                }

                final AllocNode val$alloc;
                final ImmutableStack val$allocContext;
                final CallingContextSet val$ret;
                final Propagator val$p;
                final DemandCSPointsTo this$0;

            _cls1UpContextEdgeHandler()
            {
                this.this$0 = DemandCSPointsTo.this;
                alloc = allocnode;
                allocContext = immutablestack;
                ret = callingcontextset;
                p = propagator;
                super();
            }
            }

            _cls1UpContextEdgeHandler edgeHandler = new _cls1UpContextEdgeHandler();
            processIncomingEdges(edgeHandler, worklist);
            nesting--;
            return ret;
        }
        catch(CallSiteException e)
        {
            upContextCache.remove(varContextAndUp);
            throw e;
        }
    }

    protected CallingContextSet findVarContextsFromAlloc(AllocAndContext allocAndContext, VarNode targetVar)
    {
        CallingContextSet tmpSet = checkAllocAndContextCache(allocAndContext, targetVar);
        if(tmpSet != null)
            return tmpSet;
        CallingContextSet ret = new CallingContextSet();
        ((Map)allocAndContextCache.get(allocAndContext)).put(targetVar, ret);
        try
        {
            HashSet marked = new HashSet();
            Stack worklist = new Stack();
            Propagator p = new Propagator(marked, worklist);
            AllocNode alloc = allocAndContext.alloc;
            ImmutableStack allocContext = allocAndContext.context;
            Node newBarNodes[] = pag.allocLookup(alloc);
            for(int i = 0; i < newBarNodes.length; i++)
            {
                VarNode v = (VarNode)newBarNodes[i];
                p.prop(new VarAndContext(v, allocContext));
            }

            while(!worklist.isEmpty()) 
            {
                incrementNodesTraversed();
                VarAndContext curVarAndContext = (VarAndContext)worklist.pop();
                if(DEBUG)
                    debugPrint((new StringBuilder()).append("looking at ").append(curVarAndContext).toString());
                VarNode curVar = curVarAndContext.var;
                ImmutableStack curContext = curVarAndContext.context;
                if(curVar == targetVar)
                    ret.add(curContext);
                Collection assignEdges = filterAssigns(curVar, curContext, false, true);
                Set matchTargets = assignEdges.iterator();
                do
                {
                    if(!matchTargets.hasNext())
                        break;
                    AssignEdge assignEdge = (AssignEdge)matchTargets.next();
                    VarNode dst = assignEdge.getDst();
                    ImmutableStack newContext = curContext;
                    if(assignEdge.isReturnEdge())
                    {
                        if(!curContext.isEmpty())
                            if(!callEdgeInSCC(assignEdge))
                            {
                                if(!$assertionsDisabled && !assignEdge.getCallSite().equals(curContext.peek()))
                                    throw new AssertionError((new StringBuilder()).append(assignEdge).append(" ").append(curContext).toString());
                                newContext = curContext.pop();
                            } else
                            {
                                newContext = popRecursiveCallSites(curContext);
                            }
                    } else
                    if(assignEdge.isParamEdge())
                    {
                        if(DEBUG)
                            debugPrint((new StringBuilder()).append("entering call site ").append(assignEdge.getCallSite()).toString());
                        newContext = pushWithRecursionCheck(curContext, assignEdge);
                    }
                    if(assignEdge.isReturnEdge() && curContext.isEmpty() && csInfo.isVirtCall(assignEdge.getCallSite()))
                    {
                        Set targets = refineCallSite(assignEdge.getCallSite(), newContext);
                        if(!targets.contains(((LocalVarNode)assignEdge.getDst()).getMethod()))
                            continue;
                    }
                    if(dst instanceof GlobalVarNode)
                        newContext = EMPTY_CALLSTACK;
                    p.prop(new VarAndContext(dst, newContext));
                } while(true);
                matchTargets = vMatches.vMatchLookup(curVar);
                Node pfTargets[] = pag.storeLookup(curVar);
                int i = 0;
                while(i < pfTargets.length) 
                {
                    FieldRefNode frNode = (FieldRefNode)pfTargets[i];
                    VarNode storeBase = frNode.getBase();
                    SparkField field = frNode.getField();
                    Iterator iterator = fieldToLoads.get(field).iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        Pair load = (Pair)iterator.next();
                        VarNode loadBase = (VarNode)load.getO2();
                        PointsToSetInternal loadBaseP2Set = loadBase.getP2Set();
                        PointsToSetInternal storeBaseP2Set = storeBase.getP2Set();
                        VarNode matchTgt = (VarNode)load.getO1();
                        if(matchTargets.contains(matchTgt))
                        {
                            if(DEBUG)
                                debugPrint((new StringBuilder()).append("match source ").append(matchTgt).toString());
                            PointsToSetInternal intersection = SootUtil.constructIntersection(storeBaseP2Set, loadBaseP2Set, pag);
                            boolean checkField = fieldCheckHeuristic.validateMatchesForField(field);
                            if(checkField)
                            {
                                AllocAndContextSet sharedAllocContexts = findContextsForAllocs(new VarAndContext(storeBase, curContext), intersection);
                                Iterator iterator1 = sharedAllocContexts.iterator();
                                while(iterator1.hasNext()) 
                                {
                                    AllocAndContext curAllocAndContext = (AllocAndContext)iterator1.next();
                                    CallingContextSet upContexts;
                                    if(fieldCheckHeuristic.validFromBothEnds(field))
                                        upContexts = findUpContextsForVar(curAllocAndContext, new VarContextAndUp(loadBase, EMPTY_CALLSTACK, EMPTY_CALLSTACK));
                                    else
                                        upContexts = findVarContextsFromAlloc(curAllocAndContext, loadBase);
                                    Iterator iterator2 = upContexts.iterator();
                                    while(iterator2.hasNext()) 
                                    {
                                        ImmutableStack upContext = (ImmutableStack)iterator2.next();
                                        p.prop(new VarAndContext(matchTgt, upContext));
                                    }
                                }
                            } else
                            {
                                p.prop(new VarAndContext(matchTgt, EMPTY_CALLSTACK));
                            }
                        }
                    } while(true);
                    i++;
                }
            }
            return ret;
        }
        catch(CallSiteException e)
        {
            allocAndContextCache.remove(allocAndContext);
            throw e;
        }
    }

    protected Set getCallTargets(PointsToSetInternal p2Set, SootMethod callee, Type receiverType, Set possibleTargets)
    {
        List args = Arrays.asList(new Object[] {
            p2Set, callee, receiverType, possibleTargets
        });
        if(callTargetsArgCache.containsKey(args))
            return (Set)callTargetsArgCache.get(args);
        Set types = p2Set.possibleTypes();
        Set ret = new HashSet();
        Type type;
        for(Iterator iterator = types.iterator(); iterator.hasNext(); ret.addAll(getCallTargetsForType(type, callee, receiverType, possibleTargets)))
            type = (Type)iterator.next();

        callTargetsArgCache.put(args, ret);
        return ret;
    }

    protected Set getCallTargetsForType(Type type, SootMethod callee, Type receiverType, Set possibleTargets)
    {
        if(!pag.getTypeManager().castNeverFails(type, receiverType))
            return Collections.emptySet();
        if(type instanceof AnySubType)
        {
            AnySubType any = (AnySubType)type;
            RefType refType = any.getBase();
            if(pag.getTypeManager().getFastHierarchy().canStoreType(receiverType, refType) || pag.getTypeManager().getFastHierarchy().canStoreType(refType, receiverType))
                return possibleTargets;
            else
                return Collections.emptySet();
        }
        if(type instanceof ArrayType)
            type = Scene.v().getSootClass(Scene.v().getObjectType().toString()).getType();
        RefType refType = (RefType)type;
        SootMethod targetMethod = null;
        targetMethod = VirtualCalls.v().resolveNonSpecial(refType, callee.makeRef());
        return Collections.singleton(targetMethod);
    }

    protected Set getFlowsToHelper(AllocAndContext allocAndContext)
    {
        Set ret = new ArraySet();
        try
        {
            HashSet marked = new HashSet();
            Stack worklist = new Stack();
            Propagator p = new Propagator(marked, worklist);
            AllocNode alloc = allocAndContext.alloc;
            ImmutableStack allocContext = allocAndContext.context;
            Node newBarNodes[] = pag.allocLookup(alloc);
            for(int i = 0; i < newBarNodes.length; i++)
            {
                VarNode v = (VarNode)newBarNodes[i];
                ret.add(v);
                p.prop(new VarAndContext(v, allocContext));
            }

            while(!worklist.isEmpty()) 
            {
                incrementNodesTraversed();
                VarAndContext curVarAndContext = (VarAndContext)worklist.pop();
                if(DEBUG)
                    debugPrint((new StringBuilder()).append("looking at ").append(curVarAndContext).toString());
                VarNode curVar = curVarAndContext.var;
                ImmutableStack curContext = curVarAndContext.context;
                ret.add(curVar);
                Collection assignEdges = filterAssigns(curVar, curContext, false, true);
                Set matchTargets = assignEdges.iterator();
                do
                {
                    if(!matchTargets.hasNext())
                        break;
                    AssignEdge assignEdge = (AssignEdge)matchTargets.next();
                    VarNode dst = assignEdge.getDst();
                    ImmutableStack newContext = curContext;
                    if(assignEdge.isReturnEdge())
                    {
                        if(!curContext.isEmpty())
                            if(!callEdgeInSCC(assignEdge))
                            {
                                if(!$assertionsDisabled && !assignEdge.getCallSite().equals(curContext.peek()))
                                    throw new AssertionError((new StringBuilder()).append(assignEdge).append(" ").append(curContext).toString());
                                newContext = curContext.pop();
                            } else
                            {
                                newContext = popRecursiveCallSites(curContext);
                            }
                    } else
                    if(assignEdge.isParamEdge())
                    {
                        if(DEBUG)
                            debugPrint((new StringBuilder()).append("entering call site ").append(assignEdge.getCallSite()).toString());
                        newContext = pushWithRecursionCheck(curContext, assignEdge);
                    }
                    if(assignEdge.isReturnEdge() && curContext.isEmpty() && csInfo.isVirtCall(assignEdge.getCallSite()))
                    {
                        Set targets = refineCallSite(assignEdge.getCallSite(), newContext);
                        if(!targets.contains(((LocalVarNode)assignEdge.getDst()).getMethod()))
                            continue;
                    }
                    if(dst instanceof GlobalVarNode)
                        newContext = EMPTY_CALLSTACK;
                    p.prop(new VarAndContext(dst, newContext));
                } while(true);
                matchTargets = vMatches.vMatchLookup(curVar);
                Node pfTargets[] = pag.storeLookup(curVar);
                int i = 0;
                while(i < pfTargets.length) 
                {
                    FieldRefNode frNode = (FieldRefNode)pfTargets[i];
                    VarNode storeBase = frNode.getBase();
                    SparkField field = frNode.getField();
                    Iterator iterator = fieldToLoads.get(field).iterator();
                    do
                    {
                        if(!iterator.hasNext())
                            break;
                        Pair load = (Pair)iterator.next();
                        VarNode loadBase = (VarNode)load.getO2();
                        PointsToSetInternal loadBaseP2Set = loadBase.getP2Set();
                        PointsToSetInternal storeBaseP2Set = storeBase.getP2Set();
                        VarNode matchTgt = (VarNode)load.getO1();
                        if(matchTargets.contains(matchTgt))
                        {
                            if(DEBUG)
                                debugPrint((new StringBuilder()).append("match source ").append(matchTgt).toString());
                            PointsToSetInternal intersection = SootUtil.constructIntersection(storeBaseP2Set, loadBaseP2Set, pag);
                            boolean checkField = fieldCheckHeuristic.validateMatchesForField(field);
                            if(checkField)
                            {
                                AllocAndContextSet sharedAllocContexts = findContextsForAllocs(new VarAndContext(storeBase, curContext), intersection);
                                Iterator iterator1 = sharedAllocContexts.iterator();
                                while(iterator1.hasNext()) 
                                {
                                    AllocAndContext curAllocAndContext = (AllocAndContext)iterator1.next();
                                    CallingContextSet upContexts;
                                    if(fieldCheckHeuristic.validFromBothEnds(field))
                                        upContexts = findUpContextsForVar(curAllocAndContext, new VarContextAndUp(loadBase, EMPTY_CALLSTACK, EMPTY_CALLSTACK));
                                    else
                                        upContexts = findVarContextsFromAlloc(curAllocAndContext, loadBase);
                                    Iterator iterator2 = upContexts.iterator();
                                    while(iterator2.hasNext()) 
                                    {
                                        ImmutableStack upContext = (ImmutableStack)iterator2.next();
                                        p.prop(new VarAndContext(matchTgt, upContext));
                                    }
                                }
                            } else
                            {
                                p.prop(new VarAndContext(matchTgt, EMPTY_CALLSTACK));
                            }
                        }
                    } while(true);
                    i++;
                }
            }
            return ret;
        }
        catch(CallSiteException e)
        {
            allocAndContextCache.remove(allocAndContext);
            throw e;
        }
    }

    protected int getMaxPasses()
    {
        return maxPasses;
    }

    protected void incrementNodesTraversed()
    {
        numNodesTraversed++;
        if(numNodesTraversed > maxNodesPerPass)
            throw new TerminateEarlyException();
        else
            return;
    }

    protected boolean isRecursive(ImmutableStack context, AssignEdge assignEdge)
    {
        boolean sameSCCAlready = callEdgeInSCC(assignEdge);
        if(sameSCCAlready)
            return true;
        Integer callSite = assignEdge.getCallSite();
        if(context.contains(callSite))
        {
            Set toBeCollapsed = new ArraySet();
            int callSiteInd;
            for(callSiteInd = 0; callSiteInd < context.size() && !((Integer)context.get(callSiteInd)).equals(callSite); callSiteInd++);
            for(; callSiteInd < context.size(); callSiteInd++)
                toBeCollapsed.add(csInfo.getInvokingMethod((Integer)context.get(callSiteInd)));

            sccManager.makeSameSCC(toBeCollapsed);
            return true;
        } else
        {
            return false;
        }
    }

    protected boolean isRecursiveCallSite(Integer callSite)
    {
        SootMethod invokingMethod = csInfo.getInvokingMethod(callSite);
        SootMethod invokedMethod = csInfo.getInvokedMethod(callSite);
        return sccManager.inSameSCC(invokingMethod, invokedMethod);
    }

    protected Set nodesPropagatedThrough(VarNode source, PointsToSetInternal allocs)
    {
        Set marked = new HashSet();
        Stack worklist = new Stack();
        Propagator p = new Propagator(marked, worklist);
        p.prop(source);
        while(!worklist.isEmpty()) 
        {
            VarNode curNode = (VarNode)worklist.pop();
            Node assignSources[] = pag.simpleInvLookup(curNode);
            for(int i = 0; i < assignSources.length; i++)
            {
                VarNode assignSrc = (VarNode)assignSources[i];
                if(assignSrc.getP2Set().hasNonEmptyIntersection(allocs))
                    p.prop(assignSrc);
            }

            Set matchSources = vMatches.vMatchInvLookup(curNode);
            Iterator iterator = matchSources.iterator();
            while(iterator.hasNext()) 
            {
                VarNode matchSrc = (VarNode)iterator.next();
                if(matchSrc.getP2Set().hasNonEmptyIntersection(allocs))
                    p.prop(matchSrc);
            }
        }
        return marked;
    }

    protected ImmutableStack popRecursiveCallSites(ImmutableStack context)
    {
        ImmutableStack ret;
        for(ret = context; !ret.isEmpty() && isRecursiveCallSite((Integer)ret.peek()); ret = ret.pop());
        return ret;
    }

    protected void processIncomingEdges(IncomingEdgeHandler h, Stack worklist)
    {
        while(!worklist.isEmpty()) 
        {
            incrementNodesTraversed();
            VarAndContext varAndContext = (VarAndContext)worklist.pop();
            if(DEBUG)
                debugPrint((new StringBuilder()).append("looking at ").append(varAndContext).toString());
            VarNode v = varAndContext.var;
            ImmutableStack callingContext = varAndContext.context;
            Node newEdges[] = pag.allocInvLookup(v);
            for(int i = 0; i < newEdges.length; i++)
            {
                AllocNode allocNode = (AllocNode)newEdges[i];
                h.handleAlloc(allocNode, varAndContext);
                if(h.terminate())
                    return;
            }

            Collection assigns = filterAssigns(v, callingContext, true, true);
            Set matchSources = assigns.iterator();
            do
            {
                if(!matchSources.hasNext())
                    break;
                AssignEdge assignEdge = (AssignEdge)matchSources.next();
                VarNode src = assignEdge.getSrc();
                if(!h.shouldHandleSrc(src))
                    continue;
                ImmutableStack newContext = callingContext;
                if(assignEdge.isParamEdge())
                {
                    if(!callingContext.isEmpty())
                        if(!callEdgeInSCC(assignEdge))
                        {
                            if(!$assertionsDisabled && !assignEdge.getCallSite().equals(callingContext.peek()))
                                throw new AssertionError((new StringBuilder()).append(assignEdge).append(" ").append(callingContext).toString());
                            newContext = callingContext.pop();
                        } else
                        {
                            newContext = popRecursiveCallSites(callingContext);
                        }
                } else
                if(assignEdge.isReturnEdge())
                {
                    if(DEBUG)
                        debugPrint((new StringBuilder()).append("entering call site ").append(assignEdge.getCallSite()).toString());
                    newContext = pushWithRecursionCheck(callingContext, assignEdge);
                }
                if(assignEdge.isParamEdge())
                {
                    Integer callSite = assignEdge.getCallSite();
                    if(csInfo.isVirtCall(callSite) && !weirdCall(callSite))
                    {
                        Set targets = refineCallSite(callSite, newContext);
                        if(DEBUG)
                            debugPrint(targets.toString());
                        SootMethod targetMethod = ((LocalVarNode)assignEdge.getDst()).getMethod();
                        if(!targets.contains(targetMethod))
                        {
                            if(DEBUG)
                                debugPrint("skipping call because of call graph");
                            continue;
                        }
                    }
                }
                if(src instanceof GlobalVarNode)
                    newContext = EMPTY_CALLSTACK;
                h.handleAssignSrc(new VarAndContext(src, newContext), varAndContext, assignEdge);
                if(h.terminate())
                    return;
            } while(true);
            matchSources = vMatches.vMatchInvLookup(v);
            Node loads[] = pag.loadInvLookup(v);
            int i = 0;
            while(i < loads.length) 
            {
                FieldRefNode frNode = (FieldRefNode)loads[i];
                VarNode loadBase = frNode.getBase();
                SparkField field = frNode.getField();
                for(Iterator iterator = fieldToStores.get(field).iterator(); iterator.hasNext();)
                {
                    Pair store = (Pair)iterator.next();
                    VarNode storeBase = (VarNode)store.getO2();
                    PointsToSetInternal storeBaseP2Set = storeBase.getP2Set();
                    PointsToSetInternal loadBaseP2Set = loadBase.getP2Set();
                    VarNode matchSrc = (VarNode)store.getO1();
                    if(matchSources.contains(matchSrc) && h.shouldHandleSrc(matchSrc))
                    {
                        if(DEBUG)
                            debugPrint((new StringBuilder()).append("match source ").append(matchSrc).toString());
                        PointsToSetInternal intersection = SootUtil.constructIntersection(storeBaseP2Set, loadBaseP2Set, pag);
                        boolean checkGetfield = fieldCheckHeuristic.validateMatchesForField(field);
                        h.handleMatchSrc(matchSrc, intersection, loadBase, storeBase, varAndContext, field, checkGetfield);
                        if(h.terminate())
                            return;
                    }
                }

                i++;
            }
        }
    }

    protected ImmutableStack pushWithRecursionCheck(ImmutableStack context, AssignEdge assignEdge)
    {
        boolean foundRecursion = callEdgeInSCC(assignEdge);
        if(!foundRecursion)
        {
            Integer callSite = assignEdge.getCallSite();
            if(context.contains(callSite))
            {
                foundRecursion = true;
                if(DEBUG)
                    debugPrint("RECURSION!!!");
                throw new TerminateEarlyException();
            }
        }
        if(foundRecursion)
        {
            ImmutableStack popped = popRecursiveCallSites(context);
            if(DEBUG)
                debugPrint((new StringBuilder()).append("popped stack ").append(popped).toString());
            return popped;
        } else
        {
            return context.push(assignEdge.getCallSite());
        }
    }

    protected boolean refineAlias(VarNode v1, VarNode v2, PointsToSetInternal intersection, HeuristicType heuristic)
    {
        return refineAliasInternal(v1, v2, intersection, heuristic) || refineAliasInternal(v2, v1, intersection, heuristic);
    }

    protected boolean refineAliasInternal(VarNode v1, VarNode v2, PointsToSetInternal intersection, HeuristicType heuristic)
    {
        fieldCheckHeuristic = HeuristicType.getHeuristic(heuristic, pag.getTypeManager(), getMaxPasses());
        numPasses = 0;
        do
        {
            numPasses++;
            if(numPasses > maxPasses)
                return false;
            if(DEBUG)
            {
                logger.debug((new StringBuilder()).append("PASS ").append(numPasses).toString());
                logger.debug((new StringBuilder()).append("").append(fieldCheckHeuristic).toString());
            }
            clearState();
            boolean success = false;
            try
            {
                AllocAndContextSet allocAndContexts = findContextsForAllocs(new VarAndContext(v1, EMPTY_CALLSTACK), intersection);
                boolean emptyIntersection = true;
                Iterator iterator = allocAndContexts.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    AllocAndContext allocAndContext = (AllocAndContext)iterator.next();
                    CallingContextSet upContexts = findUpContextsForVar(allocAndContext, new VarContextAndUp(v2, EMPTY_CALLSTACK, EMPTY_CALLSTACK));
                    if(upContexts.isEmpty())
                        continue;
                    emptyIntersection = false;
                    break;
                } while(true);
                success = emptyIntersection;
            }
            catch(TerminateEarlyException e)
            {
                success = false;
            }
            if(success)
            {
                logger.debug((new StringBuilder()).append("took ").append(numPasses).append(" passes").toString());
                return true;
            }
        } while(fieldCheckHeuristic.runNewPass());
        return false;
    }

    protected Set refineCallSite(Integer callSite, ImmutableStack origContext)
    {
        final class _cls2Helper
        {

            void prop(VarAndContext varAndContext)
            {
                if(marked.add(varAndContext))
                    worklist.push(varAndContext);
            }

            final HashSet val$marked;
            final Stack val$worklist;
            final DemandCSPointsTo this$0;

            _cls2Helper()
            {
                this.this$0 = DemandCSPointsTo.this;
                marked = hashset;
                worklist = stack;
                super();
            }
        }

        CallSiteAndContext callSiteAndContext;
        VarNode receiver;
        Type receiverType;
        SootMethod invokedMethod;
        Set allTargets;
        final Stack worklist;
        _cls2Helper h;
        callSiteAndContext = new CallSiteAndContext(callSite, origContext);
        if(queriedCallSites.contains(callSiteAndContext))
            return callSiteToResolvedTargets.get(callSiteAndContext);
        if(callGraphStack.contains(callSiteAndContext))
            return Collections.emptySet();
        callGraphStack.push(callSiteAndContext);
        receiver = csInfo.getReceiverForVirtCallSite(callSite);
        receiverType = receiver.getType();
        invokedMethod = csInfo.getInvokedMethod(callSite);
        allTargets = csInfo.getCallSiteTargets(callSite);
        if(!refineCallGraph)
        {
            callGraphStack.pop();
            return allTargets;
        }
        if(DEBUG_VIRT)
            debugPrint((new StringBuilder()).append("refining call to ").append(invokedMethod).append(" on ").append(receiver).append(" ").append(origContext).toString());
        final HashSet marked = new HashSet();
        worklist = new Stack();
        h = new _cls2Helper();
        h.prop(new VarAndContext(receiver, origContext));
_L6:
        ImmutableStack curContext;
        Set matchSources;
        boolean oneMatch;
        Node loads[];
        int i;
        if(worklist.isEmpty())
            break MISSING_BLOCK_LABEL_1076;
        incrementNodesTraversed();
        VarAndContext curVarAndContext = (VarAndContext)worklist.pop();
        if(DEBUG_VIRT)
            debugPrint((new StringBuilder()).append("virt looking at ").append(curVarAndContext).toString());
        VarNode curVar = curVarAndContext.var;
        curContext = curVarAndContext.context;
        Node newNodes[] = pag.allocInvLookup(curVar);
        for(int i = 0; i < newNodes.length; i++)
        {
            AllocNode allocNode = (AllocNode)newNodes[i];
            SootMethod method;
            for(Iterator iterator = getCallTargetsForType(allocNode.getType(), invokedMethod, receiverType, allTargets).iterator(); iterator.hasNext(); callSiteToResolvedTargets.put(callSiteAndContext, method))
                method = (SootMethod)iterator.next();

        }

        Collection assigns = filterAssigns(curVar, curContext, true, true);
        matchSources = assigns.iterator();
        do
        {
            if(!matchSources.hasNext())
                break;
            AssignEdge assignEdge = (AssignEdge)matchSources.next();
            VarNode src = assignEdge.getSrc();
            ImmutableStack newContext = curContext;
            if(assignEdge.isParamEdge())
            {
                if(!curContext.isEmpty())
                {
                    if(!callEdgeInSCC(assignEdge))
                    {
                        if(!$assertionsDisabled && !assignEdge.getCallSite().equals(curContext.peek()))
                            throw new AssertionError();
                        newContext = curContext.pop();
                    } else
                    {
                        newContext = popRecursiveCallSites(curContext);
                    }
                } else
                {
                    callSiteToResolvedTargets.putAll(callSiteAndContext, allTargets);
                    continue;
                }
            } else
            if(assignEdge.isReturnEdge())
                newContext = pushWithRecursionCheck(curContext, assignEdge);
            else
            if(src instanceof GlobalVarNode)
                newContext = EMPTY_CALLSTACK;
            h.prop(new VarAndContext(src, newContext));
        } while(true);
        matchSources = vMatches.vMatchInvLookup(curVar);
        oneMatch = matchSources.size() == 1;
        loads = pag.loadInvLookup(curVar);
        i = 0;
_L4:
        VarNode loadBase;
        SparkField field;
        Iterator iterator1;
        if(i >= loads.length)
            break; /* Loop/switch isn't completed */
        FieldRefNode frNode = (FieldRefNode)loads[i];
        loadBase = frNode.getBase();
        field = frNode.getField();
        iterator1 = fieldToStores.get(field).iterator();
_L2:
        VarNode storeBase;
        VarNode matchSrc;
        PointsToSetInternal intersection;
        AllocAndContextSet allocContexts;
        boolean oldRefining;
        int oldNesting;
        if(!iterator1.hasNext())
            break; /* Loop/switch isn't completed */
        Pair store = (Pair)iterator1.next();
        storeBase = (VarNode)store.getO2();
        PointsToSetInternal storeBaseP2Set = storeBase.getP2Set();
        PointsToSetInternal loadBaseP2Set = loadBase.getP2Set();
        matchSrc = (VarNode)store.getO1();
        if(!matchSources.contains(matchSrc))
            continue; /* Loop/switch isn't completed */
        boolean skipMatch = false;
        if(oneMatch)
        {
            PointsToSetInternal matchSrcPTo = matchSrc.getP2Set();
            Set matchSrcCallTargets = getCallTargets(matchSrcPTo, invokedMethod, receiverType, allTargets);
            if(matchSrcCallTargets.size() <= 1)
            {
                skipMatch = true;
                SootMethod method;
                for(Iterator iterator2 = matchSrcCallTargets.iterator(); iterator2.hasNext(); callSiteToResolvedTargets.put(callSiteAndContext, method))
                    method = (SootMethod)iterator2.next();

            }
        }
        if(skipMatch)
            continue; /* Loop/switch isn't completed */
        intersection = SootUtil.constructIntersection(storeBaseP2Set, loadBaseP2Set, pag);
        allocContexts = null;
        oldRefining = refiningCallSite;
        oldNesting = nesting;
        refiningCallSite = true;
        allocContexts = findContextsForAllocs(new VarAndContext(loadBase, curContext), intersection);
        refiningCallSite = oldRefining;
        nesting = oldNesting;
        break MISSING_BLOCK_LABEL_930;
        CallSiteException e;
        e;
        callSiteToResolvedTargets.putAll(callSiteAndContext, allTargets);
        refiningCallSite = oldRefining;
        nesting = oldNesting;
        continue; /* Loop/switch isn't completed */
        Exception exception;
        exception;
        refiningCallSite = oldRefining;
        nesting = oldNesting;
        throw exception;
        Iterator iterator3 = allocContexts.iterator();
        while(iterator3.hasNext()) 
        {
            AllocAndContext allocAndContext = (AllocAndContext)iterator3.next();
            CallingContextSet matchSrcContexts;
            if(fieldCheckHeuristic.validFromBothEnds(field))
                matchSrcContexts = findUpContextsForVar(allocAndContext, new VarContextAndUp(storeBase, EMPTY_CALLSTACK, EMPTY_CALLSTACK));
            else
                matchSrcContexts = findVarContextsFromAlloc(allocAndContext, storeBase);
            Iterator iterator4 = matchSrcContexts.iterator();
            while(iterator4.hasNext()) 
            {
                ImmutableStack matchSrcContext = (ImmutableStack)iterator4.next();
                VarAndContext newVarAndContext = new VarAndContext(matchSrc, matchSrcContext);
                h.prop(newVarAndContext);
            }
        }
        if(true) goto _L2; else goto _L1
_L1:
        i++;
        if(true) goto _L4; else goto _L3
_L3:
        if(true) goto _L6; else goto _L5
_L5:
        if(DEBUG_VIRT)
            debugPrint((new StringBuilder()).append("call of ").append(invokedMethod).append(" on ").append(receiver).append(" ").append(origContext).append(" goes to ").append(callSiteToResolvedTargets.get(callSiteAndContext)).toString());
        callGraphStack.pop();
        queriedCallSites.add(callSiteAndContext);
        return callSiteToResolvedTargets.get(callSiteAndContext);
    }

    protected boolean refineP2Set(VarAndContext varAndContext, final PointsToSetInternal badLocs)
    {
        nesting++;
        if(DEBUG)
            debugPrint((new StringBuilder()).append("refining ").append(varAndContext).toString());
        Set marked = new HashSet();
        Stack worklist = new Stack();
        final Propagator p = new Propagator(marked, worklist);
        p.prop(varAndContext);
        IncomingEdgeHandler edgeHandler = new IncomingEdgeHandler() {

            public void handleAlloc(AllocNode allocNode, VarAndContext origVarAndContext)
            {
                if(doPointsTo && pointsTo != null)
                    pointsTo.add(new AllocAndContext(allocNode, origVarAndContext.context));
                else
                if(badLocs.contains(allocNode))
                    success = false;
            }

            public void handleMatchSrc(VarNode matchSrc, PointsToSetInternal intersection, VarNode loadBase, VarNode storeBase, VarAndContext origVarAndContext, SparkField field, boolean refine)
            {
                AllocAndContextSet allocContexts = findContextsForAllocs(new VarAndContext(loadBase, origVarAndContext.context), intersection);
                for(Iterator iterator = allocContexts.iterator(); iterator.hasNext();)
                {
                    AllocAndContext allocAndContext = (AllocAndContext)iterator.next();
                    if(DemandCSPointsTo.DEBUG)
                        debugPrint((new StringBuilder()).append("alloc and context ").append(allocAndContext).toString());
                    CallingContextSet matchSrcContexts;
                    if(fieldCheckHeuristic.validFromBothEnds(field))
                        matchSrcContexts = findUpContextsForVar(allocAndContext, new VarContextAndUp(storeBase, DemandCSPointsTo.EMPTY_CALLSTACK, DemandCSPointsTo.EMPTY_CALLSTACK));
                    else
                        matchSrcContexts = findVarContextsFromAlloc(allocAndContext, storeBase);
                    Iterator iterator1 = matchSrcContexts.iterator();
                    while(iterator1.hasNext()) 
                    {
                        ImmutableStack matchSrcContext = (ImmutableStack)iterator1.next();
                        if(DemandCSPointsTo.DEBUG)
                            debugPrint((new StringBuilder()).append("match source context ").append(matchSrcContext).toString());
                        VarAndContext newVarAndContext = new VarAndContext(matchSrc, matchSrcContext);
                        p.prop(newVarAndContext);
                    }
                }

            }

            Object getResult()
            {
                return Boolean.valueOf(success);
            }

            void handleAssignSrc(VarAndContext newVarAndContext, VarAndContext origVarAndContext, AssignEdge assignEdge)
            {
                p.prop(newVarAndContext);
            }

            boolean shouldHandleSrc(VarNode src)
            {
                if(doPointsTo)
                    return true;
                else
                    return src.getP2Set().hasNonEmptyIntersection(badLocs);
            }

            boolean terminate()
            {
                return !success;
            }

            boolean success;
            final PointsToSetInternal val$badLocs;
            final Propagator val$p;
            final DemandCSPointsTo this$0;

            
            {
                this.this$0 = DemandCSPointsTo.this;
                badLocs = pointstosetinternal;
                p = propagator;
                super();
                success = true;
            }
        }
;
        processIncomingEdges(edgeHandler, worklist);
        nesting--;
        return ((Boolean)edgeHandler.getResult()).booleanValue();
    }

    protected boolean refineP2Set(VarNode v, PointsToSetInternal badLocs, HeuristicType heuristic)
    {
        doPointsTo = false;
        fieldCheckHeuristic = HeuristicType.getHeuristic(heuristic, pag.getTypeManager(), getMaxPasses());
        numPasses = 0;
        do
        {
            numPasses++;
            if(numPasses > maxPasses)
                return false;
            if(DEBUG)
            {
                logger.debug((new StringBuilder()).append("PASS ").append(numPasses).toString());
                logger.debug((new StringBuilder()).append("").append(fieldCheckHeuristic).toString());
            }
            clearState();
            boolean success = false;
            try
            {
                success = refineP2Set(new VarAndContext(v, EMPTY_CALLSTACK), badLocs);
            }
            catch(TerminateEarlyException e)
            {
                success = false;
            }
            if(success)
                return true;
        } while(fieldCheckHeuristic.runNewPass());
        return false;
    }

    protected boolean weirdCall(Integer callSite)
    {
        SootMethod invokedMethod = csInfo.getInvokedMethod(callSite);
        return SootUtil.isThreadStartMethod(invokedMethod) || SootUtil.isNewInstanceMethod(invokedMethod);
    }

    public PointsToSet reachingObjects(Context c, Local l)
    {
        throw new UnsupportedOperationException();
    }

    public PointsToSet reachingObjects(Context c, Local l, SootField f)
    {
        throw new UnsupportedOperationException();
    }

    public PointsToSet reachingObjects(Local l, SootField f)
    {
        throw new UnsupportedOperationException();
    }

    public PointsToSet reachingObjects(PointsToSet s, SootField f)
    {
        throw new UnsupportedOperationException();
    }

    public PointsToSet reachingObjects(SootField f)
    {
        throw new UnsupportedOperationException();
    }

    public PointsToSet reachingObjectsOfArrayElement(PointsToSet s)
    {
        throw new UnsupportedOperationException();
    }

    public PAG getPAG()
    {
        return pag;
    }

    public boolean usesCache()
    {
        return useCache;
    }

    public void enableCache()
    {
        useCache = true;
    }

    public void disableCache()
    {
        useCache = false;
    }

    public void clearCache()
    {
        reachingObjectsCache.clear();
        reachingObjectsCacheNoCGRefinement.clear();
    }

    public boolean isRefineCallGraph()
    {
        return refineCallGraph;
    }

    public void setRefineCallGraph(boolean refineCallGraph)
    {
        this.refineCallGraph = refineCallGraph;
    }

    public HeuristicType getHeuristicType()
    {
        return heuristicType;
    }

    public void setHeuristicType(HeuristicType heuristicType)
    {
        this.heuristicType = heuristicType;
        clearCache();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/ondemand/DemandCSPointsTo);
    public static boolean DEBUG;
    protected static final int DEBUG_NESTING = 15;
    protected static final int DEBUG_PASS = -1;
    protected static final boolean DEBUG_VIRT;
    protected static final int DEFAULT_MAX_PASSES = 10;
    protected static final int DEFAULT_MAX_TRAVERSAL = 0x124f8;
    protected static final boolean DEFAULT_LAZY = true;
    private boolean refineCallGraph;
    protected static final ImmutableStack EMPTY_CALLSTACK = ImmutableStack.emptyStack();
    protected final AllocAndContextCache allocAndContextCache;
    protected Stack callGraphStack;
    protected final CallSiteToTargetsMap callSiteToResolvedTargets;
    protected HashMap callTargetsArgCache;
    protected final Stack contextForAllocsStack;
    protected Map contextsForAllocsCache;
    protected final ContextSensitiveInfo csInfo;
    protected boolean doPointsTo;
    protected FieldCheckHeuristic fieldCheckHeuristic;
    protected HeuristicType heuristicType;
    protected soot.jimple.spark.ondemand.pautil.SootUtil.FieldToEdgesMap fieldToLoads;
    protected soot.jimple.spark.ondemand.pautil.SootUtil.FieldToEdgesMap fieldToStores;
    protected final int maxNodesPerPass;
    protected final int maxPasses;
    protected int nesting;
    protected int numNodesTraversed;
    protected int numPasses;
    protected final PAG pag;
    protected AllocAndContextSet pointsTo;
    protected final Set queriedCallSites;
    protected int recursionDepth;
    protected boolean refiningCallSite;
    protected OTFMethodSCCManager sccManager;
    protected Map upContextCache;
    protected ValidMatches vMatches;
    protected Map reachingObjectsCache;
    protected Map reachingObjectsCacheNoCGRefinement;
    protected boolean useCache;
    private final boolean lazy;
    static final boolean $assertionsDisabled = !soot/jimple/spark/ondemand/DemandCSPointsTo.desiredAssertionStatus();

    static 
    {
        DEBUG = false;
        DEBUG_VIRT = DEBUG;
    }
}
