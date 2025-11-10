// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PerAccessPathMethodAnalyzer.java

package heros.fieldsens;

import com.google.common.collect.*;
import heros.InterproceduralCFG;
import heros.fieldsens.structs.FactAtStatement;
import heros.fieldsens.structs.WrappedFact;
import heros.fieldsens.structs.WrappedFactAtStatement;
import heros.utilities.DefaultValueMap;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package heros.fieldsens:
//            AccessPath, ZeroCallEdgeResolver, CallEdgeResolver, AccessPathHandler, 
//            CallEdge, ControlFlowJoinResolver, ReturnSiteResolver, Context, 
//            Debugger, FlowFunction, FactMergeHandler, Scheduler, 
//            FlowFunctions, MethodAnalyzer, Resolver, InterestCallback

public class PerAccessPathMethodAnalyzer
{
    private class Job
        implements Runnable
    {

        public void run()
        {
            debugger.jobStarted(PerAccessPathMethodAnalyzer.this, factAtStmt);
            if(context.icfg.isCallStmt(factAtStmt.getStatement()))
            {
                processCall(factAtStmt);
            } else
            {
                if(context.icfg.isExitStmt(factAtStmt.getStatement()))
                    processExit(factAtStmt);
                if(!context.icfg.getSuccsOf(factAtStmt.getStatement()).isEmpty())
                    processNormalFlow(factAtStmt);
            }
            debugger.jobFinished(PerAccessPathMethodAnalyzer.this, factAtStmt);
        }

        public String toString()
        {
            return (new StringBuilder()).append("Job: ").append(factAtStmt).toString();
        }

        private WrappedFactAtStatement factAtStmt;
        final PerAccessPathMethodAnalyzer this$0;

        public Job(WrappedFactAtStatement factAtStmt)
        {
            this$0 = PerAccessPathMethodAnalyzer.this;
            super();
            this.factAtStmt = factAtStmt;
            debugger.newJob(PerAccessPathMethodAnalyzer.this, factAtStmt);
        }
    }


    public PerAccessPathMethodAnalyzer(Object method, Object sourceFact, Context context, Debugger debugger)
    {
        this(method, sourceFact, context, debugger, new AccessPath(), null);
    }

    private PerAccessPathMethodAnalyzer(Object method, Object sourceFact, Context context, Debugger debugger, AccessPath accPath, PerAccessPathMethodAnalyzer parent)
    {
        reachableStatements = Maps.newHashMap();
        summaries = Lists.newLinkedList();
        this.debugger = debugger;
        if(method == null)
            throw new IllegalArgumentException("Method must be not null");
        this.parent = parent;
        this.method = method;
        this.sourceFact = sourceFact;
        accessPath = accPath;
        this.context = context;
        if(parent == null)
            callEdgeResolver = ((CallEdgeResolver) (isZeroSource() ? ((CallEdgeResolver) (new ZeroCallEdgeResolver(this, context.zeroHandler, debugger))) : new CallEdgeResolver(this, debugger)));
        else
            callEdgeResolver = isZeroSource() ? parent.callEdgeResolver : new CallEdgeResolver(this, debugger, parent.callEdgeResolver);
        log("initialized");
    }

    public PerAccessPathMethodAnalyzer createWithAccessPath(AccessPath accPath)
    {
        return new PerAccessPathMethodAnalyzer(method, sourceFact, context, debugger, accPath, this);
    }

    WrappedFact wrappedSource()
    {
        return new WrappedFact(sourceFact, accessPath, callEdgeResolver);
    }

    public AccessPath getAccessPath()
    {
        return accessPath;
    }

    private boolean isBootStrapped()
    {
        return callEdgeResolver.hasIncomingEdges() || !accessPath.isEmpty();
    }

    private void bootstrapAtMethodStartPoints()
    {
        callEdgeResolver.interest(callEdgeResolver);
        Iterator iterator = context.icfg.getStartPointsOf(method).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Object startPoint = iterator.next();
            WrappedFactAtStatement target = new WrappedFactAtStatement(startPoint, wrappedSource());
            if(!reachableStatements.containsKey(target))
                scheduleEdgeTo(target);
        } while(true);
    }

    public void addInitialSeed(Object stmt)
    {
        scheduleEdgeTo(new WrappedFactAtStatement(stmt, wrappedSource()));
    }

    private void scheduleEdgeTo(Collection successors, WrappedFact fact)
    {
        Object stmt;
        for(Iterator iterator = successors.iterator(); iterator.hasNext(); scheduleEdgeTo(new WrappedFactAtStatement(stmt, fact)))
            stmt = iterator.next();

    }

    void scheduleEdgeTo(WrappedFactAtStatement factAtStmt)
    {
        if(!$assertionsDisabled && !context.icfg.getMethodOf(factAtStmt.getStatement()).equals(method))
            throw new AssertionError();
        if(reachableStatements.containsKey(factAtStmt))
        {
            log((new StringBuilder()).append("Merging ").append(factAtStmt).toString());
            context.factHandler.merge(((WrappedFactAtStatement)reachableStatements.get(factAtStmt)).getWrappedFact().getFact(), factAtStmt.getWrappedFact().getFact());
        } else
        {
            log((new StringBuilder()).append("Edge to ").append(factAtStmt).toString());
            reachableStatements.put(factAtStmt, factAtStmt);
            context.scheduler.schedule(new Job(factAtStmt));
            debugger.edgeTo(this, factAtStmt);
        }
    }

    void log(String message)
    {
        logger.trace((new StringBuilder()).append("[{}; {}{}: ").append(message).append("]").toString(), new Object[] {
            method, sourceFact, accessPath
        });
    }

    public String toString()
    {
        return (new StringBuilder()).append(method).append("; ").append(sourceFact).append(accessPath).toString();
    }

    void processCall(WrappedFactAtStatement factAtStmt)
    {
        Collection calledMethods = context.icfg.getCalleesOfCallAt(factAtStmt.getStatement());
        for(Iterator iterator = calledMethods.iterator(); iterator.hasNext();)
        {
            Object calledMethod = iterator.next();
            FlowFunction flowFunction = context.flowFunctions.getCallFlowFunction(factAtStmt.getStatement(), calledMethod);
            Collection targetFacts = flowFunction.computeTargets(factAtStmt.getFact(), new AccessPathHandler(factAtStmt.getAccessPath(), factAtStmt.getResolver(), debugger));
            Iterator iterator1 = targetFacts.iterator();
            while(iterator1.hasNext()) 
            {
                FlowFunction.ConstrainedFact targetFact = (FlowFunction.ConstrainedFact)iterator1.next();
                MethodAnalyzer analyzer = context.getAnalyzer(calledMethod);
                analyzer.addIncomingEdge(new CallEdge(this, factAtStmt, targetFact.getFact()));
            }
        }

        processCallToReturnEdge(factAtStmt);
    }

    void processExit(WrappedFactAtStatement factAtStmt)
    {
        log((new StringBuilder()).append("New Summary: ").append(factAtStmt).toString());
        if(!summaries.add(factAtStmt))
            throw new AssertionError();
        callEdgeResolver.applySummaries(factAtStmt);
        if(context.followReturnsPastSeeds && isZeroSource())
        {
            Collection callSites = context.icfg.getCallersOf(method);
            for(Iterator iterator = callSites.iterator(); iterator.hasNext();)
            {
                Object callSite = iterator.next();
                Collection returnSites = context.icfg.getReturnSitesOfCallAt(callSite);
                Iterator iterator1 = returnSites.iterator();
                while(iterator1.hasNext()) 
                {
                    Object returnSite = iterator1.next();
                    FlowFunction flowFunction = context.flowFunctions.getReturnFlowFunction(callSite, method, factAtStmt.getStatement(), returnSite);
                    Collection targetFacts = flowFunction.computeTargets(factAtStmt.getFact(), new AccessPathHandler(factAtStmt.getAccessPath(), factAtStmt.getResolver(), debugger));
                    Iterator iterator2 = targetFacts.iterator();
                    while(iterator2.hasNext()) 
                    {
                        FlowFunction.ConstrainedFact targetFact = (FlowFunction.ConstrainedFact)iterator2.next();
                        context.getAnalyzer(context.icfg.getMethodOf(callSite)).addUnbalancedReturnFlow(new WrappedFactAtStatement(returnSite, targetFact.getFact()), callSite);
                    }
                }
            }

            if(callSites.isEmpty())
            {
                FlowFunction flowFunction = context.flowFunctions.getReturnFlowFunction(null, method, factAtStmt.getStatement(), null);
                flowFunction.computeTargets(factAtStmt.getFact(), new AccessPathHandler(factAtStmt.getAccessPath(), factAtStmt.getResolver(), debugger));
            }
        }
    }

    private void processCallToReturnEdge(WrappedFactAtStatement factAtStmt)
    {
        if(isLoopStart(factAtStmt.getStatement()))
            ((ControlFlowJoinResolver)ctrFlowJoinResolvers.getOrCreate(factAtStmt.getAsFactAtStatement())).addIncoming(factAtStmt.getWrappedFact());
        else
            processNonJoiningCallToReturnFlow(factAtStmt);
    }

    private void processNonJoiningCallToReturnFlow(WrappedFactAtStatement factAtStmt)
    {
        Collection returnSites = context.icfg.getReturnSitesOfCallAt(factAtStmt.getStatement());
        for(Iterator iterator = returnSites.iterator(); iterator.hasNext();)
        {
            Object returnSite = iterator.next();
            FlowFunction flowFunction = context.flowFunctions.getCallToReturnFlowFunction(factAtStmt.getStatement(), returnSite);
            Collection targetFacts = flowFunction.computeTargets(factAtStmt.getFact(), new AccessPathHandler(factAtStmt.getAccessPath(), factAtStmt.getResolver(), debugger));
            Iterator iterator1 = targetFacts.iterator();
            while(iterator1.hasNext()) 
            {
                FlowFunction.ConstrainedFact targetFact = (FlowFunction.ConstrainedFact)iterator1.next();
                scheduleEdgeTo(new WrappedFactAtStatement(returnSite, targetFact.getFact()));
            }
        }

    }

    private void processNormalFlow(WrappedFactAtStatement factAtStmt)
    {
        if(isLoopStart(factAtStmt.getStatement()))
            ((ControlFlowJoinResolver)ctrFlowJoinResolvers.getOrCreate(factAtStmt.getAsFactAtStatement())).addIncoming(factAtStmt.getWrappedFact());
        else
            processNormalNonJoiningFlow(factAtStmt);
    }

    private boolean isLoopStart(Object stmt)
    {
        int numberOfPredecessors = context.icfg.getPredsOf(stmt).size();
        if(numberOfPredecessors > 1 && !context.icfg.isExitStmt(stmt) || context.icfg.isStartPoint(stmt) && numberOfPredecessors > 0)
        {
            Set visited = Sets.newHashSet();
            List worklist = Lists.newLinkedList();
            worklist.addAll(context.icfg.getPredsOf(stmt));
            do
            {
                if(worklist.isEmpty())
                    break;
                Object current = worklist.remove(0);
                if(current.equals(stmt))
                    return true;
                if(visited.add(current))
                    worklist.addAll(context.icfg.getPredsOf(current));
            } while(true);
        }
        return false;
    }

    void processFlowFromJoinStmt(WrappedFactAtStatement factAtStmt)
    {
        if(context.icfg.isCallStmt(factAtStmt.getStatement()))
            processNonJoiningCallToReturnFlow(factAtStmt);
        else
            processNormalNonJoiningFlow(factAtStmt);
    }

    private void processNormalNonJoiningFlow(WrappedFactAtStatement factAtStmt)
    {
        final List successors = context.icfg.getSuccsOf(factAtStmt.getStatement());
        FlowFunction flowFunction = context.flowFunctions.getNormalFlowFunction(factAtStmt.getStatement());
        Collection targetFacts = flowFunction.computeTargets(factAtStmt.getFact(), new AccessPathHandler(factAtStmt.getAccessPath(), factAtStmt.getResolver(), debugger));
        for(Iterator iterator = targetFacts.iterator(); iterator.hasNext();)
        {
            final FlowFunction.ConstrainedFact targetFact = (FlowFunction.ConstrainedFact)iterator.next();
            if(targetFact.getConstraint() == null)
                scheduleEdgeTo(successors, targetFact.getFact());
            else
                targetFact.getFact().getResolver().resolve(targetFact.getConstraint(), new InterestCallback() {

                    public void interest(PerAccessPathMethodAnalyzer analyzer, Resolver resolver)
                    {
                        analyzer.scheduleEdgeTo(successors, new WrappedFact(targetFact.getFact().getFact(), targetFact.getFact().getAccessPath(), resolver));
                    }

                    public void canBeResolvedEmpty()
                    {
                        callEdgeResolver.resolve(targetFact.getConstraint(), this);
                    }

                    final List val$successors;
                    final FlowFunction.ConstrainedFact val$targetFact;
                    final PerAccessPathMethodAnalyzer this$0;

            
            {
                this.this$0 = PerAccessPathMethodAnalyzer.this;
                successors = list;
                targetFact = constrainedfact;
                super();
            }
                }
);
        }

    }

    public void addIncomingEdge(CallEdge incEdge)
    {
        if(isBootStrapped())
            context.factHandler.merge(sourceFact, incEdge.getCalleeSourceFact().getFact());
        else
            bootstrapAtMethodStartPoints();
        callEdgeResolver.addIncoming(incEdge);
    }

    void applySummary(CallEdge incEdge, WrappedFactAtStatement exitFact)
    {
        Collection returnSites = context.icfg.getReturnSitesOfCallAt(incEdge.getCallSite());
        for(Iterator iterator = returnSites.iterator(); iterator.hasNext();)
        {
            Object returnSite = iterator.next();
            FlowFunction flowFunction = context.flowFunctions.getReturnFlowFunction(incEdge.getCallSite(), method, exitFact.getStatement(), returnSite);
            Set targets = flowFunction.computeTargets(exitFact.getFact(), new AccessPathHandler(exitFact.getAccessPath(), exitFact.getResolver(), debugger));
            Iterator iterator1 = targets.iterator();
            while(iterator1.hasNext()) 
            {
                FlowFunction.ConstrainedFact targetFact = (FlowFunction.ConstrainedFact)iterator1.next();
                context.factHandler.restoreCallingContext(targetFact.getFact().getFact(), incEdge.getCallerCallSiteFact().getFact());
                scheduleReturnEdge(incEdge, targetFact.getFact(), returnSite);
            }
        }

    }

    public void scheduleUnbalancedReturnEdgeTo(WrappedFactAtStatement fact)
    {
        ReturnSiteResolver resolver = (ReturnSiteResolver)returnSiteResolvers.getOrCreate(fact.getAsFactAtStatement());
        resolver.addIncoming(new WrappedFact(fact.getWrappedFact().getFact(), fact.getWrappedFact().getAccessPath(), fact.getWrappedFact().getResolver()), null, AccessPath.Delta.empty());
    }

    private void scheduleReturnEdge(CallEdge incEdge, WrappedFact fact, Object returnSite)
    {
        AccessPath.Delta delta = accessPath.getDeltaTo(incEdge.getCalleeSourceFact().getAccessPath());
        ReturnSiteResolver returnSiteResolver = (ReturnSiteResolver)incEdge.getCallerAnalyzer().returnSiteResolvers.getOrCreate(new FactAtStatement(fact.getFact(), returnSite));
        returnSiteResolver.addIncoming(fact, incEdge.getCalleeSourceFact().getResolver(), delta);
    }

    void applySummaries(CallEdge incEdge)
    {
        WrappedFactAtStatement summary;
        for(Iterator iterator = summaries.iterator(); iterator.hasNext(); applySummary(incEdge, summary))
            summary = (WrappedFactAtStatement)iterator.next();

    }

    public boolean isZeroSource()
    {
        return sourceFact.equals(context.zeroValue);
    }

    public CallEdgeResolver getCallEdgeResolver()
    {
        return callEdgeResolver;
    }

    public Object getMethod()
    {
        return method;
    }

    private static final Logger logger = LoggerFactory.getLogger(heros/fieldsens/PerAccessPathMethodAnalyzer);
    private Object sourceFact;
    private final AccessPath accessPath;
    private Map reachableStatements;
    private List summaries;
    private Context context;
    private Object method;
    private DefaultValueMap returnSiteResolvers = new DefaultValueMap() {

        protected ReturnSiteResolver createItem(FactAtStatement key)
        {
            return new ReturnSiteResolver(context.factHandler, PerAccessPathMethodAnalyzer.this, key.stmt, debugger);
        }

        protected volatile Object createItem(Object obj)
        {
            return createItem((FactAtStatement)obj);
        }

        final PerAccessPathMethodAnalyzer this$0;

            
            {
                this.this$0 = PerAccessPathMethodAnalyzer.this;
                super();
            }
    }
;
    private DefaultValueMap ctrFlowJoinResolvers = new DefaultValueMap() {

        protected ControlFlowJoinResolver createItem(FactAtStatement key)
        {
            return new ControlFlowJoinResolver(context.factHandler, PerAccessPathMethodAnalyzer.this, key.stmt, debugger);
        }

        protected volatile Object createItem(Object obj)
        {
            return createItem((FactAtStatement)obj);
        }

        final PerAccessPathMethodAnalyzer this$0;

            
            {
                this.this$0 = PerAccessPathMethodAnalyzer.this;
                super();
            }
    }
;
    private CallEdgeResolver callEdgeResolver;
    private PerAccessPathMethodAnalyzer parent;
    private Debugger debugger;
    static final boolean $assertionsDisabled = !heros/fieldsens/PerAccessPathMethodAnalyzer.desiredAssertionStatus();






}
