// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ControlFlowJoinResolver.java

package heros.fieldsens;

import heros.fieldsens.structs.DeltaConstraint;
import heros.fieldsens.structs.WrappedFact;
import heros.fieldsens.structs.WrappedFactAtStatement;

// Referenced classes of package heros.fieldsens:
//            ResolverTemplate, AccessPath, CallEdgeResolver, ZeroCallEdgeResolver, 
//            FactMergeHandler, PerAccessPathMethodAnalyzer, Resolver, FlowFunction, 
//            Debugger, InterestCallback

public class ControlFlowJoinResolver extends ResolverTemplate
{

    public ControlFlowJoinResolver(FactMergeHandler factMergeHandler, PerAccessPathMethodAnalyzer analyzer, Object joinStmt, Debugger debugger)
    {
        this(factMergeHandler, analyzer, joinStmt, null, new AccessPath(), debugger, null);
        this.factMergeHandler = factMergeHandler;
        propagated = false;
    }

    private ControlFlowJoinResolver(FactMergeHandler factMergeHandler, PerAccessPathMethodAnalyzer analyzer, Object joinStmt, Object sourceFact, AccessPath resolvedAccPath, Debugger debugger, ControlFlowJoinResolver parent)
    {
        super(analyzer, resolvedAccPath, parent, debugger);
        propagated = false;
        this.factMergeHandler = factMergeHandler;
        this.joinStmt = joinStmt;
        this.sourceFact = sourceFact;
        propagated = true;
    }

    protected AccessPath getAccessPathOf(WrappedFact inc)
    {
        return inc.getAccessPath();
    }

    protected void processIncomingGuaranteedPrefix(WrappedFact fact)
    {
        if(propagated)
        {
            factMergeHandler.merge(sourceFact, fact.getFact());
        } else
        {
            propagated = true;
            sourceFact = fact.getFact();
            analyzer.processFlowFromJoinStmt(new WrappedFactAtStatement(joinStmt, new WrappedFact(fact.getFact(), new AccessPath(), this)));
        }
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

    protected void processIncomingPotentialPrefix(WrappedFact fact)
    {
        if(isNullOrCallEdgeResolver(fact.getResolver()))
        {
            canBeResolvedEmpty();
        } else
        {
            lock();
            AccessPath.Delta delta = fact.getAccessPath().getDeltaTo(resolvedAccessPath);
            fact.getResolver().resolve(new DeltaConstraint(delta), new InterestCallback() {

                public void interest(PerAccessPathMethodAnalyzer analyzer, Resolver resolver)
                {
                    ControlFlowJoinResolver.this.interest(resolver);
                }

                public void canBeResolvedEmpty()
                {
                    ControlFlowJoinResolver.this.canBeResolvedEmpty();
                }

                final ControlFlowJoinResolver this$0;

            
            {
                this.this$0 = ControlFlowJoinResolver.this;
                super();
            }
            }
);
            unlock();
        }
    }

    protected ResolverTemplate createNestedResolver(AccessPath newAccPath)
    {
        return new ControlFlowJoinResolver(factMergeHandler, analyzer, joinStmt, sourceFact, newAccPath, debugger, this);
    }

    protected void log(String message)
    {
        analyzer.log((new StringBuilder()).append("Join Stmt ").append(toString()).append(": ").append(message).toString());
    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(resolvedAccessPath).append(":").append(joinStmt).append(" in ").append(analyzer.getMethod()).append(">").toString();
    }

    public Object getJoinStmt()
    {
        return joinStmt;
    }

    protected volatile void processIncomingGuaranteedPrefix(Object obj)
    {
        processIncomingGuaranteedPrefix((WrappedFact)obj);
    }

    protected volatile void processIncomingPotentialPrefix(Object obj)
    {
        processIncomingPotentialPrefix((WrappedFact)obj);
    }

    protected volatile AccessPath getAccessPathOf(Object obj)
    {
        return getAccessPathOf((WrappedFact)obj);
    }

    private Object joinStmt;
    private boolean propagated;
    private Object sourceFact;
    private FactMergeHandler factMergeHandler;
}
