// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IClassSummaryHandler.java

package soot.jimple.infoflow.methodSummary.generator;

import soot.jimple.infoflow.methodSummary.data.summary.ClassMethodSummaries;
import soot.jimple.infoflow.methodSummary.data.summary.MethodSummaries;

public interface IClassSummaryHandler
{

    public abstract boolean onBeforeAnalyzeClass(String s);

    public abstract void onMethodFinished(String s, MethodSummaries methodsummaries);

    public abstract void onClassFinished(ClassMethodSummaries classmethodsummaries);
}
