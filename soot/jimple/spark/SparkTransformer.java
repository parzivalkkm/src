// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SparkTransformer.java

package soot.jimple.spark;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.spark.builder.ContextInsensitiveBuilder;
import soot.jimple.spark.geom.geomPA.GeomPointsTo;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.ondemand.DemandCSPointsTo;
import soot.jimple.spark.pag.AllocDotField;
import soot.jimple.spark.pag.AllocNode;
import soot.jimple.spark.pag.Node;
import soot.jimple.spark.pag.PAG;
import soot.jimple.spark.pag.PAG2HTML;
import soot.jimple.spark.pag.PAGDumper;
import soot.jimple.spark.pag.VarNode;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.spark.solver.EBBCollapser;
import soot.jimple.spark.solver.PropAlias;
import soot.jimple.spark.solver.PropCycle;
import soot.jimple.spark.solver.PropIter;
import soot.jimple.spark.solver.PropMerge;
import soot.jimple.spark.solver.PropWorklist;
import soot.jimple.spark.solver.Propagator;
import soot.jimple.spark.solver.SCCCollapser;
import soot.jimple.toolkits.callgraph.CallGraphBuilder;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.options.SparkOptions;
import soot.tagkit.*;
import soot.util.ArrayNumberer;
import soot.util.Chain;

public class SparkTransformer extends SceneTransformer
{

    public SparkTransformer(soot.Singletons.Global g)
    {
    }

    public static SparkTransformer v()
    {
        return G.v().soot_jimple_spark_SparkTransformer();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        SparkOptions opts = new SparkOptions(options);
        String output_dir = SourceLocator.v().getOutputDir();
        ContextInsensitiveBuilder b = new ContextInsensitiveBuilder();
        if(opts.pre_jimplify())
            b.preJimplify();
        if(opts.force_gc())
            doGC();
        Date startBuild = new Date();
        PAG pag = b.setup(opts);
        b.build();
        Date endBuild = new Date();
        reportTime("Pointer Assignment Graph", startBuild, endBuild);
        if(opts.force_gc())
            doGC();
        Date startTM = new Date();
        pag.getTypeManager().makeTypeMask();
        Date endTM = new Date();
        reportTime("Type masks", startTM, endTM);
        if(opts.force_gc())
            doGC();
        if(opts.verbose())
        {
            logger.debug((new StringBuilder()).append("VarNodes: ").append(pag.getVarNodeNumberer().size()).toString());
            logger.debug((new StringBuilder()).append("FieldRefNodes: ").append(pag.getFieldRefNodeNumberer().size()).toString());
            logger.debug((new StringBuilder()).append("AllocNodes: ").append(pag.getAllocNodeNumberer().size()).toString());
        }
        Date startSimplify = new Date();
        if(opts.simplify_sccs() && !opts.on_fly_cg() || opts.vta())
            (new SCCCollapser(pag, opts.ignore_types_for_sccs())).collapse();
        if(opts.simplify_offline() && !opts.on_fly_cg())
            (new EBBCollapser(pag)).collapse();
        pag.cleanUpMerges();
        Date endSimplify = new Date();
        reportTime("Pointer Graph simplified", startSimplify, endSimplify);
        if(opts.force_gc())
            doGC();
        PAGDumper dumper = null;
        if(opts.dump_pag() || opts.dump_solution())
            dumper = new PAGDumper(pag, output_dir);
        if(opts.dump_pag())
            dumper.dump();
        Date startProp = new Date();
        propagatePAG(opts, pag);
        Date endProp = new Date();
        reportTime("Propagation", startProp, endProp);
        reportTime("Solution found", startSimplify, endProp);
        if(opts.force_gc())
            doGC();
        if(!opts.on_fly_cg() || opts.vta())
        {
            CallGraphBuilder cgb = new CallGraphBuilder(pag);
            cgb.build();
        }
        if(opts.verbose())
            logger.debug((new StringBuilder()).append("[Spark] Number of reachable methods: ").append(Scene.v().getReachableMethods().size()).toString());
        if(opts.set_mass())
            findSetMass(pag);
        if(opts.dump_answer())
            (new ReachingTypeDumper(pag, output_dir)).dump();
        if(opts.dump_solution())
            dumper.dumpPointsToSets();
        if(opts.dump_html())
            (new PAG2HTML(pag, output_dir)).dump();
        Scene.v().setPointsToAnalysis(pag);
        if(opts.add_tags())
            addTags(pag);
        if(opts.geom_pta())
            if(opts.simplify_offline() || opts.simplify_sccs())
            {
                logger.debug("Please turn off the simplify-offline and simplify-sccs to run the geometric points-to analysis");
                logger.debug("Now, we keep the SPARK result for querying.");
            } else
            {
                GeomPointsTo geomPTA = (GeomPointsTo)pag;
                geomPTA.parametrize(endProp.getTime() - startSimplify.getTime());
                geomPTA.solve();
            }
        if(opts.cs_demand())
        {
            Date startOnDemand = new Date();
            soot.PointsToAnalysis onDemandAnalysis = DemandCSPointsTo.makeWithBudget(opts.traversal(), opts.passes(), opts.lazy_pts());
            Date endOndemand = new Date();
            reportTime("Initialized on-demand refinement-based context-sensitive analysis", startOnDemand, endOndemand);
            Scene.v().setPointsToAnalysis(onDemandAnalysis);
        }
    }

    protected void propagatePAG(SparkOptions opts, PAG pag)
    {
        Propagator propagator = null;
        switch(opts.propagator())
        {
        case 1: // '\001'
            propagator = new PropIter(pag);
            break;

        case 2: // '\002'
            propagator = new PropWorklist(pag);
            break;

        case 3: // '\003'
            propagator = new PropCycle(pag);
            break;

        case 4: // '\004'
            propagator = new PropMerge(pag);
            break;

        case 5: // '\005'
            propagator = new PropAlias(pag);
            break;

        default:
            throw new RuntimeException();

        case 6: // '\006'
            break;
        }
        if(propagator != null)
            propagator.propagate();
    }

    protected void addTags(PAG pag)
    {
        final Tag unknown = new StringTag("Untagged Spark node");
        final Map nodeToTag = pag.getNodeTags();
        for(Iterator iterator = Scene.v().getClasses().iterator(); iterator.hasNext();)
        {
            SootClass c = (SootClass)iterator.next();
            Iterator iterator1 = c.getMethods().iterator();
            while(iterator1.hasNext()) 
            {
                SootMethod m = (SootMethod)iterator1.next();
                if(m.isConcrete() && m.hasActiveBody())
                {
                    Iterator iterator2 = m.getActiveBody().getUnits().iterator();
                    while(iterator2.hasNext()) 
                    {
                        Unit u = (Unit)iterator2.next();
                        final Stmt s = (Stmt)u;
                        if(s instanceof DefinitionStmt)
                        {
                            Value lhs = ((DefinitionStmt)s).getLeftOp();
                            VarNode v = null;
                            if(lhs instanceof Local)
                                v = pag.findLocalVarNode(lhs);
                            else
                            if(lhs instanceof FieldRef)
                                v = pag.findGlobalVarNode(((FieldRef)lhs).getField());
                            if(v != null)
                            {
                                PointsToSetInternal p2set = v.getP2Set();
                                p2set.forall(new P2SetVisitor() {

                                    public final void visit(Node n)
                                    {
                                        addTag(s, n, nodeToTag, unknown);
                                    }

                                    final Stmt val$s;
                                    final Map val$nodeToTag;
                                    final Tag val$unknown;
                                    final SparkTransformer this$0;

            
            {
                this.this$0 = SparkTransformer.this;
                s = stmt;
                nodeToTag = map;
                unknown = tag;
                super();
            }
                                }
);
                                Node simpleSources[] = pag.simpleInvLookup(v);
                                Node anode[] = simpleSources;
                                int i = anode.length;
                                for(int j = 0; j < i; j++)
                                {
                                    Node element = anode[j];
                                    addTag(s, element, nodeToTag, unknown);
                                }

                                simpleSources = pag.allocInvLookup(v);
                                anode = simpleSources;
                                i = anode.length;
                                for(int k = 0; k < i; k++)
                                {
                                    Node element = anode[k];
                                    addTag(s, element, nodeToTag, unknown);
                                }

                                simpleSources = pag.loadInvLookup(v);
                                anode = simpleSources;
                                i = anode.length;
                                int l = 0;
                                while(l < i) 
                                {
                                    Node element = anode[l];
                                    addTag(s, element, nodeToTag, unknown);
                                    l++;
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    protected static void reportTime(String desc, Date start, Date end)
    {
        long time = end.getTime() - start.getTime();
        logger.debug((new StringBuilder()).append("[Spark] ").append(desc).append(" in ").append(time / 1000L).append(".").append((time / 100L) % 10L).append(" seconds.").toString());
    }

    protected static void doGC()
    {
        System.gc();
        System.gc();
        System.gc();
        System.gc();
        System.gc();
    }

    protected void addTag(Host h, Node n, Map nodeToTag, Tag unknown)
    {
        if(nodeToTag.containsKey(n))
            h.addTag((Tag)nodeToTag.get(n));
        else
            h.addTag(unknown);
    }

    protected void findSetMass(PAG pag)
    {
        int mass = 0;
        int varMass = 0;
        int adfs = 0;
        int scalars = 0;
        Iterator iterator = pag.getVarNodeNumberer().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            VarNode v = (VarNode)iterator.next();
            scalars++;
            PointsToSetInternal set = v.getP2Set();
            if(set != null)
                mass += set.size();
            if(set != null)
                varMass += set.size();
        } while(true);
        for(Iterator iterator1 = pag.allocSources().iterator(); iterator1.hasNext();)
        {
            AllocNode an = (AllocNode)iterator1.next();
            Iterator iterator3 = an.getFields().iterator();
            while(iterator3.hasNext()) 
            {
                AllocDotField adf = (AllocDotField)iterator3.next();
                PointsToSetInternal set = adf.getP2Set();
                if(set != null)
                    mass += set.size();
                if(set != null && set.size() > 0)
                    adfs++;
            }
        }

        logger.debug((new StringBuilder()).append("Set mass: ").append(mass).toString());
        logger.debug((new StringBuilder()).append("Variable mass: ").append(varMass).toString());
        logger.debug((new StringBuilder()).append("Scalars: ").append(scalars).toString());
        logger.debug((new StringBuilder()).append("adfs: ").append(adfs).toString());
        int deRefCounts[] = new int[30001];
        for(Iterator iterator2 = pag.getDereferences().iterator(); iterator2.hasNext();)
        {
            VarNode v = (VarNode)iterator2.next();
            PointsToSetInternal set = v.getP2Set();
            int size = 0;
            if(set != null)
                size = set.size();
            deRefCounts[size]++;
        }

        int total = 0;
        int ai[] = deRefCounts;
        int j = ai.length;
        for(int k = 0; k < j; k++)
        {
            int element = ai[k];
            total += element;
        }

        logger.debug((new StringBuilder()).append("Dereference counts BEFORE trimming (total = ").append(total).append("):").toString());
        for(int i = 0; i < deRefCounts.length; i++)
            if(deRefCounts[i] > 0)
                logger.debug((new StringBuilder()).append("").append(i).append(" ").append(deRefCounts[i]).append(" ").append(((double)deRefCounts[i] * 100D) / (double)total).append("%").toString());

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/SparkTransformer);

}
