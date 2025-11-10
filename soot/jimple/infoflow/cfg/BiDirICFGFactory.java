// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BiDirICFGFactory.java

package soot.jimple.infoflow.cfg;

import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;

public interface BiDirICFGFactory
{

    public abstract IInfoflowCFG buildBiDirICFG(soot.jimple.infoflow.InfoflowConfiguration.CallgraphAlgorithm callgraphalgorithm, boolean flag);
}
