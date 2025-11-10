// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallEdge.java

package heros.fieldsens;

import heros.fieldsens.structs.DeltaConstraint;
import heros.fieldsens.structs.WrappedFact;
import heros.fieldsens.structs.WrappedFactAtStatement;
import java.util.Set;

// Referenced classes of package heros.fieldsens:
//            PerAccessPathMethodAnalyzer, AccessPath, Resolver, FlowFunction, 
//            ZeroCallEdgeResolver, InterestCallback, CallEdgeResolver

public class CallEdge
{

    public CallEdge(PerAccessPathMethodAnalyzer callerAnalyzer, WrappedFactAtStatement factAtCallSite, WrappedFact calleeSourceFact)
    {
        this.callerAnalyzer = callerAnalyzer;
        this.factAtCallSite = factAtCallSite;
        this.calleeSourceFact = calleeSourceFact;
    }

    public WrappedFact getCalleeSourceFact()
    {
        return calleeSourceFact;
    }

    public WrappedFact getCallerCallSiteFact()
    {
        return factAtCallSite.getWrappedFact();
    }

    public WrappedFact getCallerSourceFact()
    {
        return callerAnalyzer.wrappedSource();
    }

    public Object getCallSite()
    {
        return factAtCallSite.getStatement();
    }

    public PerAccessPathMethodAnalyzer getCallerAnalyzer()
    {
        return callerAnalyzer;
    }

    public void registerInterestCallback(final PerAccessPathMethodAnalyzer interestedAnalyzer)
    {
        final AccessPath.Delta delta = calleeSourceFact.getAccessPath().getDeltaTo(interestedAnalyzer.getAccessPath());
        if(!factAtCallSite.canDeltaBeApplied(delta))
        {
            return;
        } else
        {
            factAtCallSite.getWrappedFact().getResolver().resolve(new DeltaConstraint(delta), new InterestCallback() {

                public void interest(PerAccessPathMethodAnalyzer analyzer, Resolver resolver)
                {
                    WrappedFact calleeSourceFactWithDelta = new WrappedFact(calleeSourceFact.getFact(), delta.applyTo(calleeSourceFact.getAccessPath()), resolver);
                    if(!$assertionsDisabled && interestedAnalyzer.getAccessPath().isPrefixOf(calleeSourceFactWithDelta.getAccessPath()) != AccessPath.PrefixTestResult.GUARANTEED_PREFIX)
                        throw new AssertionError();
                    CallEdge newCallEdge = new CallEdge(analyzer, new WrappedFactAtStatement(factAtCallSite.getStatement(), new WrappedFact(factAtCallSite.getWrappedFact().getFact(), delta.applyTo(factAtCallSite.getWrappedFact().getAccessPath()), resolver)), calleeSourceFactWithDelta);
                    if(resolver instanceof ZeroCallEdgeResolver)
                    {
                        interestedAnalyzer.getCallEdgeResolver().incomingEdges.add(newCallEdge);
                        interestedAnalyzer.getCallEdgeResolver().interest(((ZeroCallEdgeResolver)resolver).copyWithAnalyzer(interestedAnalyzer));
                        interestedAnalyzer.getCallEdgeResolver().processIncomingGuaranteedPrefix(newCallEdge);
                    } else
                    {
                        interestedAnalyzer.addIncomingEdge(newCallEdge);
                    }
                }

                public void canBeResolvedEmpty()
                {
                    callerAnalyzer.getCallEdgeResolver().resolve(new DeltaConstraint(delta), this);
                }

                static final boolean $assertionsDisabled = !heros/fieldsens/CallEdge.desiredAssertionStatus();
                final AccessPath.Delta val$delta;
                final PerAccessPathMethodAnalyzer val$interestedAnalyzer;
                final CallEdge this$0;


            
            {
                this.this$0 = CallEdge.this;
                delta = delta1;
                interestedAnalyzer = peraccesspathmethodanalyzer;
                super();
            }
            }
);
            return;
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("[IncEdge CSite:").append(getCallSite()).append(", Caller-Edge: ").append(getCallerSourceFact()).append("->").append(getCallerCallSiteFact()).append(",  CalleeFact: ").append(calleeSourceFact).append("]").toString();
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (calleeSourceFact != null ? calleeSourceFact.hashCode() : 0);
        result = 31 * result + (callerAnalyzer != null ? callerAnalyzer.hashCode() : 0);
        result = 31 * result + (factAtCallSite != null ? factAtCallSite.hashCode() : 0);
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
        CallEdge other = (CallEdge)obj;
        if(calleeSourceFact == null)
        {
            if(other.calleeSourceFact != null)
                return false;
        } else
        if(!calleeSourceFact.equals(other.calleeSourceFact))
            return false;
        if(callerAnalyzer == null)
        {
            if(other.callerAnalyzer != null)
                return false;
        } else
        if(!callerAnalyzer.equals(other.callerAnalyzer))
            return false;
        if(factAtCallSite == null)
        {
            if(other.factAtCallSite != null)
                return false;
        } else
        if(!factAtCallSite.equals(other.factAtCallSite))
            return false;
        return true;
    }

    private WrappedFact calleeSourceFact;
    private PerAccessPathMethodAnalyzer callerAnalyzer;
    private WrappedFactAtStatement factAtCallSite;



}
