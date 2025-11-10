// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Resolver.java

package heros.fieldsens;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.*;

// Referenced classes of package heros.fieldsens:
//            InterestCallback, FlowFunction, PerAccessPathMethodAnalyzer

public abstract class Resolver
{

    public Resolver(PerAccessPathMethodAnalyzer analyzer)
    {
        interest = Sets.newHashSet();
        interestCallbacks = Lists.newLinkedList();
        canBeResolvedEmpty = false;
        this.analyzer = analyzer;
    }

    public abstract void resolve(FlowFunction.Constraint constraint, InterestCallback interestcallback);

    public void interest(Resolver resolver)
    {
        if(!interest.add(resolver))
            return;
        log((new StringBuilder()).append("Interest given by: ").append(resolver).toString());
        InterestCallback callback;
        for(Iterator iterator = Lists.newLinkedList(interestCallbacks).iterator(); iterator.hasNext(); callback.interest(analyzer, resolver))
            callback = (InterestCallback)iterator.next();

    }

    protected void canBeResolvedEmpty()
    {
        if(canBeResolvedEmpty)
            return;
        canBeResolvedEmpty = true;
        InterestCallback callback;
        for(Iterator iterator = Lists.newLinkedList(interestCallbacks).iterator(); iterator.hasNext(); callback.canBeResolvedEmpty())
            callback = (InterestCallback)iterator.next();

    }

    public boolean isInterestGiven()
    {
        return !interest.isEmpty();
    }

    protected void registerCallback(InterestCallback callback)
    {
        if(!interest.isEmpty())
        {
            Resolver resolver;
            for(Iterator iterator = Lists.newLinkedList(interest).iterator(); iterator.hasNext(); callback.interest(analyzer, resolver))
                resolver = (Resolver)iterator.next();

        }
        log("Callback registered");
        interestCallbacks.add(callback);
        if(canBeResolvedEmpty)
            callback.canBeResolvedEmpty();
    }

    protected abstract void log(String s);

    private Set interest;
    private List interestCallbacks;
    protected PerAccessPathMethodAnalyzer analyzer;
    private boolean canBeResolvedEmpty;
}
