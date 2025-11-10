// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallEdgeResolver.java

package heros.fieldsens;

import com.google.common.collect.Lists;
import heros.fieldsens.structs.WrappedFact;
import heros.fieldsens.structs.WrappedFactAtStatement;
import java.util.*;

// Referenced classes of package heros.fieldsens:
//            ResolverTemplate, CallEdge, PerAccessPathMethodAnalyzer, Debugger, 
//            AccessPath

class CallEdgeResolver extends ResolverTemplate
{

    public CallEdgeResolver(PerAccessPathMethodAnalyzer analyzer, Debugger debugger)
    {
        this(analyzer, debugger, null);
    }

    public CallEdgeResolver(PerAccessPathMethodAnalyzer analyzer, Debugger debugger, CallEdgeResolver parent)
    {
        super(analyzer, analyzer.getAccessPath(), parent, debugger);
    }

    protected AccessPath getAccessPathOf(CallEdge inc)
    {
        return inc.getCalleeSourceFact().getAccessPath();
    }

    protected void processIncomingGuaranteedPrefix(CallEdge inc)
    {
        analyzer.applySummaries(inc);
    }

    protected void processIncomingPotentialPrefix(CallEdge inc)
    {
        lock();
        inc.registerInterestCallback(analyzer);
        unlock();
    }

    protected ResolverTemplate createNestedResolver(AccessPath newAccPath)
    {
        return analyzer.createWithAccessPath(newAccPath).getCallEdgeResolver();
    }

    public void applySummaries(WrappedFactAtStatement factAtStmt)
    {
        CallEdge incEdge;
        for(Iterator iterator = Lists.newLinkedList(incomingEdges).iterator(); iterator.hasNext(); analyzer.applySummary(incEdge, factAtStmt))
            incEdge = (CallEdge)iterator.next();

    }

    public String toString()
    {
        return (new StringBuilder()).append("<").append(analyzer.getAccessPath()).append(":").append(analyzer.getMethod()).append(">").toString();
    }

    protected void log(String message)
    {
        analyzer.log(message);
    }

    public boolean hasIncomingEdges()
    {
        return !incomingEdges.isEmpty();
    }

    protected volatile void processIncomingGuaranteedPrefix(Object obj)
    {
        processIncomingGuaranteedPrefix((CallEdge)obj);
    }

    protected volatile void processIncomingPotentialPrefix(Object obj)
    {
        processIncomingPotentialPrefix((CallEdge)obj);
    }

    protected volatile AccessPath getAccessPathOf(Object obj)
    {
        return getAccessPathOf((CallEdge)obj);
    }
}
