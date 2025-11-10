// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImmutableClassSummaries.java

package soot.jimple.infoflow.methodSummary.data.summary;

import java.util.Set;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.summary:
//            ClassSummaries, MethodSummaries

public class ImmutableClassSummaries extends ClassSummaries
{

    public ImmutableClassSummaries()
    {
    }

    public boolean addDependency(String className)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void clear()
    {
        throw new RuntimeException("This object is immutable");
    }

    public void merge(ClassSummaries summaries)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void merge(String className, MethodSummaries newSums)
    {
        throw new RuntimeException("This object is immutable");
    }

    public void merge(String className, Set newSums)
    {
        throw new RuntimeException("This object is immutable");
    }
}
