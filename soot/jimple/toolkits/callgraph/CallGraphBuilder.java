// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallGraphBuilder.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.IntConstant;
import soot.jimple.NewArrayExpr;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.toolkits.pointer.DumbPointerAnalysis;
import soot.util.LargeNumberedMap;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            ReachableMethods, OnFlyCallGraphBuilder, ContextInsensitiveContextManager, CallGraph, 
//            ContextManager

public class CallGraphBuilder
{

    public CallGraphBuilder()
    {
        logger.warn("using incomplete callgraph containing only application classes.");
        pa = DumbPointerAnalysis.v();
        cg = Scene.v().internalMakeCallGraph();
        Scene.v().setCallGraph(cg);
        List entryPoints = new ArrayList();
        entryPoints.addAll(EntryPoints.v().methodsOfApplicationClasses());
        entryPoints.addAll(EntryPoints.v().implicit());
        reachables = new ReachableMethods(cg, entryPoints);
        ofcgb = new OnFlyCallGraphBuilder(new ContextInsensitiveContextManager(cg), reachables, true);
    }

    public CallGraphBuilder(PointsToAnalysis pa)
    {
        this.pa = pa;
        cg = Scene.v().internalMakeCallGraph();
        Scene.v().setCallGraph(cg);
        reachables = Scene.v().getReachableMethods();
        ofcgb = createCGBuilder(makeContextManager(cg), reachables);
    }

    protected OnFlyCallGraphBuilder createCGBuilder(ContextManager cm, ReachableMethods reachables2)
    {
        return new OnFlyCallGraphBuilder(cm, reachables);
    }

    public CallGraph getCallGraph()
    {
        return cg;
    }

    public ReachableMethods reachables()
    {
        return reachables;
    }

    public static ContextManager makeContextManager(CallGraph cg)
    {
        return new ContextInsensitiveContextManager(cg);
    }

    public void build()
    {
        QueueReader worklist = reachables.listener();
        MethodOrMethodContext momc;
        do
        {
            ofcgb.processReachables();
            reachables.update();
            if(!worklist.hasNext())
                break;
            momc = (MethodOrMethodContext)worklist.next();
        } while(process(momc));
    }

    protected boolean process(MethodOrMethodContext momc)
    {
        processReceivers(momc);
        processBases(momc);
        processArrays(momc);
        processStringConstants(momc);
        return true;
    }

    protected void processStringConstants(MethodOrMethodContext momc)
    {
        List stringConstants = (List)ofcgb.methodToStringConstants().get(momc.method());
        if(stringConstants != null)
        {
            for(Iterator iterator = stringConstants.iterator(); iterator.hasNext();)
            {
                Local stringConstant = (Local)iterator.next();
                Collection possibleStringConstants = pa.reachingObjects(stringConstant).possibleStringConstants();
                if(possibleStringConstants == null)
                {
                    ofcgb.addStringConstant(stringConstant, momc.context(), null);
                } else
                {
                    Iterator iterator1 = possibleStringConstants.iterator();
                    while(iterator1.hasNext()) 
                    {
                        String constant = (String)iterator1.next();
                        ofcgb.addStringConstant(stringConstant, momc.context(), constant);
                    }
                }
            }

        }
    }

    protected void processArrays(final MethodOrMethodContext momc)
    {
        List argArrays = (List)ofcgb.methodToInvokeBases().get(momc.method());
        if(argArrays != null)
        {
            for(Iterator iterator = argArrays.iterator(); iterator.hasNext();)
            {
                final Local argArray = (Local)iterator.next();
                PointsToSet pts = pa.reachingObjects(argArray);
                if(pts instanceof PointsToSetInternal)
                {
                    PointsToSetInternal ptsi = (PointsToSetInternal)pts;
                    ptsi.forall(new P2SetVisitor() {

                        public void visit(Node n)
                        {
                            if(!$assertionsDisabled && !(n instanceof AllocNode))
                                throw new AssertionError();
                            AllocNode an = (AllocNode)n;
                            Object newExpr = an.getNewExpr();
                            ofcgb.addInvokeArgDotField(argArray, an.dot(ArrayElement.v()));
                            if(newExpr instanceof NewArrayExpr)
                            {
                                NewArrayExpr nae = (NewArrayExpr)newExpr;
                                Value size = nae.getSize();
                                if(size instanceof IntConstant)
                                {
                                    IntConstant arrSize = (IntConstant)size;
                                    ofcgb.addPossibleArgArraySize(argArray, arrSize.value, momc.context());
                                } else
                                {
                                    ofcgb.setArgArrayNonDetSize(argArray, momc.context());
                                }
                            }
                        }

                        static final boolean $assertionsDisabled = !soot/jimple/toolkits/callgraph/CallGraphBuilder.desiredAssertionStatus();
                        final Local val$argArray;
                        final MethodOrMethodContext val$momc;
                        final CallGraphBuilder this$0;


            
            {
                this.this$0 = CallGraphBuilder.this;
                argArray = local;
                momc = methodormethodcontext;
                super();
            }
                    }
);
                }
                Iterator iterator1 = pa.reachingObjectsOfArrayElement(pts).possibleTypes().iterator();
                while(iterator1.hasNext()) 
                {
                    Type t = (Type)iterator1.next();
                    ofcgb.addInvokeArgType(argArray, momc.context(), t);
                }
            }

        }
    }

    protected void processBases(MethodOrMethodContext momc)
    {
        List bases = (List)ofcgb.methodToInvokeArgs().get(momc.method());
        if(bases != null)
        {
            for(Iterator iterator = bases.iterator(); iterator.hasNext();)
            {
                Local base = (Local)iterator.next();
                Iterator iterator1 = pa.reachingObjects(base).possibleTypes().iterator();
                while(iterator1.hasNext()) 
                {
                    Type ty = (Type)iterator1.next();
                    ofcgb.addBaseType(base, momc.context(), ty);
                }
            }

        }
    }

    protected void processReceivers(MethodOrMethodContext momc)
    {
        List receivers = (List)ofcgb.methodToReceivers().get(momc.method());
        if(receivers != null)
        {
            for(Iterator iterator = receivers.iterator(); iterator.hasNext();)
            {
                Local receiver = (Local)iterator.next();
                Iterator iterator1 = pa.reachingObjects(receiver).possibleTypes().iterator();
                while(iterator1.hasNext()) 
                {
                    Type type = (Type)iterator1.next();
                    ofcgb.addType(receiver, momc.context(), type, null);
                }
            }

        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/callgraph/CallGraphBuilder);
    private final PointsToAnalysis pa;
    private final ReachableMethods reachables;
    private final OnFlyCallGraphBuilder ofcgb;
    private final CallGraph cg;


}
