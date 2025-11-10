// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IMethodSummaryProvider.java

package soot.jimple.infoflow.methodSummary.data.provider;

import java.util.Set;
import soot.SootClass;
import soot.SootMethod;
import soot.jimple.infoflow.methodSummary.data.summary.ClassMethodSummaries;
import soot.jimple.infoflow.methodSummary.data.summary.ClassSummaries;

public interface IMethodSummaryProvider
{

    public abstract Set getSupportedClasses();

    public abstract Set getAllClassesWithSummaries();

    public abstract boolean supportsClass(String s);

    public ClassMethodSummaries getMethodFlows(SootClass sootClass, String methodSubSignature)
    {
        return getMethodFlows(sootClass.getName(), methodSubSignature);
    }

    public abstract ClassMethodSummaries getMethodFlows(String s, String s1);

    public ClassMethodSummaries getMethodFlows(SootMethod method)
    {
        return getMethodFlows(method.getDeclaringClass(), method.getSubSignature());
    }

    public abstract ClassSummaries getMethodFlows(Set set, String s);

    public abstract ClassMethodSummaries getClassFlows(String s);

    public abstract boolean mayHaveSummaryForMethod(String s);

    public abstract ClassSummaries getSummaries();

    public abstract boolean isMethodExcluded(String s, String s1);
}
