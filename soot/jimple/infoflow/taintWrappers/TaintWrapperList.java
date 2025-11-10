// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaintWrapperList.java

package soot.jimple.infoflow.taintWrappers;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import soot.SootMethod;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;

// Referenced classes of package soot.jimple.infoflow.taintWrappers:
//            ITaintPropagationWrapper, IReversibleTaintWrapper

public class TaintWrapperList
    implements IReversibleTaintWrapper
{

    public transient TaintWrapperList(ITaintPropagationWrapper wrappers[])
    {
        this.wrappers = new ArrayList();
        hits = new AtomicInteger();
        misses = new AtomicInteger();
        ITaintPropagationWrapper aitaintpropagationwrapper[] = wrappers;
        int i = aitaintpropagationwrapper.length;
        for(int j = 0; j < i; j++)
        {
            ITaintPropagationWrapper w = aitaintpropagationwrapper[j];
            if(w != null)
                addWrapper(w);
        }

    }

    public void initialize(InfoflowManager manager)
    {
        ITaintPropagationWrapper w;
        for(Iterator iterator = wrappers.iterator(); iterator.hasNext(); w.initialize(manager))
            w = (ITaintPropagationWrapper)iterator.next();

    }

    public void addWrapper(ITaintPropagationWrapper wrapper)
    {
        wrappers.add(wrapper);
    }

    public Set getTaintsForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        for(Iterator iterator = wrappers.iterator(); iterator.hasNext();)
        {
            ITaintPropagationWrapper w = (ITaintPropagationWrapper)iterator.next();
            Set curAbsSet = w.getTaintsForMethod(stmt, d1, taintedPath);
            if(curAbsSet != null && !curAbsSet.isEmpty())
            {
                hits.incrementAndGet();
                return curAbsSet;
            }
        }

        misses.incrementAndGet();
        return null;
    }

    public boolean isExclusive(Stmt stmt, Abstraction taintedPath)
    {
        for(Iterator iterator = wrappers.iterator(); iterator.hasNext();)
        {
            ITaintPropagationWrapper w = (ITaintPropagationWrapper)iterator.next();
            if(w.isExclusive(stmt, taintedPath))
                return true;
        }

        return false;
    }

    public boolean supportsCallee(SootMethod method)
    {
        for(Iterator iterator = wrappers.iterator(); iterator.hasNext();)
        {
            ITaintPropagationWrapper w = (ITaintPropagationWrapper)iterator.next();
            if(w.supportsCallee(method))
                return true;
        }

        return false;
    }

    public boolean supportsCallee(Stmt callSite)
    {
        for(Iterator iterator = wrappers.iterator(); iterator.hasNext();)
        {
            ITaintPropagationWrapper w = (ITaintPropagationWrapper)iterator.next();
            if(w.supportsCallee(callSite))
                return true;
        }

        return false;
    }

    public int getWrapperHits()
    {
        return hits.get();
    }

    public int getWrapperMisses()
    {
        return misses.get();
    }

    public Set getAliasesForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        for(Iterator iterator = wrappers.iterator(); iterator.hasNext();)
        {
            ITaintPropagationWrapper w = (ITaintPropagationWrapper)iterator.next();
            Set curAbsSet = w.getAliasesForMethod(stmt, d1, taintedPath);
            if(curAbsSet != null && !curAbsSet.isEmpty())
                return curAbsSet;
        }

        return null;
    }

    public Set getInverseTaintsForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        for(Iterator iterator = wrappers.iterator(); iterator.hasNext();)
        {
            ITaintPropagationWrapper w = (ITaintPropagationWrapper)iterator.next();
            if(w instanceof IReversibleTaintWrapper)
            {
                Set curAbsSet = ((IReversibleTaintWrapper)w).getInverseTaintsForMethod(stmt, d1, taintedPath);
                if(curAbsSet != null && !curAbsSet.isEmpty())
                    return curAbsSet;
            }
        }

        return null;
    }

    private List wrappers;
    private AtomicInteger hits;
    private AtomicInteger misses;
}
