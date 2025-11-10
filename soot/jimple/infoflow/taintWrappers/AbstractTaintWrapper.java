// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractTaintWrapper.java

package soot.jimple.infoflow.taintWrappers;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.Abstraction;
import soot.jimple.infoflow.data.AccessPath;

// Referenced classes of package soot.jimple.infoflow.taintWrappers:
//            ITaintPropagationWrapper

public abstract class AbstractTaintWrapper
    implements ITaintPropagationWrapper
{

    public AbstractTaintWrapper()
    {
    }

    public void initialize(InfoflowManager manager)
    {
        this.manager = manager;
    }

    protected abstract boolean isExclusiveInternal(Stmt stmt, AccessPath accesspath);

    public abstract Set getTaintsForMethodInternal(Stmt stmt, AccessPath accesspath);

    public boolean isExclusive(Stmt stmt, Abstraction taintedPath)
    {
        if(isExclusiveInternal(stmt, taintedPath.getAccessPath()))
        {
            wrapperHits.incrementAndGet();
            return true;
        } else
        {
            wrapperMisses.incrementAndGet();
            return false;
        }
    }

    public Set getTaintsForMethod(Stmt stmt, Abstraction d1, Abstraction taintedPath)
    {
        Set aps = getTaintsForMethodInternal(stmt, taintedPath.getAccessPath());
        if(aps == null || aps.isEmpty())
            return null;
        Set res = new HashSet(aps.size());
        for(Iterator iterator = aps.iterator(); iterator.hasNext();)
        {
            AccessPath ap = (AccessPath)iterator.next();
            if(ap == taintedPath.getAccessPath())
                res.add(taintedPath);
            else
                res.add(taintedPath.deriveNewAbstraction(ap, stmt));
        }

        return res;
    }

    public int getWrapperHits()
    {
        return wrapperHits.get();
    }

    public int getWrapperMisses()
    {
        return wrapperMisses.get();
    }

    protected InfoflowManager manager;
    private final AtomicInteger wrapperHits = new AtomicInteger(0);
    private final AtomicInteger wrapperMisses = new AtomicInteger(0);
}
