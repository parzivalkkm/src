// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryPathBuilderContext.java

package soot.jimple.infoflow.methodSummary.postProcessor;

import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;

public class SummaryPathBuilderContext
{

    public SummaryPathBuilderContext(ITaintPropagationWrapper taintWrapper)
    {
        this.taintWrapper = taintWrapper;
    }

    public ITaintPropagationWrapper getTaintWrapper()
    {
        return taintWrapper;
    }

    private final ITaintPropagationWrapper taintWrapper;
}
