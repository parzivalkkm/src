// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ResultsAvailableHandler.java

package soot.jimple.infoflow.handlers;

import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;

public interface ResultsAvailableHandler
{

    public abstract void onResultsAvailable(IInfoflowCFG iinfoflowcfg, InfoflowResults infoflowresults);
}
