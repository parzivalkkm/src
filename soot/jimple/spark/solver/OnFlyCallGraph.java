// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OnFlyCallGraph.java

package soot.jimple.spark.solver;

import java.util.Iterator;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.IntConstant;
import soot.jimple.NewArrayExpr;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.toolkits.callgraph.*;
import soot.options.Options;
import soot.util.queue.QueueReader;

public class OnFlyCallGraph
{

    public ReachableMethods reachableMethods()
    {
        return reachableMethods;
    }

    public CallGraph callGraph()
    {
        return callGraph;
    }

    public OnFlyCallGraph(PAG pag, boolean appOnly)
    {
        this.pag = pag;
        Scene.v().setCallGraph(callGraph);
        ContextManager cm = CallGraphBuilder.makeContextManager(callGraph);
        ofcgb = createOnFlyCallGraphBuilder(cm, reachableMethods, appOnly);
        reachablesReader = reachableMethods.listener();
        callEdges = cm.callGraph().listener();
    }

    protected OnFlyCallGraphBuilder createOnFlyCallGraphBuilder(ContextManager cm, ReachableMethods reachableMethods, boolean appOnly)
    {
        return new OnFlyCallGraphBuilder(cm, reachableMethods, appOnly);
    }

    public void build()
    {
        ofcgb.processReachables();
        processReachables();
        processCallEdges();
    }

    private void processReachables()
    {
        reachableMethods.update();
        while(reachablesReader.hasNext()) 
        {
            MethodOrMethodContext m = (MethodOrMethodContext)reachablesReader.next();
            MethodPAG mpag = MethodPAG.v(pag, m.method());
            try
            {
                mpag.build();
                continue;
            }
            catch(Exception e)
            {
                String msg = String.format("An error occurred while processing %s in callgraph", new Object[] {
                    mpag.getMethod()
                });
                if(Options.v().allow_cg_errors())
                    logger.error(msg, e);
                else
                    throw new RuntimeException(msg, e);
                mpag.addToPAG(m.context());
            }
        }
    }

    private void processCallEdges()
    {
        Edge e;
        for(; callEdges.hasNext(); pag.addCallTarget(e))
        {
            e = (Edge)callEdges.next();
            MethodPAG amp = MethodPAG.v(pag, e.tgt());
            amp.build();
            amp.addToPAG(e.tgtCtxt());
        }

    }

    public OnFlyCallGraphBuilder ofcgb()
    {
        return ofcgb;
    }

    public void updatedFieldRef(final AllocDotField df, PointsToSetInternal ptsi)
    {
        if(df.getField() != ArrayElement.v())
            return;
        if(ofcgb.wantArrayField(df))
            ptsi.forall(new P2SetVisitor() {

                public void visit(Node n)
                {
                    ofcgb.addInvokeArgType(df, null, n.getType());
                }

                final AllocDotField val$df;
                final OnFlyCallGraph this$0;

            
            {
                this.this$0 = OnFlyCallGraph.this;
                df = allocdotfield;
                super();
            }
            }
);
    }

    public void updatedNode(VarNode vn)
    {
        Object r = vn.getVariable();
        if(!(r instanceof Local))
            return;
        final Local receiver = (Local)r;
        final Context context = vn.context();
        PointsToSetInternal p2set = vn.getP2Set().getNewSet();
        if(ofcgb.wantTypes(receiver))
            p2set.forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    if(n instanceof AllocNode)
                        ofcgb.addType(receiver, context, n.getType(), (AllocNode)n);
                }

                final Local val$receiver;
                final Context val$context;
                final OnFlyCallGraph this$0;

            
            {
                this.this$0 = OnFlyCallGraph.this;
                receiver = local;
                context = context1;
                super();
            }
            }
);
        if(ofcgb.wantStringConstants(receiver))
            p2set.forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    if(n instanceof StringConstantNode)
                    {
                        String constant = ((StringConstantNode)n).getString();
                        ofcgb.addStringConstant(receiver, context, constant);
                    } else
                    {
                        ofcgb.addStringConstant(receiver, context, null);
                    }
                }

                final Local val$receiver;
                final Context val$context;
                final OnFlyCallGraph this$0;

            
            {
                this.this$0 = OnFlyCallGraph.this;
                receiver = local;
                context = context1;
                super();
            }
            }
);
        if(ofcgb.wantInvokeArg(receiver))
        {
            p2set.forall(new P2SetVisitor() {

                public void visit(Node n)
                {
                    if(n instanceof AllocNode)
                    {
                        AllocNode an = (AllocNode)n;
                        ofcgb.addInvokeArgDotField(receiver, pag.makeAllocDotField(an, ArrayElement.v()));
                        if(!$assertionsDisabled && !(an.getNewExpr() instanceof NewArrayExpr))
                            throw new AssertionError();
                        NewArrayExpr nae = (NewArrayExpr)an.getNewExpr();
                        if(!(nae.getSize() instanceof IntConstant))
                        {
                            ofcgb.setArgArrayNonDetSize(receiver, context);
                        } else
                        {
                            IntConstant sizeConstant = (IntConstant)nae.getSize();
                            ofcgb.addPossibleArgArraySize(receiver, sizeConstant.value, context);
                        }
                    }
                }

                static final boolean $assertionsDisabled = !soot/jimple/spark/solver/OnFlyCallGraph.desiredAssertionStatus();
                final Local val$receiver;
                final Context val$context;
                final OnFlyCallGraph this$0;


            
            {
                this.this$0 = OnFlyCallGraph.this;
                receiver = local;
                context = context1;
                super();
            }
            }
);
            Type ty;
            for(Iterator iterator = pag.reachingObjectsOfArrayElement(p2set).possibleTypes().iterator(); iterator.hasNext(); ofcgb.addInvokeArgType(receiver, context, ty))
                ty = (Type)iterator.next();

        }
    }

    public void mergedWith(Node node, Node node1)
    {
    }

    protected final OnFlyCallGraphBuilder ofcgb;
    protected final ReachableMethods reachableMethods = Scene.v().getReachableMethods();
    protected final QueueReader reachablesReader;
    protected final QueueReader callEdges;
    protected final CallGraph callGraph = Scene.v().internalMakeCallGraph();
    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/solver/OnFlyCallGraph);
    private PAG pag;


}
