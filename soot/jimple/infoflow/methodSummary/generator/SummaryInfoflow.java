// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryInfoflow.java

package soot.jimple.infoflow.methodSummary.generator;

import java.util.Collection;
import soot.jimple.infoflow.Infoflow;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.solver.IInfoflowSolver;
import soot.options.Options;

public class SummaryInfoflow extends Infoflow
{

    public SummaryInfoflow()
    {
        cachedManager = null;
    }

    public InfoflowManager getManager()
    {
        return manager != null ? manager : cachedManager;
    }

    protected void onTaintPropagationCompleted(IInfoflowSolver forwardSolver, IInfoflowSolver backwardSolver)
    {
        cachedManager = manager;
    }

    protected void initializeSoot(String appPath, String libPath, Collection classes)
    {
        this.libPath = libPath;
        super.initializeSoot(appPath, libPath, classes);
    }

    protected void initializeSoot(String appPath, String libPath, Collection classes, String extraSeed)
    {
        this.libPath = libPath;
        super.initializeSoot(appPath, libPath, classes, extraSeed);
    }

    protected void setSourcePrec()
    {
        if(libPath != null && libPath.toLowerCase().endsWith(".apk"))
            Options.v().set_src_prec(6);
        else
            super.setSourcePrec();
    }

    private InfoflowManager cachedManager;
    private String libPath;
}
