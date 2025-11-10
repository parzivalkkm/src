// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReturnSiteResolver.java

package heros.fieldsens;

import heros.fieldsens.structs.DeltaConstraint;
import heros.fieldsens.structs.ReturnEdge;
import heros.fieldsens.structs.WrappedFact;
import heros.fieldsens.structs.WrappedFactAtStatement;
import java.util.Set;

// Referenced classes of package heros.fieldsens:
//            ResolverTemplate, AccessPath, CallEdgeResolver, ZeroCallEdgeResolver, 
//            PerAccessPathMethodAnalyzer, FactMergeHandler, Resolver, FlowFunction, 
//            Debugger, InterestCallback

public class ReturnSiteResolver extends ResolverTemplate
{

    public ReturnSiteResolver(FactMergeHandler factMergeHandler, PerAccessPathMethodAnalyzer analyzer, Object returnSite, Debugger debugger)
    {
        this(factMergeHandler, analyzer, returnSite, null, debugger, new AccessPath(), null);
        this.factMergeHandler = factMergeHandler;
        propagated = false;
    }

    private ReturnSiteResolver(FactMergeHandler factMergeHandler, PerAccessPathMethodAnalyzer analyzer, Object returnSite, Object sourceFact, Debugger debugger, AccessPath resolvedAccPath, ReturnSiteResolver parent)
    {
        super(analyzer, resolvedAccPath, parent, debugger);
        propagated = false;
        this.factMergeHandler = factMergeHandler;
        this.returnSite = returnSite;
        this.sourceFact = sourceFact;
        propagated = true;
    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(resolvedAccessPath).append(":").append(returnSite).append(" in ").append(analyzer.getMethod()).append(">").toString();
    }

    protected AccessPath getAccessPathOf(ReturnEdge inc)
    {
        return inc.usedAccessPathOfIncResolver.applyTo(inc.incAccessPath);
    }

    public void addIncoming(WrappedFact fact, Resolver resolverAtCaller, AccessPath.Delta callDelta)
    {
        addIncoming(new ReturnEdge(fact, resolverAtCaller, callDelta));
    }

    protected void processIncomingGuaranteedPrefix(ReturnEdge retEdge)
    {
        if(propagated)
        {
            factMergeHandler.merge(sourceFact, retEdge.incFact);
        } else
        {
            propagated = true;
            sourceFact = retEdge.incFact;
            analyzer.scheduleEdgeTo(new WrappedFactAtStatement(returnSite, new WrappedFact(retEdge.incFact, new AccessPath(), this)));
        }
    }

    protected void processIncomingPotentialPrefix(ReturnEdge retEdge)
    {
        log((new StringBuilder()).append("Incoming potential prefix:  ").append(retEdge).toString());
        resolveViaDelta(retEdge);
    }

    protected void log(String message)
    {
        analyzer.log((new StringBuilder()).append("Return Site ").append(toString()).append(": ").append(message).toString());
    }

    protected ResolverTemplate createNestedResolver(AccessPath newAccPath)
    {
        return new ReturnSiteResolver(factMergeHandler, analyzer, returnSite, sourceFact, debugger, newAccPath, this);
    }

    public Object getReturnSite()
    {
        return returnSite;
    }

    private boolean isNullOrCallEdgeResolver(Resolver resolver)
    {
        if(resolver == null)
            return true;
        if(resolver instanceof CallEdgeResolver)
            return !(resolver instanceof ZeroCallEdgeResolver);
        else
            return false;
    }

    private void resolveViaDelta(final ReturnEdge retEdge)
    {
        if(isNullOrCallEdgeResolver(retEdge.incResolver))
        {
            resolveViaDeltaAndPotentiallyDelegateToCallSite(retEdge);
        } else
        {
            AccessPath.Delta delta = retEdge.usedAccessPathOfIncResolver.applyTo(retEdge.incAccessPath).getDeltaTo(resolvedAccessPath);
            if(!$assertionsDisabled && delta.accesses.length > 1)
                throw new AssertionError();
            retEdge.incResolver.resolve(new DeltaConstraint(delta), new InterestCallback() {

                public void interest(PerAccessPathMethodAnalyzer analyzer, Resolver resolver)
                {
                    if(resolver instanceof ZeroCallEdgeResolver)
                    {
                        ReturnSiteResolver.this.interest(((ZeroCallEdgeResolver)resolver).copyWithAnalyzer(ReturnSiteResolver.this.analyzer));
                    } else
                    {
                        incomingEdges.add(retEdge.copyWithIncomingResolver(resolver, retEdge.incAccessPath.getDeltaTo(resolvedAccessPath)));
                        ReturnSiteResolver.this.interest(ReturnSiteResolver.this);
                    }
                }

                public void canBeResolvedEmpty()
                {
                    resolveViaDeltaAndPotentiallyDelegateToCallSite(retEdge);
                }

                final ReturnEdge val$retEdge;
                final ReturnSiteResolver this$0;

            
            {
                this.this$0 = ReturnSiteResolver.this;
                retEdge = returnedge;
                super();
            }
            }
);
        }
    }

    private void resolveViaDeltaAndPotentiallyDelegateToCallSite(ReturnEdge retEdge)
    {
        AccessPath inc = retEdge.usedAccessPathOfIncResolver.applyTo(retEdge.incAccessPath);
        if(!retEdge.callDelta.canBeAppliedTo(inc))
            return;
        AccessPath currAccPath = retEdge.callDelta.applyTo(inc);
        if(resolvedAccessPath.isPrefixOf(currAccPath) == AccessPath.PrefixTestResult.GUARANTEED_PREFIX)
        {
            incomingEdges.add(retEdge.copyWithIncomingResolver(null, retEdge.usedAccessPathOfIncResolver));
            interest(this);
        } else
        if(currAccPath.isPrefixOf(resolvedAccessPath).atLeast(AccessPath.PrefixTestResult.POTENTIAL_PREFIX))
            resolveViaCallSiteResolver(retEdge, currAccPath);
    }

    protected void resolveViaCallSiteResolver(ReturnEdge retEdge, AccessPath currAccPath)
    {
        if(isNullOrCallEdgeResolver(retEdge.resolverAtCaller))
            canBeResolvedEmpty();
        else
            retEdge.resolverAtCaller.resolve(new DeltaConstraint(currAccPath.getDeltaTo(resolvedAccessPath)), new InterestCallback() {

                public void interest(PerAccessPathMethodAnalyzer analyzer, Resolver resolver)
                {
                    ReturnSiteResolver.this.interest(resolver);
                }

                public void canBeResolvedEmpty()
                {
                    ReturnSiteResolver.this.canBeResolvedEmpty();
                }

                final ReturnSiteResolver this$0;

            
            {
                this.this$0 = ReturnSiteResolver.this;
                super();
            }
            }
);
    }

    protected volatile void processIncomingGuaranteedPrefix(Object obj)
    {
        processIncomingGuaranteedPrefix((ReturnEdge)obj);
    }

    protected volatile void processIncomingPotentialPrefix(Object obj)
    {
        processIncomingPotentialPrefix((ReturnEdge)obj);
    }

    protected volatile AccessPath getAccessPathOf(Object obj)
    {
        return getAccessPathOf((ReturnEdge)obj);
    }

    private Object returnSite;
    private boolean propagated;
    private Object sourceFact;
    private FactMergeHandler factMergeHandler;
    static final boolean $assertionsDisabled = !heros/fieldsens/ReturnSiteResolver.desiredAssertionStatus();


}
