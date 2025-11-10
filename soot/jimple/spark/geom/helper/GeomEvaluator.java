// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeomEvaluator.java

package soot.jimple.spark.geom.helper;

import java.io.PrintStream;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.spark.geom.dataRep.CgEdge;
import soot.jimple.spark.geom.geomPA.GeomPointsTo;
import soot.jimple.spark.geom.geomPA.IVarAbstraction;
import soot.jimple.spark.geom.utils.Histogram;
import soot.jimple.spark.geom.utils.ZArrayNumberer;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;
import soot.options.SparkOptions;

// Referenced classes of package soot.jimple.spark.geom.helper:
//            EvalResults

public class GeomEvaluator
{

    public GeomEvaluator(GeomPointsTo gpts, PrintStream ps)
    {
        ptsProvider = gpts;
        outputer = ps;
        evalRes = new EvalResults();
    }

    public void profileSparkBasicMetrics()
    {
        int n_legal_var = 0;
        int limits[] = {
            1, 5, 10, 25, 50, 75, 100
        };
        evalRes.pts_size_bar_spark = new Histogram(limits);
        Iterator iterator = ptsProvider.pointers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IVarAbstraction pn = (IVarAbstraction)iterator.next();
            Node var = pn.getWrappedNode();
            if(!ptsProvider.isExceptionPointer(var))
            {
                n_legal_var++;
                int size = var.getP2Set().size();
                evalRes.pts_size_bar_spark.addNumber(size);
                evalRes.total_spark_pts += size;
                if(size > evalRes.max_pts_spark)
                    evalRes.max_pts_spark = size;
            }
        } while(true);
        evalRes.avg_spark_pts = (double)evalRes.total_spark_pts / (double)n_legal_var;
    }

    public void profileGeomBasicMetrics(boolean testSpark)
    {
        int n_legal_var = 0;
        int n_alloc_dot_fields = 0;
        int limits[] = {
            1, 5, 10, 25, 50, 75, 100
        };
        evalRes.pts_size_bar_geom = new Histogram(limits);
        if(testSpark)
        {
            evalRes.total_spark_pts = 0L;
            evalRes.max_pts_spark = 0;
            evalRes.pts_size_bar_spark = new Histogram(limits);
        }
        Iterator iterator = ptsProvider.getAllReachableMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod sm = (SootMethod)iterator.next();
            if(sm.isConcrete())
            {
                if(!sm.hasActiveBody())
                    sm.retrieveActiveBody();
                evalRes.loc += sm.getActiveBody().getUnits().size();
            }
        } while(true);
        iterator = ptsProvider.pointers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IVarAbstraction pn = (IVarAbstraction)iterator.next();
            if(pn.hasPTResult())
            {
                pn = pn.getRepresentative();
                Node var = pn.getWrappedNode();
                if(!ptsProvider.isExceptionPointer(var))
                {
                    if(var instanceof AllocDotField)
                        n_alloc_dot_fields++;
                    n_legal_var++;
                    int size;
                    if(testSpark)
                    {
                        size = var.getP2Set().size();
                        evalRes.pts_size_bar_spark.addNumber(size);
                        evalRes.total_spark_pts += size;
                        if(size > evalRes.max_pts_spark)
                            evalRes.max_pts_spark = size;
                    }
                    size = pn.num_of_diff_objs();
                    evalRes.pts_size_bar_geom.addNumber(size);
                    evalRes.total_geom_ins_pts += size;
                    if(size > evalRes.max_pts_geom)
                        evalRes.max_pts_geom = size;
                }
            }
        } while(true);
        evalRes.avg_geom_ins_pts = (double)evalRes.total_geom_ins_pts / (double)n_legal_var;
        if(testSpark)
            evalRes.avg_spark_pts = (double)evalRes.total_spark_pts / (double)n_legal_var;
        outputer.println("");
        outputer.println("----------Statistical Result of geomPTA <Data Format: geomPTA (SPARK)>----------");
        outputer.printf("Lines of code (jimple): %.1fK\n", new Object[] {
            Double.valueOf((double)evalRes.loc / 1000D)
        });
        outputer.printf("Reachable Methods: %d (%d)\n", new Object[] {
            Integer.valueOf(ptsProvider.getNumberOfMethods()), Integer.valueOf(ptsProvider.getNumberOfSparkMethods())
        });
        outputer.printf("Reachable User Methods: %d (%d)\n", new Object[] {
            Integer.valueOf(ptsProvider.n_reach_user_methods), Integer.valueOf(ptsProvider.n_reach_spark_user_methods)
        });
        outputer.println((new StringBuilder()).append("#All Pointers: ").append(ptsProvider.getNumberOfPointers()).toString());
        outputer.println((new StringBuilder()).append("#Core Pointers: ").append(n_legal_var).append(", in which #AllocDot Fields: ").append(n_alloc_dot_fields).toString());
        outputer.printf("Total/Average Projected Points-to Tuples [core pointers]: %d (%d) / %.3f (%.3f) \n", new Object[] {
            Long.valueOf(evalRes.total_geom_ins_pts), Long.valueOf(evalRes.total_spark_pts), Double.valueOf(evalRes.avg_geom_ins_pts), Double.valueOf(evalRes.avg_spark_pts)
        });
        outputer.println((new StringBuilder()).append("The largest points-to set size [core pointers]: ").append(evalRes.max_pts_geom).append(" (").append(evalRes.max_pts_spark).append(")").toString());
        outputer.println();
        evalRes.pts_size_bar_geom.printResult(outputer, "Points-to Set Sizes Distribution [core pointers]:", evalRes.pts_size_bar_spark);
    }

    private void test_1cfa_call_graph(LocalVarNode vn, SootMethod caller, SootMethod callee_signature, Histogram ce_range)
    {
        IVarAbstraction pn = ptsProvider.findInternalNode(vn);
        if(pn == null)
            return;
        pn = pn.getRepresentative();
        Set tgts = new HashSet();
        Set set = pn.get_all_points_to_objects();
        LinkedList list = ptsProvider.getCallEdgesInto(ptsProvider.getIDFromSootMethod(caller));
        FastHierarchy hierarchy = Scene.v().getOrMakeFastHierarchy();
        for(Iterator it = list.iterator(); it.hasNext(); ce_range.addNumber(tgts.size()))
        {
            CgEdge p = (CgEdge)it.next();
            long l = p.map_offset;
            long r = l + ptsProvider.max_context_size_block[p.s];
            tgts.clear();
            Iterator iterator = set.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                AllocNode obj = (AllocNode)iterator.next();
                if(pn.pointer_interval_points_to(l, r, obj))
                {
                    Type t = obj.getType();
                    if(t != null)
                    {
                        if(t instanceof AnySubType)
                            t = ((AnySubType)t).getBase();
                        else
                        if(t instanceof ArrayType)
                            t = Scene.v().getObjectType();
                        try
                        {
                            tgts.add(hierarchy.resolveConcreteDispatch(((RefType)t).getSootClass(), callee_signature));
                        }
                        catch(Exception e)
                        {
                            logger.debug(e.getMessage(), e);
                        }
                    }
                }
            } while(true);
            tgts.remove(null);
        }

    }

    public void checkCallGraph()
    {
        int limits[] = {
            1, 2, 4, 8
        };
        evalRes.total_call_edges = new Histogram(limits);
        CallGraph cg = Scene.v().getCallGraph();
        Iterator iterator = ptsProvider.multiCallsites.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Stmt callsite = (Stmt)iterator.next();
            Iterator edges = cg.edgesOutOf(callsite);
            if(edges.hasNext())
            {
                evalRes.n_callsites++;
                Edge anyEdge = (Edge)edges.next();
                SootMethod src = anyEdge.src();
                if(ptsProvider.isReachableMethod(src) && ptsProvider.isValidMethod(src))
                {
                    CgEdge p = ptsProvider.getInternalEdgeFromSootEdge(anyEdge);
                    LocalVarNode vn = (LocalVarNode)p.base_var;
                    int edge_cnt = 1;
                    for(; edges.hasNext(); edges.next())
                        edge_cnt++;

                    evalRes.n_geom_call_edges += edge_cnt;
                    if(edge_cnt == 1)
                        evalRes.n_geom_solved_all++;
                    if(!src.isJavaLibraryMethod())
                    {
                        InvokeExpr ie = callsite.getInvokeExpr();
                        if(edge_cnt == 1)
                        {
                            evalRes.n_geom_solved_app++;
                            if(ptsProvider.getOpts().verbose())
                            {
                                outputer.println();
                                outputer.println("<<<<<<<<<   Additional Solved Call   >>>>>>>>>>");
                                outputer.println(src.toString());
                                outputer.println(ie.toString());
                            }
                        } else
                        {
                            Histogram call_edges = new Histogram(limits);
                            test_1cfa_call_graph(vn, src, ie.getMethod(), call_edges);
                            evalRes.total_call_edges.merge(call_edges);
                            call_edges = null;
                        }
                        evalRes.n_geom_user_edges += edge_cnt;
                        evalRes.n_user_callsites++;
                    }
                }
            }
        } while(true);
        ptsProvider.ps.println();
        ptsProvider.ps.println("--------> Virtual Callsites Evaluation <---------");
        ptsProvider.ps.printf("Total virtual callsites (app code): %d (%d)\n", new Object[] {
            Integer.valueOf(evalRes.n_callsites), Integer.valueOf(evalRes.n_user_callsites)
        });
        ptsProvider.ps.printf("Total virtual call edges (app code): %d (%d)\n", new Object[] {
            Integer.valueOf(evalRes.n_geom_call_edges), Integer.valueOf(evalRes.n_geom_user_edges)
        });
        ptsProvider.ps.printf("Virtual callsites additionally solved by geomPTA compared to SPARK (app code) = %d (%d)\n", new Object[] {
            Integer.valueOf(evalRes.n_geom_solved_all), Integer.valueOf(evalRes.n_geom_solved_app)
        });
        evalRes.total_call_edges.printResult(ptsProvider.ps, "Testing of unsolved callsites on 1-CFA call graph: ");
        if(ptsProvider.getOpts().verbose())
            ptsProvider.outputNotEvaluatedMethods();
    }

    public void checkAliasAnalysis()
    {
        Set access_expr = new HashSet();
        ArrayList al = new ArrayList();
        Value values[] = new Value[2];
        for(Iterator iterator = ptsProvider.getAllReachableMethods().iterator(); iterator.hasNext();)
        {
            SootMethod sm = (SootMethod)iterator.next();
            if(!sm.isJavaLibraryMethod() && sm.isConcrete())
            {
                if(!sm.hasActiveBody())
                    sm.retrieveActiveBody();
                if(ptsProvider.isValidMethod(sm))
                {
                    Iterator stmts = sm.getActiveBody().getUnits().iterator();
                    while(stmts.hasNext()) 
                    {
                        Stmt st = (Stmt)stmts.next();
                        if(st instanceof AssignStmt)
                        {
                            AssignStmt a = (AssignStmt)st;
                            values[0] = a.getLeftOp();
                            values[1] = a.getRightOp();
                            Value avalue[] = values;
                            int k = avalue.length;
                            int l = 0;
                            while(l < k) 
                            {
                                Value v = avalue[l];
                                if(v instanceof InstanceFieldRef)
                                {
                                    InstanceFieldRef ifr = (InstanceFieldRef)v;
                                    SootField field = ifr.getField();
                                    if(field.getType() instanceof RefType)
                                    {
                                        LocalVarNode vn = ptsProvider.findLocalVarNode((Local)ifr.getBase());
                                        if(vn != null && !ptsProvider.isExceptionPointer(vn))
                                        {
                                            IVarAbstraction pn = ptsProvider.findInternalNode(vn);
                                            if(pn != null)
                                            {
                                                pn = pn.getRepresentative();
                                                if(pn.hasPTResult())
                                                    access_expr.add(pn);
                                            }
                                        }
                                    }
                                }
                                l++;
                            }
                        }
                    }
                }
            }
        }

        access_expr.remove(null);
        al.addAll(access_expr);
        access_expr = null;
        Date begin = new Date();
        int size = al.size();
        for(int i = 0; i < size; i++)
        {
            IVarAbstraction pn = (IVarAbstraction)al.get(i);
            VarNode n1 = (VarNode)pn.getWrappedNode();
            for(int j = i + 1; j < size; j++)
            {
                IVarAbstraction qn = (IVarAbstraction)al.get(j);
                VarNode n2 = (VarNode)qn.getWrappedNode();
                if(pn.heap_sensitive_intersection(qn))
                    evalRes.n_hs_alias++;
                if(n1.getP2Set().hasNonEmptyIntersection(n2.getP2Set()))
                    evalRes.n_hi_alias++;
            }

        }

        evalRes.n_alias_pairs = (size * (size - 1)) / 2;
        Date end = new Date();
        ptsProvider.ps.println();
        ptsProvider.ps.println("--------> Alias Pairs Evaluation <---------");
        ptsProvider.ps.println((new StringBuilder()).append("Number of pointer pairs in app code: ").append(evalRes.n_alias_pairs).toString());
        ptsProvider.ps.printf("Heap sensitive alias pairs (by Geom): %d, Percentage = %.3f%%\n", new Object[] {
            Long.valueOf(evalRes.n_hs_alias), Double.valueOf(((double)evalRes.n_hs_alias / (double)evalRes.n_alias_pairs) * 100D)
        });
        ptsProvider.ps.printf("Heap insensitive alias pairs (by SPARK): %d, Percentage = %.3f%%\n", new Object[] {
            Long.valueOf(evalRes.n_hi_alias), Double.valueOf(((double)evalRes.n_hi_alias / (double)evalRes.n_alias_pairs) * 100D)
        });
        ptsProvider.ps.printf("Using time: %dms \n", new Object[] {
            Long.valueOf(end.getTime() - begin.getTime())
        });
        ptsProvider.ps.println();
    }

    public void checkCastsSafety()
    {
        for(Iterator iterator = ptsProvider.getAllReachableMethods().iterator(); iterator.hasNext();)
        {
            SootMethod sm = (SootMethod)iterator.next();
            if(!sm.isJavaLibraryMethod() && sm.isConcrete())
            {
                if(!sm.hasActiveBody())
                    sm.retrieveActiveBody();
                if(ptsProvider.isValidMethod(sm))
                {
                    Iterator stmts = sm.getActiveBody().getUnits().iterator();
                    while(stmts.hasNext()) 
                    {
                        Stmt st = (Stmt)stmts.next();
                        if(st instanceof AssignStmt)
                        {
                            Value rhs = ((AssignStmt)st).getRightOp();
                            Value lhs = ((AssignStmt)st).getLeftOp();
                            if((rhs instanceof CastExpr) && (lhs.getType() instanceof RefLikeType))
                            {
                                Value v = ((CastExpr)rhs).getOp();
                                VarNode node = ptsProvider.findLocalVarNode(v);
                                if(node != null)
                                {
                                    IVarAbstraction pn = ptsProvider.findInternalNode(node);
                                    if(pn != null)
                                    {
                                        pn = pn.getRepresentative();
                                        if(pn.hasPTResult())
                                        {
                                            evalRes.total_casts++;
                                            final Type targetType = (RefLikeType)((CastExpr)rhs).getCastType();
                                            solved = true;
                                            Set set = pn.get_all_points_to_objects();
                                            Iterator iterator1 = set.iterator();
                                            do
                                            {
                                                if(!iterator1.hasNext())
                                                    break;
                                                AllocNode obj = (AllocNode)iterator1.next();
                                                solved = ptsProvider.castNeverFails(obj.getType(), targetType);
                                            } while(solved);
                                            if(solved)
                                                evalRes.geom_solved_casts++;
                                            solved = true;
                                            node.getP2Set().forall(new P2SetVisitor() {

                                                public void visit(Node arg0)
                                                {
                                                    if(!solved)
                                                    {
                                                        return;
                                                    } else
                                                    {
                                                        solved = ptsProvider.castNeverFails(arg0.getType(), targetType);
                                                        return;
                                                    }
                                                }

                                                final Type val$targetType;
                                                final GeomEvaluator this$0;

            
            {
                this.this$0 = GeomEvaluator.this;
                targetType = type;
                super();
            }
                                            }
);
                                            if(solved)
                                                evalRes.spark_solved_casts++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        ptsProvider.ps.println();
        ptsProvider.ps.println("-----------> Static Casts Safety Evaluation <------------");
        ptsProvider.ps.println((new StringBuilder()).append("Total casts (app code): ").append(evalRes.total_casts).toString());
        ptsProvider.ps.println((new StringBuilder()).append("Safe casts: Geom = ").append(evalRes.geom_solved_casts).append(", SPARK = ").append(evalRes.spark_solved_casts).toString());
    }

    public void estimateHeapDefuseGraph()
    {
        Map defUseCounterForGeom = new HashMap();
        final Map defUseCounterForSpark = new HashMap();
        Date begin = new Date();
        for(Iterator iterator = ptsProvider.getAllReachableMethods().iterator(); iterator.hasNext();)
        {
            SootMethod sm = (SootMethod)iterator.next();
            if(!sm.isJavaLibraryMethod() && sm.isConcrete())
            {
                if(!sm.hasActiveBody())
                    sm.retrieveActiveBody();
                if(ptsProvider.isValidMethod(sm))
                {
                    Iterator stmts = sm.getActiveBody().getUnits().iterator();
                    while(stmts.hasNext()) 
                    {
                        Stmt st = (Stmt)stmts.next();
                        if(st instanceof AssignStmt)
                        {
                            AssignStmt a = (AssignStmt)st;
                            final Value lValue = a.getLeftOp();
                            Value rValue = a.getRightOp();
                            InstanceFieldRef ifr = null;
                            if(lValue instanceof InstanceFieldRef)
                                ifr = (InstanceFieldRef)lValue;
                            else
                            if(rValue instanceof InstanceFieldRef)
                                ifr = (InstanceFieldRef)rValue;
                            if(ifr != null)
                            {
                                final SootField field = ifr.getField();
                                LocalVarNode vn = ptsProvider.findLocalVarNode((Local)ifr.getBase());
                                if(vn != null)
                                {
                                    IVarAbstraction pn = ptsProvider.findInternalNode(vn);
                                    if(pn != null)
                                    {
                                        pn = pn.getRepresentative();
                                        if(pn.hasPTResult())
                                        {
                                            vn.getP2Set().forall(new P2SetVisitor() {

                                                public void visit(Node n)
                                                {
                                                    IVarAbstraction padf = ptsProvider.findAndInsertInstanceField((AllocNode)n, field);
                                                    AllocDotField adf = (AllocDotField)padf.getWrappedNode();
                                                    int defUseUnit[] = (int[])defUseCounterForSpark.get(adf);
                                                    if(defUseUnit == null)
                                                    {
                                                        defUseUnit = new int[2];
                                                        defUseCounterForSpark.put(adf, defUseUnit);
                                                    }
                                                    if(lValue instanceof InstanceFieldRef)
                                                        defUseUnit[0]++;
                                                    else
                                                        defUseUnit[1]++;
                                                }

                                                final SootField val$field;
                                                final Map val$defUseCounterForSpark;
                                                final Value val$lValue;
                                                final GeomEvaluator this$0;

            
            {
                this.this$0 = GeomEvaluator.this;
                field = sootfield;
                defUseCounterForSpark = map;
                lValue = value;
                super();
            }
                                            }
);
                                            Set objsSet = pn.get_all_points_to_objects();
                                            Iterator iterator3 = objsSet.iterator();
                                            while(iterator3.hasNext()) 
                                            {
                                                AllocNode obj = (AllocNode)iterator3.next();
                                                IVarAbstraction padf = ptsProvider.findAndInsertInstanceField(obj, field);
                                                int defUseUnit[] = (int[])defUseCounterForGeom.get(padf);
                                                if(defUseUnit == null)
                                                {
                                                    defUseUnit = new int[2];
                                                    defUseCounterForGeom.put(padf, defUseUnit);
                                                }
                                                if(lValue instanceof InstanceFieldRef)
                                                    defUseUnit[0]++;
                                                else
                                                    defUseUnit[1]++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        for(Iterator iterator1 = defUseCounterForSpark.values().iterator(); iterator1.hasNext();)
        {
            int defUseUnit[] = (int[])iterator1.next();
            evalRes.n_spark_du_pairs += (long)defUseUnit[0] * (long)defUseUnit[1];
        }

        for(Iterator iterator2 = defUseCounterForGeom.values().iterator(); iterator2.hasNext();)
        {
            int defUseUnit[] = (int[])iterator2.next();
            evalRes.n_geom_du_pairs += (long)defUseUnit[0] * (long)defUseUnit[1];
        }

        Date end = new Date();
        ptsProvider.ps.println();
        ptsProvider.ps.println("-----------> Heap Def Use Graph Evaluation <------------");
        ptsProvider.ps.println((new StringBuilder()).append("The edges in the heap def-use graph is (by Geom): ").append(evalRes.n_geom_du_pairs).toString());
        ptsProvider.ps.println((new StringBuilder()).append("The edges in the heap def-use graph is (by Spark): ").append(evalRes.n_spark_du_pairs).toString());
        ptsProvider.ps.printf("Using time: %dms \n", new Object[] {
            Long.valueOf(end.getTime() - begin.getTime())
        });
        ptsProvider.ps.println();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/geom/helper/GeomEvaluator);
    private GeomPointsTo ptsProvider;
    private PrintStream outputer;
    private EvalResults evalRes;
    private boolean solved;




}
