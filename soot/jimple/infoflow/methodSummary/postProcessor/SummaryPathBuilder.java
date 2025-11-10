// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummaryPathBuilder.java

package soot.jimple.infoflow.methodSummary.postProcessor;

import java.util.*;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.collect.ConcurrentHashSet;
import soot.jimple.infoflow.collect.ConcurrentIdentityHashMultiMap;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.data.pathBuilders.ContextSensitivePathBuilder;
import soot.jimple.infoflow.methodSummary.util.AliasUtils;
import soot.jimple.infoflow.results.*;
import soot.jimple.infoflow.solver.executors.InterruptableExecutor;

// Referenced classes of package soot.jimple.infoflow.methodSummary.postProcessor:
//            SummaryPathBuilderContext, SummarySourceContextAndPath

class SummaryPathBuilder extends ContextSensitivePathBuilder
{
    public static class SummaryResultInfo
    {

        public SummarySourceInfo getSourceInfo()
        {
            return sourceInfo;
        }

        public ResultSinkInfo getSinkInfo()
        {
            return sinkInfo;
        }

        public String toString()
        {
            return (new StringBuilder()).append("Source: ").append(sourceInfo).append(" -> Sink: ").append(sinkInfo).toString();
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (sinkInfo != null ? sinkInfo.hashCode() : 0);
            result = 31 * result + (sourceInfo != null ? sourceInfo.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            SummaryResultInfo other = (SummaryResultInfo)obj;
            if(sinkInfo == null)
            {
                if(other.sinkInfo != null)
                    return false;
            } else
            if(!sinkInfo.equals(other.sinkInfo))
                return false;
            if(sourceInfo == null)
            {
                if(other.sourceInfo != null)
                    return false;
            } else
            if(!sourceInfo.equals(other.sourceInfo))
                return false;
            return true;
        }

        private final SummarySourceInfo sourceInfo;
        private final ResultSinkInfo sinkInfo;

        public SummaryResultInfo(SummarySourceInfo sourceInfo, ResultSinkInfo sinkInfo)
        {
            this.sourceInfo = sourceInfo;
            this.sinkInfo = sinkInfo;
        }
    }

    public static class SummarySourceInfo extends ResultSourceInfo
    {

        public int hashCode()
        {
            int prime = 31;
            int result = super.hashCode();
            result = 31 * result + (isAlias ? 1231 : '\u04D5');
            result = 31 * result + (sourceAP != null ? sourceAP.hashCode() : 0);
            result = 31 * result + (isInCallee ? 1231 : '\u04D5');
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(!super.equals(obj))
                return false;
            if(getClass() != obj.getClass())
                return false;
            SummarySourceInfo other = (SummarySourceInfo)obj;
            if(isAlias != other.isAlias)
                return false;
            if(sourceAP == null)
            {
                if(other.sourceAP != null)
                    return false;
            } else
            if(!sourceAP.equals(other.sourceAP))
                return false;
            return isInCallee == other.isInCallee;
        }

        public AccessPath getSourceAP()
        {
            return sourceAP;
        }

        public boolean getIsAlias()
        {
            return isAlias;
        }

        public boolean getIsInCallee()
        {
            return isInCallee;
        }

        private final AccessPath sourceAP;
        private final boolean isAlias;
        private final boolean isInCallee;

        public SummarySourceInfo()
        {
            sourceAP = null;
            isAlias = false;
            isInCallee = false;
        }

        public SummarySourceInfo(AccessPath source, Stmt context, Object userData, AccessPath sourceAP, boolean isAlias, boolean isInCallee)
        {
            super(null, source, context, userData, null, null);
            this.sourceAP = sourceAP;
            this.isAlias = isAlias;
            this.isInCallee = isInCallee;
        }
    }


    public SummaryPathBuilder(InfoflowManager manager)
    {
        super(manager);
        resultInfos = new ConcurrentHashSet();
        visitedAbstractions = Collections.newSetFromMap(new IdentityHashMap());
        context = new SummaryPathBuilderContext(manager.getTaintWrapper());
    }

    protected boolean checkForSource(Abstraction abs, SourceContextAndPath scap)
    {
        visitedAbstractions.add(abs);
        if(abs.getPredecessor() != null)
        {
            return false;
        } else
        {
            SummarySourceContextAndPath sscap = (SummarySourceContextAndPath)scap;
            SummarySourceInfo ssi = new SummarySourceInfo(abs.getSourceContext().getAccessPath(), abs.getSourceContext().getStmt(), abs.getSourceContext().getUserData(), sscap.getCurrentAccessPath(), sscap.getIsAlias(), !scap.isCallStackEmpty() || sscap.getDepth() != 0);
            ResultSinkInfo rsi = new ResultSinkInfo(null, scap.getAccessPath(), scap.getStmt());
            resultInfos.add(new SummaryResultInfo(ssi, rsi));
            return true;
        }
    }

    public void clear()
    {
        super.getResults().clear();
        resultInfos.clear();
        visitedAbstractions.clear();
        pathCache.clear();
    }

    public Set getResultInfos()
    {
        return resultInfos;
    }

    public InfoflowResults getResults()
    {
        throw new RuntimeException("Not implemented, use getResultInfos() instead");
    }

    protected Runnable getTaintPathTask(AbstractionAtSink abs)
    {
        SourceContextAndPath scap = new SummarySourceContextAndPath(manager, abs.getAbstraction().getAccessPath(), abs.getSinkStmt(), AliasUtils.canAccessPathHaveAliases(abs.getAbstraction().getAccessPath()), abs.getAbstraction().getAccessPath(), new ArrayList(), context);
        scap = scap.extendPath(abs.getAbstraction());
        if(scap != null && pathCache.put(abs.getAbstraction(), scap) && !checkForSource(abs.getAbstraction(), scap))
            return new soot.jimple.infoflow.data.pathBuilders.ContextSensitivePathBuilder.SourceFindingTask(this, abs.getAbstraction());
        else
            return null;
    }

    protected void onTaintPathsComputed()
    {
    }

    public void shutdown()
    {
        executor.shutdown();
    }

    private Set resultInfos;
    private Set visitedAbstractions;
    private final SummaryPathBuilderContext context;
}
