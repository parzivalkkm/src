// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemorySummaryProvider.java

package soot.jimple.infoflow.methodSummary.data.provider;

import java.util.Set;
import soot.jimple.infoflow.methodSummary.data.summary.*;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.provider:
//            IMethodSummaryProvider

public class MemorySummaryProvider
    implements IMethodSummaryProvider
{

    public MemorySummaryProvider()
    {
        summaries = new ClassSummaries();
    }

    public MemorySummaryProvider(ClassSummaries summaries)
    {
        this.summaries = summaries;
    }

    public Set getSupportedClasses()
    {
        return summaries.getClasses();
    }

    public boolean supportsClass(String clazz)
    {
        return summaries.hasSummariesForClass(clazz);
    }

    public ClassMethodSummaries getMethodFlows(String className, String methodSubSignature)
    {
        ClassMethodSummaries methodSummaries = summaries.getClassSummaries(className);
        if(methodSummaries == null)
            return null;
        else
            return methodSummaries.filterForMethod(methodSubSignature);
    }

    public ClassSummaries getMethodFlows(Set classes, String methodSignature)
    {
        return summaries.filterForMethod(classes, methodSignature);
    }

    public ClassMethodSummaries getClassFlows(String clazz)
    {
        return summaries.getClassSummaries(clazz);
    }

    public boolean mayHaveSummaryForMethod(String subsig)
    {
        return true;
    }

    public ClassSummaries getSummaries()
    {
        return summaries;
    }

    public void addSummary(ClassMethodSummaries summaries)
    {
        summaries.merge(summaries);
    }

    public boolean isMethodExcluded(String className, String subSignature)
    {
        ClassMethodSummaries classSummaries = summaries.getClassSummaries(className);
        if(classSummaries == null)
            return false;
        else
            return classSummaries.getMethodSummaries().isExcluded(subSignature);
    }

    public Set getAllClassesWithSummaries()
    {
        return summaries.getClasses();
    }

    private final ClassSummaries summaries;
}
