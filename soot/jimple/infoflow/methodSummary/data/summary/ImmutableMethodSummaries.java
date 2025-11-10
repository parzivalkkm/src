// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableMethodSummaries.java

package soot.jimple.infoflow.methodSummary.data.summary;

import java.util.Collection;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.summary:
//            MethodSummaries, MethodClear, MethodFlow, GapDefinition

public class ImmutableMethodSummaries extends MethodSummaries
{

    public ImmutableMethodSummaries()
    {
    }

    public boolean addClear(MethodClear clear)
    {
        throw new RuntimeException("This object is immutable");
    }

    public boolean addFlow(MethodFlow flow)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void clear()
    {
        throw new RuntimeException("This object is immutable");
    }

    public GapDefinition createTemporaryGap(int gapID)
    {
        throw new RuntimeException("This object is immutable");
    }

    public boolean merge(MethodSummaries newFlows)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void merge(MultiMap newFlows)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void mergeClears(Collection newClears)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void mergeFlows(Collection newFlows)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void mergeSummaries(Collection newSummaries)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void remove(MethodFlow toRemove)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void removeAll(Collection toRemove)
    {
        throw new RuntimeException("This object is immutable");
    }

    public boolean removeGap(GapDefinition gap)
    {
        throw new RuntimeException("This object is immutable");
    }
}
