// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TaintWrapperSet.java

package soot.jimple.infoflow.taintWrappers;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import soot.SootMethod;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;

// Referenced classes of package soot.jimple.infoflow.taintWrappers:
//            ITaintPropagationWrapper, IReversibleTaintWrapper

public class TaintWrapperSet
    implements IReversibleTaintWrapper
{

    public TaintWrapperSet()
    {
        wrappers = new HashSet();
        hits = new AtomicInteger();
        misses = new AtomicInteger();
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
        Set resList = new HashSet();
        Iterator iterator = wrappers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ITaintPropagationWrapper w = (ITaintPropagationWrapper)iterator.next();
            Set curAbsSet = w.getTaintsForMethod(stmt, d1, taintedPath);
            if(curAbsSet != null && !curAbsSet.isEmpty())
                resList.addAll(curAbsSet);
        } while(true);
        if(resList.isEmpty())
            misses.incrementAndGet();
        else
            hits.incrementAndGet();
        return resList;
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
        Set resList = new HashSet();
        Iterator iterator = wrappers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ITaintPropagationWrapper w = (ITaintPropagationWrapper)iterator.next();
            Set curAbsSet = w.getAliasesForMethod(stmt, d1, taintedPath);
            if(curAbsSet != null && !curAbsSet.isEmpty())
                resList.addAll(curAbsSet);
        } while(true);
        return resList;
    }

    public Set getInverseTaintsForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        Set resList = new HashSet();
        Iterator iterator = wrappers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ITaintPropagationWrapper w = (ITaintPropagationWrapper)iterator.next();
            if(w instanceof IReversibleTaintWrapper)
            {
                Set curAbsSet = ((IReversibleTaintWrapper)w).getInverseTaintsForMethod(stmt, d1, taintedPath);
                if(curAbsSet != null && !curAbsSet.isEmpty())
                    resList.addAll(curAbsSet);
            }
        } while(true);
        return resList;
    }

    private Set wrappers;
    private AtomicInteger hits;
    private AtomicInteger misses;
}
