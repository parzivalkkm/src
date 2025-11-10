// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowResultPostProcessor.java

package soot.jimple.infoflow.methodSummary.postProcessor;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.*;
import soot.jimple.infoflow.methodSummary.data.factory.SourceSinkFactory;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSink;
import soot.jimple.infoflow.methodSummary.data.sourceSink.FlowSource;
import soot.jimple.infoflow.methodSummary.data.summary.*;
import soot.jimple.infoflow.methodSummary.generator.SummaryGeneratorConfiguration;
import soot.jimple.infoflow.methodSummary.generator.gaps.IGapManager;
import soot.jimple.infoflow.methodSummary.taintWrappers.AccessPathFragment;
import soot.jimple.infoflow.methodSummary.util.AliasUtils;
import soot.jimple.infoflow.results.ResultSinkInfo;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.util.SootMethodRepresentationParser;
import soot.util.MultiMap;

// Referenced classes of package soot.jimple.infoflow.methodSummary.postProcessor:
//            SummaryPathBuilder, SummaryFlowCompactor

public class InfoflowResultPostProcessor
{
    private static class FakeInfoflowManager extends InfoflowManager
    {

        protected FakeInfoflowManager(InfoflowConfiguration config)
        {
            super(config, null, null, null, null, null, null, null);
        }
    }


    public InfoflowResultPostProcessor(MultiMap collectedAbstractions, InfoflowManager manager, String m, SourceSinkFactory sourceSinkFactory, IGapManager gapManager)
    {
        this.collectedAbstractions = collectedAbstractions;
        this.manager = manager;
        method = m;
        this.sourceSinkFactory = sourceSinkFactory;
        this.gapManager = gapManager;
        config = (SummaryGeneratorConfiguration)manager.getConfig();
    }

    public InfoflowResultPostProcessor(MultiMap collectedAbstractions, InfoflowConfiguration config, String m, SourceSinkFactory sourceSinkFactory, IGapManager gapManager)
    {
        this.collectedAbstractions = collectedAbstractions;
        manager = new FakeInfoflowManager(config);
        method = m;
        this.sourceSinkFactory = sourceSinkFactory;
        this.gapManager = gapManager;
        this.config = (SummaryGeneratorConfiguration)config;
    }

    public MethodSummaries postProcess()
    {
        MethodSummaries summaries = new MethodSummaries();
        postProcess(summaries);
        return summaries;
    }

    public MethodSummaries postProcess(MethodSummaries flows)
    {
        logger.info("start processing {} infoflow abstractions for method {}", Integer.valueOf(collectedAbstractions.size()), method);
        SootMethod m = Scene.v().grabMethod(method);
        if(m == null)
            return MethodSummaries.EMPTY_SUMMARIES;
        int analyzedPaths = 0;
        int abstractionCount = 0;
        if(collectedAbstractions != null && !collectedAbstractions.isEmpty())
        {
            SummaryPathBuilder pathBuilder = new SummaryPathBuilder(manager);
            Iterator iterator = collectedAbstractions.keySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                Abstraction a = (Abstraction)iterator.next();
                if(a.getSourceContext() != null)
                {
                    Iterator iterator1 = collectedAbstractions.get(a).iterator();
                    while(iterator1.hasNext()) 
                    {
                        Stmt stmt = (Stmt)iterator1.next();
                        processFlowSource(flows, m, a.getAccessPath(), stmt, new SummaryPathBuilder.SummarySourceInfo(a.getAccessPath(), a.getCurrentStmt(), a.getSourceContext().getUserData(), a.getAccessPath(), isAliasedField(a.getAccessPath(), a.getSourceContext().getAccessPath(), a.getSourceContext().getStmt()), false));
                    }
                    continue;
                }
                pathBuilder.clear();
                pathBuilder.reset();
                pathBuilder.computeTaintPaths(Collections.singleton(new AbstractionAtSink(null, a, a.getCurrentStmt())));
                logger.info("Obtained {} source-to-sink connections.", Integer.valueOf(pathBuilder.getResultInfos().size()));
                for(Iterator iterator2 = collectedAbstractions.get(a).iterator(); iterator2.hasNext();)
                {
                    Stmt stmt = (Stmt)iterator2.next();
                    abstractionCount++;
                    Iterator iterator3 = pathBuilder.getResultInfos().iterator();
                    while(iterator3.hasNext()) 
                    {
                        SummaryPathBuilder.SummaryResultInfo si = (SummaryPathBuilder.SummaryResultInfo)iterator3.next();
                        AccessPath sourceAP = si.getSourceInfo().getAccessPath();
                        AccessPath sinkAP = si.getSinkInfo().getAccessPath();
                        Stmt sourceStmt = si.getSourceInfo().getStmt();
                        if(sourceAP == null || sinkAP == null)
                            throw new RuntimeException("Invalid access path");
                        boolean isAliasedField = gapManager.getGapForCall(sourceStmt) != null && isAliasedField(sinkAP, sourceAP, sourceStmt) && si.getSourceInfo().getIsAlias();
                        if(!sinkAP.equals(sourceAP) || isAliasedField)
                        {
                            processFlowSource(flows, m, sinkAP, stmt, si.getSourceInfo());
                            analyzedPaths++;
                        }
                    }
                }

                pathBuilder.clear();
            } while(true);
            pathBuilder.shutdown();
        }
        (new SummaryFlowCompactor(flows)).compact();
        if(config.getValidateResults())
            flows.validate();
        logger.info("Result processing finished, analyzed {} paths from {} stored abstractions", Integer.valueOf(analyzedPaths), Integer.valueOf(abstractionCount));
        return flows;
    }

    private boolean isAliasedField(AccessPath apAtSink, AccessPath apAtSource, Stmt sourceStmt)
    {
        return AliasUtils.canAccessPathHaveAliases(apAtSink);
    }

    private void processFlowSource(MethodSummaries flows, SootMethod m, AccessPath ap, Stmt stmt, SummaryPathBuilder.SummarySourceInfo sourceInfo)
    {
        Collection sources = (Collection)sourceInfo.getUserData();
        if(sources == null || sources.size() == 0)
            throw new RuntimeException("Link to source missing");
        Iterator iterator = sources.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            FlowSource flowSource = (FlowSource)iterator.next();
            if(flowSource != null)
            {
                AccessPath sourceAP = sourceInfo.getSourceAP();
                boolean isAlias = sourceInfo.getIsAlias();
                boolean isInCallee = sourceInfo.getIsInCallee();
                flowSource = sourceSinkFactory.createSource(flowSource.getType(), flowSource.getParameterIndex(), sourceAP, flowSource.getGap());
                if(manager.getICFG().isExitStmt(stmt))
                    processAbstractionAtReturn(flows, ap, m, flowSource, stmt, sourceAP, isAlias, isInCallee);
                else
                if(manager.getICFG().isCallStmt(stmt))
                    processAbstractionAtCall(flows, ap, flowSource, stmt, sourceAP, isAlias);
                else
                    throw new RuntimeException((new StringBuilder()).append("Invalid statement for flow termination: ").append(stmt).toString());
            }
        } while(true);
    }

    protected void processAbstractionAtCall(MethodSummaries flows, AccessPath apAtCall, FlowSource source, Stmt stmt, AccessPath sourceAP, boolean isAlias)
    {
        GapDefinition gd = gapManager.getGapForCall(stmt);
        if(gd == null)
            return;
        FlowSink sink = createFlowSinkAtCall(apAtCall, gd, stmt);
        if(sink != null)
            addFlow(source, sink, isAlias, flows);
    }

    protected FlowSink createFlowSinkAtCall(AccessPath apAtCall, GapDefinition gd, Stmt stmt)
    {
        if(apAtCall.isLocal() && (stmt.getInvokeExpr() instanceof InstanceInvokeExpr))
        {
            InstanceInvokeExpr iinv = (InstanceInvokeExpr)stmt.getInvokeExpr();
            Local baseLocal = (Local)iinv.getBase();
            if(baseLocal == apAtCall.getPlainValue())
                return sourceSinkFactory.createGapBaseObjectSink(gd, apAtCall.getBaseType());
        }
        for(int i = 0; i < stmt.getInvokeExpr().getArgCount(); i++)
        {
            soot.Value p = stmt.getInvokeExpr().getArg(i);
            if(apAtCall.getPlainValue() == p)
                return sourceSinkFactory.createParameterSink(i, apAtCall, gd);
        }

        if(apAtCall.getFieldCount() > 0 && (stmt.getInvokeExpr() instanceof InstanceInvokeExpr))
        {
            InstanceInvokeExpr iinv = (InstanceInvokeExpr)stmt.getInvokeExpr();
            if(apAtCall.getPlainValue() == iinv.getBase())
                return sourceSinkFactory.createFieldSink(apAtCall);
        }
        return null;
    }

    protected void processAbstractionAtReturn(MethodSummaries flows, AccessPath apAtReturn, SootMethod m, FlowSource source, Stmt stmt, AccessPath sourceAP, boolean isAlias, 
            boolean isInCallee)
    {
        if(stmt instanceof ReturnStmt)
        {
            ReturnStmt retStmt = (ReturnStmt)stmt;
            if(apAtReturn.getPlainValue() == retStmt.getOp())
            {
                FlowSink sink = sourceSinkFactory.createReturnSink(apAtReturn);
                addFlow(source, sink, isAlias, flows);
            }
        }
        if(!isInCallee && (!apAtReturn.isLocal() || apAtReturn.getTaintSubFields() || (apAtReturn.getBaseType() instanceof ArrayType)))
        {
            for(int i = 0; i < m.getParameterCount(); i++)
            {
                Local p = m.getActiveBody().getParameterLocal(i);
                if(apAtReturn.getPlainValue() == p)
                {
                    FlowSink sink = sourceSinkFactory.createParameterSink(i, apAtReturn);
                    addFlow(source, sink, isAlias, flows);
                }
            }

        }
        if(!m.isStatic() && apAtReturn.getPlainValue() == m.getActiveBody().getThisLocal())
        {
            FlowSink sink = sourceSinkFactory.createFieldSink(apAtReturn);
            addFlow(source, sink, isAlias, flows);
        }
        if(apAtReturn.isInstanceFieldRef())
        {
            Set referencedGaps = gapManager.getGapDefinitionsForLocalUse(apAtReturn.getPlainValue());
            if(referencedGaps != null && !referencedGaps.isEmpty())
            {
                FlowSink sink;
                for(Iterator iterator = referencedGaps.iterator(); iterator.hasNext(); addFlow(source, sink, isAlias, flows))
                {
                    GapDefinition gap = (GapDefinition)iterator.next();
                    sink = sourceSinkFactory.createFieldSink(apAtReturn, gap);
                }

            }
            referencedGaps = gapManager.getGapDefinitionsForLocalDef(apAtReturn.getPlainValue());
            if(referencedGaps != null && !referencedGaps.isEmpty())
            {
                FlowSink sink;
                for(Iterator iterator1 = referencedGaps.iterator(); iterator1.hasNext(); addFlow(source, sink, isAlias, flows))
                {
                    GapDefinition gap = (GapDefinition)iterator1.next();
                    sink = sourceSinkFactory.createReturnSink(apAtReturn, gap);
                }

            }
        }
    }

    private boolean isIdentityFlow(FlowSource source, FlowSink sink)
    {
        if(sink.isReturn())
            return false;
        if(sink.isField() && source.isParameter())
            return false;
        if(sink.isParameter() && (source.isField() || source.isThis()))
            return false;
        if(source.getGap() != sink.getGap())
            return false;
        if(sink.getParameterIndex() != source.getParameterIndex())
            return false;
        if(sink.getAccessPath() == null && source.getAccessPath() != null || sink.getAccessPath() != null && source.getAccessPath() == null)
            return false;
        AccessPathFragment sinkAccessPath = sink.getAccessPath();
        AccessPathFragment sourceAccessPath = source.getAccessPath();
        if(sinkAccessPath != null && sourceAccessPath != null)
        {
            if(sinkAccessPath.length() != sourceAccessPath.length())
                return false;
            for(int i = 0; i < sink.getAccessPath().length(); i++)
                if(!sourceAccessPath.getField(i).equals(sinkAccessPath.getField(i)))
                    return false;

        }
        return true;
    }

    protected void addFlow(FlowSource source, FlowSink sink, boolean isAlias, MethodSummaries summaries)
    {
        String methodSubSig = SootMethodRepresentationParser.v().parseSootMethodString(method).getSubSignature();
        if(isIdentityFlow(source, sink))
            return;
        MethodFlow mFlow = new MethodFlow(methodSubSig, source, sink, isAlias, Boolean.valueOf(true), Boolean.valueOf(false), Boolean.valueOf(false));
        if(summaries.addFlow(mFlow))
            debugMSG(source, sink, isAlias);
    }

    private void debugMSG(FlowSource source, FlowSink sink, boolean isAlias)
    {
        System.out.println((new StringBuilder()).append("\nmethod: ").append(method).toString());
        System.out.println((new StringBuilder()).append("source: ").append(source.toString()).toString());
        System.out.println((new StringBuilder()).append("sink  : ").append(sink.toString()).toString());
        System.out.println((new StringBuilder()).append("alias : ").append(isAlias).toString());
        GapDefinition gap = sink.getGap();
        if(gap != null)
            System.out.println((new StringBuilder()).append("gap : ").append(gap.getSignature()).toString());
        System.out.println("------------------------------------");
    }

    private final boolean DEBUG = true;
    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/methodSummary/postProcessor/InfoflowResultPostProcessor);
    protected final InfoflowManager manager;
    private final MultiMap collectedAbstractions;
    private final String method;
    protected final SourceSinkFactory sourceSinkFactory;
    private final IGapManager gapManager;
    private final SummaryGeneratorConfiguration config;

}
