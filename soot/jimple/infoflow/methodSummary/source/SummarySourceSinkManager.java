// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SummarySourceSinkManager.java

package soot.jimple.infoflow.methodSummary.source;

import com.google.common.cache.*;
import heros.solver.IDESolver;
import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.infoflow.InfoflowManager;
import soot.jimple.infoflow.data.AccessPath;
import soot.jimple.infoflow.data.AccessPathFactory;
import soot.jimple.infoflow.methodSummary.data.factory.SourceSinkFactory;
import soot.jimple.infoflow.solver.cfg.IInfoflowCFG;
import soot.jimple.infoflow.sourcesSinks.manager.*;

public class SummarySourceSinkManager
    implements ISourceSinkManager
{

    public SummarySourceSinkManager(String mSig, String parentClass, SourceSinkFactory sourceSinkFactory)
    {
        classToFields = IDESolver.DEFAULT_CACHE_BUILDER.build(new CacheLoader() {

            public Collection load(SootClass sc)
                throws Exception
            {
                List res = new LinkedList();
                List impler = Scene.v().getActiveHierarchy().getSuperclassesOfIncluding(method.getDeclaringClass());
                SootClass c;
                for(Iterator iterator = impler.iterator(); iterator.hasNext(); res.addAll(c.getFields()))
                    c = (SootClass)iterator.next();

                return res;
            }

            public volatile Object load(Object obj)
                throws Exception
            {
                return load((SootClass)obj);
            }

            final SummarySourceSinkManager this$0;

            
            {
                this.this$0 = SummarySourceSinkManager.this;
                super();
            }
        }
);
        debug = false;
        logger = LoggerFactory.getLogger(soot/jimple/infoflow/methodSummary/source/SummarySourceSinkManager);
        method = null;
        methodSig = mSig;
        this.parentClass = parentClass;
        this.sourceSinkFactory = sourceSinkFactory;
    }

    public SummarySourceSinkManager(SootMethod method, SourceSinkFactory sourceSinkFactory)
    {
        classToFields = IDESolver.DEFAULT_CACHE_BUILDER.build(new _cls1());
        debug = false;
        logger = LoggerFactory.getLogger(soot/jimple/infoflow/methodSummary/source/SummarySourceSinkManager);
        this.method = null;
        this.method = method;
        methodSig = null;
        parentClass = null;
        this.sourceSinkFactory = sourceSinkFactory;
    }

    public SourceInfo getSourceInfo(Stmt sCallSite, InfoflowManager manager)
    {
        SootMethod currentMethod = (SootMethod)manager.getICFG().getMethodOf(sCallSite);
        if(!isMethodToSummarize(currentMethod))
            return null;
        if(sCallSite instanceof DefinitionStmt)
        {
            DefinitionStmt jstmt = (DefinitionStmt)sCallSite;
            Value leftOp = jstmt.getLeftOp();
            Value rightOp = jstmt.getRightOp();
            if(rightOp instanceof ParameterRef)
            {
                ParameterRef pref = (ParameterRef)rightOp;
                logger.debug((new StringBuilder()).append("source: ").append(sCallSite).append(" ").append(currentMethod.getSignature()).toString());
                if(debug)
                    System.out.println((new StringBuilder()).append("source: ").append(sCallSite).append(" ").append(currentMethod.getSignature()).toString());
                return new SourceInfo(null, manager.getAccessPathFactory().createAccessPath(leftOp, true), Collections.singletonList(sourceSinkFactory.createParameterSource(pref.getIndex(), pref.getType().toString())));
            }
            if(rightOp instanceof ThisRef)
            {
                ThisRef tref = (ThisRef)rightOp;
                if(debug)
                    System.out.println((new StringBuilder()).append("source: (this)").append(sCallSite).append(" ").append(currentMethod.getSignature()).toString());
                return new SourceInfo(null, manager.getAccessPathFactory().createAccessPath(leftOp, true), Collections.singletonList(sourceSinkFactory.createThisSource(tref.getType().toString())));
            }
        }
        return null;
    }

    private boolean isMethodToSummarize(SootMethod currentMethod)
    {
        if(method == null)
            method = Scene.v().getMethod(methodSig);
        if(currentMethod == method)
            return true;
        else
            return parentClass != null && currentMethod.getDeclaringClass().getName().equals(parentClass) && currentMethod.getSubSignature().equals(method.getSubSignature());
    }

    public SinkInfo getSinkInfo(Stmt sCallSite, InfoflowManager manager, AccessPath sourceAP)
    {
        if(sourceAP != null)
            return null;
        SootMethod currentMethod = (SootMethod)manager.getICFG().getMethodOf(sCallSite);
        if(!isMethodToSummarize(currentMethod))
            return null;
        else
            return !(sCallSite instanceof ReturnStmt) && !(sCallSite instanceof ReturnVoidStmt) ? null : new SinkInfo(null);
    }

    public void initialize()
    {
    }

    public SourceSinkFactory getSourceSinkFactory()
    {
        return sourceSinkFactory;
    }

    protected final LoadingCache classToFields;
    private boolean debug;
    private final Logger logger;
    private final String methodSig;
    private final String parentClass;
    private final SourceSinkFactory sourceSinkFactory;
    private SootMethod method;

}
