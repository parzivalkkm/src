// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConcurrentLazySummaryProvider.java

package soot.jimple.infoflow.methodSummary.data.provider;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;
import soot.jimple.infoflow.methodSummary.data.summary.ClassSummaries;
import soot.jimple.infoflow.methodSummary.data.summary.ConcurrentClassSummaries;

// Referenced classes of package soot.jimple.infoflow.methodSummary.data.provider:
//            LazySummaryProvider

public class ConcurrentLazySummaryProvider extends LazySummaryProvider
{

    public ConcurrentLazySummaryProvider(File source)
    {
        super(source);
    }

    public ConcurrentLazySummaryProvider(List files)
    {
        super(files);
    }

    public ConcurrentLazySummaryProvider(String folderInJar, Class parentClass)
        throws URISyntaxException, IOException
    {
        super(folderInJar, parentClass);
    }

    public ConcurrentLazySummaryProvider(String folderInJar)
        throws URISyntaxException, IOException
    {
        super(folderInJar);
    }

    protected ClassSummaries createClassSummaries()
    {
        return new ConcurrentClassSummaries();
    }
}
