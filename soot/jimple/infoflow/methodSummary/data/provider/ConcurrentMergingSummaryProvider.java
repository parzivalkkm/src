// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcurrentMergingSummaryProvider.java

package soot.jimple.infoflow.methodSummary.data.provider;

import soot.jimple.infoflow.methodSummary.data.summary.ClassSummaries;
import soot.jimple.infoflow.methodSummary.data.summary.ConcurrentClassSummaries;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.provider:
//            MergingSummaryProvider

public class ConcurrentMergingSummaryProvider extends MergingSummaryProvider
{

    public ConcurrentMergingSummaryProvider()
    {
    }

    protected ClassSummaries createClassSummaries()
    {
        return new ConcurrentClassSummaries();
    }
}
