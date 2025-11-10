// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IInfoflow.java

package soot.jimple.infoflow;

import java.util.*;
import soot.jimple.infoflow.config.IInfoflowConfig;
import soot.jimple.infoflow.data.pathBuilders.IPathBuilderFactory;
import soot.jimple.infoflow.entryPointCreators.IEntryPointCreator;
import soot.jimple.infoflow.handlers.ResultsAvailableHandler;
import soot.jimple.infoflow.handlers.TaintPropagationHandler;
import soot.jimple.infoflow.ipc.IIPCManager;
import soot.jimple.infoflow.nativeCallHandler.INativeCallHandler;
import soot.jimple.infoflow.problems.rules.IPropagationRuleManagerFactory;
import soot.jimple.infoflow.results.InfoflowResults;
import soot.jimple.infoflow.solver.memory.IMemoryManagerFactory;
import soot.jimple.infoflow.sourcesSinks.manager.ISourceSinkManager;
import soot.jimple.infoflow.taintWrappers.ITaintWrapperDataFlowAnalysis;
import soot.jimple.infoflow.threading.IExecutorFactory;

// Referenced classes of package soot.jimple.infoflow:
//            InfoflowConfiguration

public interface IInfoflow
    extends ITaintWrapperDataFlowAnalysis
{

    public abstract InfoflowConfiguration getConfig();

    public abstract void setConfig(InfoflowConfiguration infoflowconfiguration);

    public abstract void setNativeCallHandler(INativeCallHandler inativecallhandler);

    public abstract void setPreProcessors(Collection collection);

    public abstract void setPostProcessors(Collection collection);

    public abstract void computeInfoflow(String s, String s1, IEntryPointCreator ientrypointcreator, List list, List list1);

    public abstract void computeInfoflow(String s, String s1, Collection collection, Collection collection1, Collection collection2);

    public abstract void computeInfoflow(String s, String s1, String s2, Collection collection, Collection collection1);

    public abstract void computeInfoflow(String s, String s1, IEntryPointCreator ientrypointcreator, ISourceSinkManager isourcesinkmanager);

    public abstract void computeInfoflow(String s, String s1, String s2, ISourceSinkManager isourcesinkmanager);

    public abstract InfoflowResults getResults();

    public abstract boolean isResultAvailable();

    public abstract void setIPCManager(IIPCManager iipcmanager);

    public abstract void setSootConfig(IInfoflowConfig iinfoflowconfig);

    public abstract void setPathBuilderFactory(IPathBuilderFactory ipathbuilderfactory);

    public abstract Set getCollectedSources();

    public abstract Set getCollectedSinks();

    public abstract void addResultsAvailableHandler(ResultsAvailableHandler resultsavailablehandler);

    public abstract void removeResultsAvailableHandler(ResultsAvailableHandler resultsavailablehandler);

    public abstract void abortAnalysis();

    public abstract void setTaintPropagationHandler(TaintPropagationHandler taintpropagationhandler);

    public abstract void setBackwardsPropagationHandler(TaintPropagationHandler taintpropagationhandler);

    public abstract void setMemoryManagerFactory(IMemoryManagerFactory imemorymanagerfactory);

    public abstract void setExecutorFactory(IExecutorFactory iexecutorfactory);

    public abstract void setPropagationRuleManagerFactory(IPropagationRuleManagerFactory ipropagationrulemanagerfactory);
}
