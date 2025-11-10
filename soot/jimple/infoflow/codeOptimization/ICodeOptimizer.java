// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ICodeOptimizer.java

package soot.jimple.infoflow.codeOptimization;

import java.util.Collection;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintPropagationWrapper;

public interface ICodeOptimizer
{

    public abstract void initialize(InfoflowConfiguration infoflowconfiguration);

    public abstract void run(InfoflowManager infoflowmanager, Collection collection, ISourceSinkManager isourcesinkmanager, ITaintPropagationWrapper itaintpropagationwrapper);
}
