// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultSummaryConfig.java

package soot.jimple.infoflow.methodSummary;

import java.util.LinkedList;
import java.util.List;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.config.IInfoflowConfig;
import soot.jimple.infoflow.methodSummary.generator.SummaryGeneratorConfiguration;
import soot.options.Options;

public class DefaultSummaryConfig
    implements IInfoflowConfig
{

    public DefaultSummaryConfig()
    {
    }

    public void setSootOptions(Options options, InfoflowConfiguration config)
    {
        SummaryGeneratorConfiguration summaryConfig = (SummaryGeneratorConfiguration)config;
        List includeList = new LinkedList();
        includeList.add("java.lang.*");
        includeList.add("java.util.*");
        includeList.add("android.app.*");
        includeList.add("java.nio.charset.*");
        includeList.add("sun.util.*");
        includeList.add("sun.nio.cs.*");
        includeList.add("java.net.*");
        includeList.add("android.*");
        includeList.add("android.content.*");
        includeList.add("soot.*");
        options.set_no_bodies_for_excluded(true);
        options.set_allow_phantom_refs(true);
        options.set_include(includeList);
        if(summaryConfig.getWriteOutputFiles())
            options.set_output_format(1);
        else
            options.set_output_format(12);
        options.setPhaseOption("jb", "use-original-names:true");
        options.set_ignore_classpath_errors(true);
        options.set_process_multiple_dex(true);
        if(summaryConfig.getAndroidPlatformDir() != null)
            options.set_android_jars(summaryConfig.getAndroidPlatformDir());
    }
}
