// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResolverTemplate.java

package heros.fieldsens;

import com.google.common.collect.*;
import java.util.*;

// Referenced classes of package heros.fieldsens:
//            Resolver, PerAccessPathMethodAnalyzer, AccessPath, Debugger, 
//            FlowFunction, InterestCallback

public abstract class ResolverTemplate extends Resolver
{

    public ResolverTemplate(PerAccessPathMethodAnalyzer analyzer, AccessPath resolvedAccessPath, ResolverTemplate parent, Debugger debugger)
    {
        super(analyzer);
        recursionLock = false;
        incomingEdges = Sets.newHashSet();
        nestedResolvers = Maps.newHashMap();
        this.resolvedAccessPath = resolvedAccessPath;
        this.parent = parent;
        this.debugger = debugger;
        if(parent == null || resolvedAccessPath.getExclusions().isEmpty())
            allResolversInExclHierarchy = Maps.newHashMap();
        else
            allResolversInExclHierarchy = parent.allResolversInExclHierarchy;
        debugger.newResolver(analyzer, this);
    }

    protected boolean isLocked()
    {
        if(recursionLock)
            return true;
        if(parent == null)
            return false;
        else
            return parent.isLocked();
    }

    protected void lock()
    {
        recursionLock = true;
    }

    protected void unlock()
    {
        recursionLock = false;
    }

    protected abstract AccessPath getAccessPathOf(Object obj);

    public void addIncoming(Object inc)
    {
        if(resolvedAccessPath.isPrefixOf(getAccessPathOf(inc)) == AccessPath.PrefixTestResult.GUARANTEED_PREFIX)
        {
            log((new StringBuilder()).append("Incoming Edge: ").append(inc).toString());
            if(!incomingEdges.add(inc))
                return;
            interest(this);
            ResolverTemplate nestedResolver;
            for(Iterator iterator = Lists.newLinkedList(nestedResolvers.values()).iterator(); iterator.hasNext(); nestedResolver.addIncoming(inc))
                nestedResolver = (ResolverTemplate)iterator.next();

            processIncomingGuaranteedPrefix(inc);
        } else
        if(getAccessPathOf(inc).isPrefixOf(resolvedAccessPath).atLeast(AccessPath.PrefixTestResult.POTENTIAL_PREFIX))
            processIncomingPotentialPrefix(inc);
    }

    protected abstract void processIncomingPotentialPrefix(Object obj);

    protected abstract void processIncomingGuaranteedPrefix(Object obj);

    public void resolve(FlowFunction.Constraint constraint, InterestCallback callback)
    {
        log((new StringBuilder()).append("Resolve: ").append(constraint).toString());
        debugger.askedToResolve(this, constraint);
        if(constraint.canBeAppliedTo(resolvedAccessPath) && !isLocked())
        {
            AccessPath newAccPath = constraint.applyToAccessPath(resolvedAccessPath);
            ResolverTemplate nestedResolver = getOrCreateNestedResolver(newAccPath);
            if(!$assertionsDisabled && !nestedResolver.resolvedAccessPath.equals(constraint.applyToAccessPath(resolvedAccessPath)))
                throw new AssertionError();
            nestedResolver.registerCallback(callback);
        }
    }

    protected ResolverTemplate getOrCreateNestedResolver(AccessPath newAccPath)
    {
        if(resolvedAccessPath.equals(newAccPath))
            return this;
        if(!nestedResolvers.containsKey(newAccPath))
        {
            if(!$assertionsDisabled && resolvedAccessPath.getDeltaTo(newAccPath).accesses.length > 1)
                throw new AssertionError();
            if(allResolversInExclHierarchy.containsKey(newAccPath))
                return (ResolverTemplate)allResolversInExclHierarchy.get(newAccPath);
            ResolverTemplate nestedResolver = createNestedResolver(newAccPath);
            if(!resolvedAccessPath.getExclusions().isEmpty() || !newAccPath.getExclusions().isEmpty())
                allResolversInExclHierarchy.put(newAccPath, nestedResolver);
            nestedResolvers.put(newAccPath, nestedResolver);
            Object inc;
            for(Iterator iterator = Lists.newLinkedList(incomingEdges).iterator(); iterator.hasNext(); nestedResolver.addIncoming(inc))
                inc = iterator.next();

            return nestedResolver;
        } else
        {
            return (ResolverTemplate)nestedResolvers.get(newAccPath);
        }
    }

    protected abstract ResolverTemplate createNestedResolver(AccessPath accesspath);

    private boolean recursionLock;
    protected Set incomingEdges;
    private ResolverTemplate parent;
    private Map nestedResolvers;
    private Map allResolversInExclHierarchy;
    protected AccessPath resolvedAccessPath;
    protected Debugger debugger;
    static final boolean $assertionsDisabled = !heros/fieldsens/ResolverTemplate.desiredAssertionStatus();

}
