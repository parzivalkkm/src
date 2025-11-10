// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryGeneratorFactory.java

package soot.jimple.infoflow.methodSummary.generator;

import soot.jimple.infoflow.InfoflowConfiguration;

// Referenced classes of package soot.jimple.infoflow.methodSummary.generator:
//            SummaryGenerator, SummaryGeneratorConfiguration

public class SummaryGeneratorFactory
{

    public SummaryGeneratorFactory()
    {
    }

    public SummaryGenerator initSummaryGenerator()
    {
        SummaryGenerator s = new SummaryGenerator();
        s.getConfig().getAccessPathConfiguration().setAccessPathLength(4);
        s.getConfig().getAccessPathConfiguration().setUseRecursiveAccessPaths(true);
        s.getConfig().setEnableExceptionTracking(true);
        s.getConfig().setImplicitFlowMode(soot.jimple.infoflow.InfoflowConfiguration.ImplicitFlowMode.NoImplicitFlows);
        s.getConfig().setFlowSensitiveAliasing(true);
        s.getConfig().setLoadFullJAR(true);
        s.getConfig().setSummarizeFullJAR(true);
        return s;
    }

    private final int accessPathLength = 4;
    private final boolean enableImplicitFlows = false;
    private final boolean enableExceptionTracking = true;
    private final boolean flowSensitiveAliasing = true;
    private final boolean useRecursiveAccessPaths = true;
    private final boolean loadFullJAR = true;
    private final boolean summarizeFullJAR = true;
}
