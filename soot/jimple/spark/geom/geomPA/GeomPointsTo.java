// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeomPointsTo.java

package soot.jimple.spark.geom.geomPA;

import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.InstanceInvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.spark.geom.dataRep.CgEdge;
import soot.jimple.spark.geom.dataRep.PlainConstraint;
import soot.jimple.spark.geom.geomE.FullSensitiveNodeGenerator;
import soot.jimple.spark.geom.heapinsE.HeapInsNodeGenerator;
import soot.jimple.spark.geom.helper.GeomEvaluator;
import soot.jimple.spark.geom.ptinsE.PtInsNodeGenerator;
import soot.jimple.spark.geom.utils.SootInfo;
import soot.jimple.spark.geom.utils.ZArrayNumberer;
import soot.jimple.spark.internal.TypeManager;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.*;
import soot.jimple.toolkits.callgraph.*;
import soot.options.SparkOptions;
import soot.toolkits.scalar.Pair;
import soot.util.ArrayNumberer;
import soot.util.MultiMap;
import soot.util.queue.ChunkedQueue;
import soot.util.queue.QueueReader;

// Referenced classes of package soot.jimple.spark.geom.geomPA:
//            FIFO_Worklist, PQ_Worklist, Constants, IVarAbstraction, 
//            OfflineProcessor, IWorklist, IEncodingBroker, Parameters, 
//            IFigureManager

public class GeomPointsTo extends PAG
{

    public GeomPointsTo(SparkOptions opts)
    {
        super(opts);
        worklist = null;
        nodeGenerator = null;
        typeManager = null;
        offlineProcessor = null;
        consG = null;
        pointers = null;
        allocations = null;
        constraints = null;
        thread_run_callsites = null;
        multiCallsites = null;
        dump_dir = null;
        ps = null;
        validMethods = null;
        obsoletedEdges = null;
        rev_call_graph = null;
        queue_cg = null;
        func2int = null;
        int2func = null;
        edgeMapping = null;
        hasTransformed = false;
        hasExecuted = false;
        ddPrepared = false;
    }

    public String toString()
    {
        return "Geometric Points-To Analysis";
    }

    private void prepareContainers()
    {
        consG = new HashMap(39341);
        pointers = new ZArrayNumberer(25771);
        allocations = new ZArrayNumberer();
        constraints = new ZArrayNumberer(25771);
        thread_run_callsites = new HashSet(251);
        multiCallsites = new HashSet(251);
        queue_cg = new LinkedList();
        func2int = new HashMap(5011);
        int2func = new HashMap(5011);
        edgeMapping = new HashMap(19763);
        consG.clear();
        constraints.clear();
        func2int.clear();
        edgeMapping.clear();
    }

    public void parametrize(double spark_run_time)
    {
        int solver_encoding = opts.geom_encoding();
        if(solver_encoding == 1)
            nodeGenerator = new FullSensitiveNodeGenerator();
        else
        if(solver_encoding == 2)
            nodeGenerator = new HeapInsNodeGenerator();
        else
        if(solver_encoding == 3)
            nodeGenerator = new PtInsNodeGenerator();
        String encoding_name = nodeGenerator.getSignature();
        if(encoding_name == null)
            throw new RuntimeException("No encoding given for geometric points-to analysis.");
        if(nodeGenerator == null)
            throw new RuntimeException((new StringBuilder()).append("The encoding ").append(encoding_name).append(" is unavailable for geometric points-to analysis.").toString());
        switch(opts.geom_worklist())
        {
        case 2: // '\002'
            worklist = new FIFO_Worklist();
            break;

        case 1: // '\001'
            worklist = new PQ_Worklist();
            break;
        }
        dump_dir = opts.geom_dump_verbose();
        File dir = null;
        if(!dump_dir.isEmpty())
        {
            dir = new File(dump_dir);
            if(!dir.exists())
                dir.mkdirs();
            File log_file = new File(dump_dir, (new StringBuilder()).append(encoding_name).append(opts.geom_blocking() ? "_blocked" : "_unblocked").append("_frac").append(opts.geom_frac_base()).append("_runs").append(opts.geom_runs()).append("_log.txt").toString());
            try
            {
                ps = new PrintStream(log_file);
                logger.debug((new StringBuilder()).append("[Geom] Analysis log can be found in: ").append(log_file.toString()).toString());
            }
            catch(FileNotFoundException e)
            {
                String msg = (new StringBuilder()).append("[Geom] The dump file: ").append(log_file.toString()).append(" cannot be created. Abort.").toString();
                logger.debug((new StringBuilder()).append("").append(msg).toString());
                throw new RuntimeException(msg, e);
            }
        } else
        {
            ps = G.v().out;
        }
        String method_verify_file = opts.geom_verify_name();
        if(method_verify_file != null)
            try
            {
                FileReader fr = new FileReader(method_verify_file);
                Scanner fin = new Scanner(fr);
                validMethods = new HashMap();
                for(; fin.hasNextLine(); validMethods.put(fin.nextLine(), Boolean.FALSE));
                fin.close();
                fr.close();
                logger.debug("[Geom] Read in verification file successfully.\n");
            }
            catch(FileNotFoundException e)
            {
                validMethods = null;
            }
            catch(IOException e)
            {
                logger.debug(e.getMessage(), e);
            }
        Parameters.seedPts = opts.geom_app_only() ? 15 : 0x7fffffff;
        double mem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        ps.println();
        ps.printf("[Spark] Time: %.3f s\n", new Object[] {
            Double.valueOf(spark_run_time / 1000D)
        });
        ps.printf("[Spark] Memory: %.1f MB\n", new Object[] {
            Double.valueOf(mem / 1024D / 1024D)
        });
        typeManager = getTypeManager();
        Parameters.max_cons_budget = opts.geom_frac_base();
        Parameters.max_pts_budget = Parameters.max_cons_budget * 2;
        Parameters.cg_refine_times = opts.geom_runs();
        if(Parameters.cg_refine_times < 1)
            Parameters.cg_refine_times = 1;
        prepareContainers();
        ps.println((new StringBuilder()).append("[Geom] Start working on <").append(dir != null ? dir.getName() : "NoName").append("> with <").append(encoding_name).append("> encoding.").toString());
    }

    private void preprocess()
    {
        n_func = Scene.v().getReachableMethods().size() + 1;
        call_graph = new CgEdge[n_func];
        n_calls = 0;
        n_reach_spark_user_methods = 0;
        int id = 1;
        QueueReader smList = Scene.v().getReachableMethods().listener();
        CallGraph soot_callgraph = Scene.v().getCallGraph();
        while(smList.hasNext()) 
        {
            SootMethod func = ((MethodOrMethodContext)smList.next()).method();
            func2int.put(func, Integer.valueOf(id));
            int2func.put(Integer.valueOf(id), func);
            if(soot_callgraph.isEntryMethod(func) || func.isEntryMethod())
            {
                CgEdge p = new CgEdge(0, id, null, call_graph[0]);
                call_graph[0] = p;
                n_calls++;
            }
            if(!func.isJavaLibraryMethod())
                n_reach_spark_user_methods++;
            id++;
        }
        QueueReader edgeList = Scene.v().getCallGraph().listener();
        do
        {
            if(!edgeList.hasNext())
                break;
            Edge edge = (Edge)edgeList.next();
            if(!edge.isClinit())
            {
                SootMethod src_func = edge.src();
                SootMethod tgt_func = edge.tgt();
                int s = ((Integer)func2int.get(src_func)).intValue();
                int t = ((Integer)func2int.get(tgt_func)).intValue();
                CgEdge p = new CgEdge(s, t, edge, call_graph[s]);
                call_graph[s] = p;
                edgeMapping.put(edge, p);
                Stmt callsite = edge.srcStmt();
                if(edge.isThreadRunCall() || edge.kind().isExecutor() || edge.kind().isAsyncTask())
                    thread_run_callsites.add(callsite);
                else
                if(edge.isInstance() && !edge.isSpecial())
                {
                    InstanceInvokeExpr expr = (InstanceInvokeExpr)callsite.getInvokeExpr();
                    if(expr.getMethodRef().getSignature().contains("<java.lang.Thread: void start()>"))
                    {
                        thread_run_callsites.add(callsite);
                    } else
                    {
                        p.base_var = findLocalVarNode(expr.getBase());
                        if(SootInfo.countCallEdgesForCallsite(callsite, true) > 1 && p.base_var != null)
                            multiCallsites.add(callsite);
                    }
                }
                n_calls++;
            }
        } while(true);
        Iterator it;
        IVarAbstraction pn;
        for(it = getVarNodeNumberer().iterator(); it.hasNext(); pointers.add(pn))
        {
            VarNode vn = (VarNode)it.next();
            pn = makeInternalNode(vn);
        }

        it = getAllocDotFieldNodeNumberer().iterator();
        do
        {
            if(!it.hasNext())
                break;
            AllocDotField adf = (AllocDotField)it.next();
            SparkField field = adf.getField();
            if(field instanceof SootField)
            {
                Type decType = ((SootField)field).getDeclaringClass().getType();
                Type baseType = adf.getBase().getType();
                if(!castNeverFails(baseType, decType))
                    continue;
            }
            IVarAbstraction pn = makeInternalNode(adf);
            pointers.add(pn);
        } while(true);
        IVarAbstraction pn;
        for(it = getAllocNodeNumberer().iterator(); it.hasNext(); allocations.add(pn))
        {
            AllocNode obj = (AllocNode)it.next();
            pn = makeInternalNode(obj);
        }

        for(Iterator iterator = allocSources().iterator(); iterator.hasNext();)
        {
            Object object = iterator.next();
            IVarAbstraction obj = makeInternalNode((AllocNode)object);
            Node succs[] = allocLookup((AllocNode)object);
            Node anode[] = succs;
            int i = anode.length;
            int j = 0;
            while(j < i) 
            {
                Node element0 = anode[j];
                PlainConstraint cons = new PlainConstraint();
                IVarAbstraction p = makeInternalNode(element0);
                cons.expr.setPair(obj, p);
                cons.type = 0;
                constraints.add(cons);
                j++;
            }
        }

        Pair intercall = new Pair();
        for(Iterator iterator1 = simpleSources().iterator(); iterator1.hasNext();)
        {
            Object object = iterator1.next();
            IVarAbstraction p = makeInternalNode((VarNode)object);
            Node succs[] = simpleLookup((VarNode)object);
            Node anode1[] = succs;
            int k = anode1.length;
            int i1 = 0;
            while(i1 < k) 
            {
                Node element0 = anode1[i1];
                PlainConstraint cons = new PlainConstraint();
                IVarAbstraction q = makeInternalNode(element0);
                cons.expr.setPair(p, q);
                cons.type = 1;
                intercall.setPair((VarNode)object, element0);
                cons.interCallEdges = lookupEdgesForAssignment(intercall);
                constraints.add(cons);
                i1++;
            }
        }

        intercall = null;
        assign2edges.clear();
        for(Iterator iterator2 = loadSources().iterator(); iterator2.hasNext();)
        {
            Object object = iterator2.next();
            FieldRefNode frn = (FieldRefNode)object;
            IVarAbstraction p = makeInternalNode(frn.getBase());
            Node succs[] = loadLookup(frn);
            Node anode3[] = succs;
            int j1 = anode3.length;
            int l1 = 0;
            while(l1 < j1) 
            {
                Node element0 = anode3[l1];
                PlainConstraint cons = new PlainConstraint();
                IVarAbstraction q = makeInternalNode(element0);
                cons.f = frn.getField();
                cons.expr.setPair(p, q);
                cons.type = 2;
                constraints.add(cons);
                l1++;
            }
        }

        for(Iterator iterator3 = storeSources().iterator(); iterator3.hasNext();)
        {
            Object object = iterator3.next();
            IVarAbstraction p = makeInternalNode((VarNode)object);
            Node succs[] = storeLookup((VarNode)object);
            Node anode2[] = succs;
            int l = anode2.length;
            int k1 = 0;
            while(k1 < l) 
            {
                Node element0 = anode2[k1];
                PlainConstraint cons = new PlainConstraint();
                FieldRefNode frn = (FieldRefNode)element0;
                IVarAbstraction q = makeInternalNode(frn.getBase());
                cons.f = frn.getField();
                cons.expr.setPair(p, q);
                cons.type = 3;
                constraints.add(cons);
                k1++;
            }
        }

        n_init_constraints = constraints.size();
        low_cg = new int[n_func];
        vis_cg = new int[n_func];
        rep_cg = new int[n_func];
        indeg_cg = new int[n_func];
        scc_size = new int[n_func];
        block_num = new int[n_func];
        context_size = new long[n_func];
        max_context_size_block = new long[n_func];
    }

    private void mergeLocalVariables()
    {
        int count[] = new int[pointers.size()];
        Iterator cons_it = constraints.iterator();
label0:
        do
        {
            if(cons_it.hasNext())
            {
                PlainConstraint cons = (PlainConstraint)cons_it.next();
                IVarAbstraction my_lhs = cons.getLHS();
                IVarAbstraction my_rhs = cons.getRHS();
                switch(cons.type)
                {
                case 0: // '\0'
                case 1: // '\001'
                    count[my_rhs.id]++;
                    break;

                case 2: // '\002'
                    Node lhs = my_lhs.getWrappedNode();
                    count[my_rhs.id] += lhs.getP2Set().size();
                    break;
                }
                continue;
            }
            cons_it = constraints.iterator();
            do
            {
                if(!cons_it.hasNext())
                    break;
                PlainConstraint cons = (PlainConstraint)cons_it.next();
                if(cons.type == 1)
                {
                    IVarAbstraction my_lhs = cons.getLHS();
                    IVarAbstraction my_rhs = cons.getRHS();
                    Node lhs = my_lhs.getWrappedNode();
                    Node rhs = my_rhs.getWrappedNode();
                    if((lhs instanceof LocalVarNode) && (rhs instanceof LocalVarNode))
                    {
                        SootMethod sm1 = ((LocalVarNode)lhs).getMethod();
                        SootMethod sm2 = ((LocalVarNode)rhs).getMethod();
                        if(sm1 == sm2 && count[my_rhs.id] == 1 && lhs.getType() == rhs.getType())
                        {
                            my_rhs.merge(my_lhs);
                            cons_it.remove();
                        }
                    }
                }
            } while(true);
            cons_it = constraints.iterator();
            do
            {
                if(!cons_it.hasNext())
                    break label0;
                PlainConstraint cons = (PlainConstraint)cons_it.next();
                IVarAbstraction my_lhs = cons.getLHS();
                IVarAbstraction my_rhs = cons.getRHS();
                switch(cons.type)
                {
                case 0: // '\0'
                    cons.setRHS(my_rhs.getRepresentative());
                    break;

                case 1: // '\001'
                case 2: // '\002'
                case 3: // '\003'
                    cons.setLHS(my_lhs.getRepresentative());
                    cons.setRHS(my_rhs.getRepresentative());
                    break;
                }
            } while(true);
        } while(true);
    }

    private void callGraphDFS(int s)
    {
        vis_cg[s] = low_cg[s] = pre_cnt++;
        queue_cg.addLast(Integer.valueOf(s));
        int t;
        for(CgEdge p = call_graph[s]; p != null; p = p.next)
        {
            t = p.t;
            if(vis_cg[t] == 0)
            {
                callGraphDFS(t);
                low_cg[s] = Math.min(low_cg[s], low_cg[t]);
            } else
            {
                low_cg[s] = Math.min(low_cg[s], vis_cg[t]);
            }
        }

        if(low_cg[s] < vis_cg[s])
        {
            scc_size[s] = 1;
            return;
        }
        scc_size[s] = queue_cg.size();
        do
        {
            t = ((Integer)queue_cg.getLast()).intValue();
            queue_cg.removeLast();
            rep_cg[t] = s;
            low_cg[t] += n_func;
        } while(s != t);
        scc_size[s] -= queue_cg.size();
        if(scc_size[s] > max_scc_size)
        {
            max_scc_size = scc_size[s];
            max_scc_id = s;
        }
    }

    private void encodeContexts(boolean connectMissedEntries)
    {
        int n_reachable = 0;
        int n_scc_reachable = 0;
        int n_full = 0;
        long max_contexts = 0x8000000000000000L;
        Random rGen = new Random();
        pre_cnt = 1;
        max_scc_size = 1;
        for(int i = 0; i < n_func; i++)
        {
            vis_cg[i] = 0;
            indeg_cg[i] = 0;
            max_context_size_block[i] = 0L;
        }

        queue_cg.clear();
        callGraphDFS(0);
        if(connectMissedEntries)
        {
            for(int i = 1; i < n_func; i++)
                if(vis_cg[i] == 0)
                    callGraphDFS(i);

        }
        for(int i = 0; i < n_func; i++)
        {
            if(vis_cg[i] == 0)
                continue;
            for(CgEdge p = call_graph[i]; p != null; p = p.next)
                if(rep_cg[i] == rep_cg[p.t])
                {
                    p.scc_edge = true;
                } else
                {
                    p.scc_edge = false;
                    indeg_cg[rep_cg[p.t]]++;
                }

            n_reachable++;
            if(rep_cg[i] == i)
                n_scc_reachable++;
        }

        if(connectMissedEntries)
        {
            for(int i = 1; i < n_func; i++)
            {
                int rep_node = rep_cg[i];
                if(indeg_cg[rep_node] == 0)
                {
                    CgEdge p = new CgEdge(0, i, null, call_graph[0]);
                    call_graph[0] = p;
                    n_calls++;
                }
            }

        }
        for(int i = 0; i < n_func; i++)
        {
            if(vis_cg[i] == 0 || rep_cg[i] == i)
                continue;
            CgEdge p;
            for(p = call_graph[i]; p.next != null; p = p.next);
            p.next = call_graph[rep_cg[i]];
            call_graph[rep_cg[i]] = call_graph[i];
        }

        max_context_size_block[0] = 1L;
        queue_cg.addLast(Integer.valueOf(0));
        do
        {
            if(queue_cg.isEmpty())
                break;
            int i = ((Integer)queue_cg.getFirst()).intValue();
            queue_cg.removeFirst();
            for(CgEdge p = call_graph[i]; p != null; p = p.next)
                if(!p.scc_edge)
                {
                    int j = rep_cg[p.t];
                    if(0x7ffffffffffffffeL - max_context_size_block[i] < max_context_size_block[j])
                    {
                        long start = rGen.nextLong();
                        if(start < 0L)
                            start = -start;
                        if(start > 0x7ffffffffffffffeL - max_context_size_block[i])
                        {
                            start = 0x7ffffffffffffffeL - max_context_size_block[i];
                            max_context_size_block[j] = 0x7ffffffffffffffeL;
                        } else
                        if(max_context_size_block[j] < start + max_context_size_block[i])
                            max_context_size_block[j] = start + max_context_size_block[i];
                        p.map_offset = start + 1L;
                    } else
                    {
                        p.map_offset = max_context_size_block[j] + 1L;
                        max_context_size_block[j] += max_context_size_block[i];
                    }
                    if(--indeg_cg[j] == 0)
                        queue_cg.addLast(Integer.valueOf(j));
                } else
                {
                    p.map_offset = 1L;
                }

            if(max_context_size_block[i] > max_contexts)
                max_contexts = max_context_size_block[i];
        } while(true);
        for(int i = n_func - 1; i > -1; i--)
        {
            if(vis_cg[i] == 0)
                continue;
            if(rep_cg[i] != i)
            {
                max_context_size_block[i] = max_context_size_block[rep_cg[i]];
                CgEdge p;
                for(p = call_graph[i]; p.next.s == i; p = p.next);
                call_graph[rep_cg[i]] = p.next;
                p.next = null;
            }
            if(max_context_size_block[i] == 0x7ffffffffffffffeL)
                n_full++;
            context_size[i] = max_context_size_block[i];
            block_num[i] = 1;
        }

        if(getOpts().geom_blocking())
        {
            for(int i = 0; i < n_func; i++)
            {
                if(vis_cg[i] == 0)
                    continue;
                for(CgEdge p = call_graph[i]; p != null; p = p.next)
                {
                    int j = p.t;
                    if(j == i || !p.scc_edge)
                        continue;
                    if(context_size[j] <= 0x7ffffffffffffffeL - max_context_size_block[i])
                    {
                        p.map_offset = context_size[j] + 1L;
                        context_size[j] += max_context_size_block[i];
                        block_num[j]++;
                        continue;
                    }
                    int iBlock = 0;
                    if(block_num[j] > 1)
                        iBlock = rGen.nextInt(block_num[j] - 1) + 1;
                    p.map_offset = (long)iBlock * max_context_size_block[j] + 1L;
                }

            }

        }
        ps.printf("Reachable Methods = %d, in which #Condensed Nodes = %d, #Full Context Nodes = %d \n", new Object[] {
            Integer.valueOf(n_reachable - 1), Integer.valueOf(n_scc_reachable - 1), Integer.valueOf(n_full)
        });
        ps.printf("Maximum SCC = %d \n", new Object[] {
            Integer.valueOf(max_scc_size)
        });
        ps.printf("The maximum context size = %e\n", new Object[] {
            Double.valueOf(max_contexts)
        });
    }

    private void solveConstraints()
    {
        IVarAbstraction pn;
        for(IWorklist ptaList = worklist; ptaList.has_job(); pn.do_after_propagation())
        {
            pn = ptaList.next();
            pn.do_before_propagation();
            pn.propagate(this, ptaList);
        }

    }

    private void getCallTargets(IVarAbstraction pn, SootMethod src, Stmt callsite, ChunkedQueue targetsQueue)
    {
        InstanceInvokeExpr iie = (InstanceInvokeExpr)callsite.getInvokeExpr();
        Local receiver = (Local)iie.getBase();
        Iterator iterator = pn.get_all_points_to_objects().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AllocNode an = (AllocNode)iterator.next();
            Type type = an.getType();
            if(type != null)
                VirtualCalls.v().resolve(type, receiver.getType(), iie.getMethodRef(), src, targetsQueue);
        } while(true);
    }

    private int updateCallGraph()
    {
        int all_virtual_edges;
        int n_obsoleted;
        CallGraph cg;
label0:
        {
            all_virtual_edges = 0;
            n_obsoleted = 0;
            cg = Scene.v().getCallGraph();
            ChunkedQueue targetsQueue = new ChunkedQueue();
            QueueReader targets = targetsQueue.reader();
            Set resolvedMethods = new HashSet();
            do
            {
                Stmt callsite;
                Iterator edges;
                Edge anyEdge;
                SootMethod src;
                IVarAbstraction pn;
                do
                {
                    CgEdge p;
label1:
                    do
                    {
                        for(Iterator csIt = multiCallsites.iterator(); csIt.hasNext();)
                        {
                            callsite = (Stmt)csIt.next();
                            edges = cg.edgesOutOf(callsite);
                            if(!edges.hasNext())
                            {
                                csIt.remove();
                            } else
                            {
                                anyEdge = (Edge)edges.next();
                                p = (CgEdge)edgeMapping.get(anyEdge);
                                src = anyEdge.src();
                                if(isReachableMethod(src))
                                    continue label1;
                                csIt.remove();
                            }
                        }

                        break label0;
                    } while(!edges.hasNext());
                    pn = (IVarAbstraction)consG.get(p.base_var);
                } while(pn == null);
                pn = pn.getRepresentative();
                getCallTargets(pn, src, callsite, targetsQueue);
                resolvedMethods.clear();
                for(; targets.hasNext(); resolvedMethods.add(targets.next()));
                do
                {
                    SootMethod tgt = anyEdge.tgt();
                    if(!resolvedMethods.contains(tgt) && !anyEdge.kind().isFake())
                    {
                        CgEdge p = (CgEdge)edgeMapping.get(anyEdge);
                        p.is_obsoleted = true;
                    }
                    if(!edges.hasNext())
                        break;
                    anyEdge = (Edge)edges.next();
                } while(true);
            } while(true);
        }
        for(int i = 1; i < n_func; i++)
        {
            CgEdge p = call_graph[i];
            CgEdge q = null;
            CgEdge temp;
            for(; p != null; p = temp)
            {
                if(vis_cg[i] == 0)
                    p.is_obsoleted = true;
                if(p.base_var != null)
                    all_virtual_edges++;
                temp = p.next;
                if(!p.is_obsoleted)
                {
                    p.next = q;
                    q = p;
                } else
                {
                    cg.removeEdge(p.sootEdge);
                    n_obsoleted++;
                }
            }

            call_graph[i] = q;
        }

        ps.printf("%d of %d virtual call edges are proved to be spurious.\n", new Object[] {
            Integer.valueOf(n_obsoleted), Integer.valueOf(all_virtual_edges)
        });
        return n_obsoleted;
    }

    private void prepareNextRun()
    {
        Iterator iterator = pointers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IVarAbstraction pn = (IVarAbstraction)iterator.next();
            if(pn.willUpdate)
                pn.reconstruct();
        } while(true);
        System.gc();
    }

    private void markReachableMethods()
    {
        int ans = 0;
        for(int i = 0; i < n_func; i++)
            vis_cg[i] = 0;

        queue_cg.clear();
        queue_cg.add(Integer.valueOf(0));
        vis_cg[0] = 1;
        while(queue_cg.size() > 0) 
        {
            int s = ((Integer)queue_cg.removeFirst()).intValue();
            CgEdge p = call_graph[s];
            while(p != null) 
            {
                int t = p.t;
                if(vis_cg[t] == 0)
                {
                    queue_cg.add(Integer.valueOf(t));
                    vis_cg[t] = 1;
                    ans++;
                }
                p = p.next;
            }
        }
        n_reach_methods = ans;
        ans = 0;
        for(int i = 1; i < n_func; i++)
        {
            SootMethod sm = (SootMethod)int2func.get(Integer.valueOf(i));
            if(vis_cg[i] == 0)
            {
                func2int.remove(sm);
                int2func.remove(Integer.valueOf(i));
                continue;
            }
            if(!sm.isJavaLibraryMethod())
                ans++;
        }

        n_reach_user_methods = ans;
    }

    private void buildRevCallGraph()
    {
        rev_call_graph = new HashMap();
        for(int i = 0; i < n_func; i++)
        {
            for(CgEdge p = call_graph[i]; p != null; p = p.next)
            {
                LinkedList list = (LinkedList)rev_call_graph.get(Integer.valueOf(p.t));
                if(list == null)
                {
                    list = new LinkedList();
                    rev_call_graph.put(Integer.valueOf(p.t), list);
                }
                list.add(p);
            }

        }

    }

    private void finalizeInternalData()
    {
        markReachableMethods();
        Iterator it = allocations.iterator();
        do
        {
            if(!it.hasNext())
                break;
            IVarAbstraction po = (IVarAbstraction)it.next();
            AllocNode obj = (AllocNode)po.getWrappedNode();
            SootMethod sm = obj.getMethod();
            if(sm != null && !func2int.containsKey(sm))
                it.remove();
        } while(true);
        final Vector removeSet = new Vector();
        Iterator it = pointers.iterator();
        do
        {
            if(!it.hasNext())
                break;
            IVarAbstraction pn = (IVarAbstraction)it.next();
            Node vn = pn.getWrappedNode();
            SootMethod sm = null;
            if(vn instanceof LocalVarNode)
                sm = ((LocalVarNode)vn).getMethod();
            else
            if(vn instanceof AllocDotField)
                sm = ((AllocDotField)vn).getBase().getMethod();
            if(sm != null && !func2int.containsKey(sm))
            {
                pn.deleteAll();
                vn.discardP2Set();
                it.remove();
            } else
            if(pn.getRepresentative() == pn)
            {
                removeSet.clear();
                if(pn.hasPTResult())
                {
                    Set objSet = pn.get_all_points_to_objects();
                    Iterator oit = objSet.iterator();
                    do
                    {
                        if(!oit.hasNext())
                            break;
                        AllocNode obj = (AllocNode)oit.next();
                        IVarAbstraction po = (IVarAbstraction)consG.get(obj);
                        if(!po.reachable() || pn.isDeadObject(obj))
                            removeSet.add(obj);
                    } while(true);
                    AllocNode obj;
                    for(Iterator iterator = removeSet.iterator(); iterator.hasNext(); pn.remove_points_to(obj))
                        obj = (AllocNode)iterator.next();

                    pn.drop_duplicates();
                } else
                {
                    PointsToSetInternal pts = vn.getP2Set();
                    pts.forall(new P2SetVisitor() {

                        public void visit(Node n)
                        {
                            IVarAbstraction pan = findInternalNode(n);
                            if(pan.reachable())
                                removeSet.add((AllocNode)n);
                        }

                        final Vector val$removeSet;
                        final GeomPointsTo this$0;

            
            {
                this.this$0 = GeomPointsTo.this;
                removeSet = vector;
                super();
            }
                    }
);
                    pts = vn.makeP2Set();
                    Iterator iterator1 = removeSet.iterator();
                    while(iterator1.hasNext()) 
                    {
                        AllocNode an = (AllocNode)iterator1.next();
                        pts.add(an);
                    }
                }
            }
        } while(true);
        Iterator cIt = constraints.iterator();
        do
        {
            if(!cIt.hasNext())
                break;
            PlainConstraint cons = (PlainConstraint)cIt.next();
            IVarAbstraction lhs = cons.getLHS();
            IVarAbstraction rhs = cons.getRHS();
            if(!lhs.reachable() || !rhs.reachable() || getMethodIDFromPtr(lhs) == -1 || getMethodIDFromPtr(rhs) == -1)
                cIt.remove();
        } while(true);
        pointers.reassign();
        allocations.reassign();
        constraints.reassign();
    }

    private void releaseUselessResources()
    {
        offlineProcessor.destroy();
        offlineProcessor = null;
        IFigureManager.cleanCache();
        System.gc();
    }

    private void finalizeSootData()
    {
        Scene.v().releaseReachableMethods();
        Scene.v().getReachableMethods();
        if(!opts.geom_trans())
        {
            Iterator iterator = pointers.iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                IVarAbstraction pn = (IVarAbstraction)iterator.next();
                if(pn == pn.getRepresentative() && pn.hasPTResult())
                {
                    pn.keepPointsToOnly();
                    Node vn = pn.getWrappedNode();
                    vn.discardP2Set();
                }
            } while(true);
        } else
        {
            transformToCIResult();
        }
    }

    public void transformToCIResult()
    {
        Iterator iterator = pointers.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IVarAbstraction pn = (IVarAbstraction)iterator.next();
            if(pn.getRepresentative() == pn)
            {
                Node node = pn.getWrappedNode();
                node.discardP2Set();
                PointsToSetInternal ptSet = node.makeP2Set();
                AllocNode obj;
                for(Iterator iterator1 = pn.get_all_points_to_objects().iterator(); iterator1.hasNext(); ptSet.add(obj))
                    obj = (AllocNode)iterator1.next();

                pn.deleteAll();
            }
        } while(true);
        hasTransformed = true;
    }

    public void solve()
    {
        long solve_time = 0L;
        long prepare_time = 0L;
        G.v().out.flush();
        preprocess();
        mergeLocalVariables();
        worklist.initialize(pointers.size());
        offlineProcessor = new OfflineProcessor(this);
        IFigureManager.cleanCache();
        int evalLevel = opts.geom_eval();
        GeomEvaluator ge = new GeomEvaluator(this, ps);
        if(evalLevel == 1)
            ge.profileSparkBasicMetrics();
        Date begin = new Date();
        int rounds = 0;
        for(int n_obs = 1000; rounds < Parameters.cg_refine_times && n_obs > 0; rounds++)
        {
            ps.println((new StringBuilder()).append("\n[Geom] Propagation Round ").append(rounds).append(" ==> ").toString());
            encodeContexts(rounds == 0);
            Date prepare_begin = new Date();
            offlineProcessor.init();
            offlineProcessor.defaultFeedPtsRoutines();
            offlineProcessor.runOptimizations();
            Date prepare_end = new Date();
            prepare_time += prepare_end.getTime() - prepare_begin.getTime();
            if(rounds == 0 && evalLevel <= 1)
                offlineProcessor.releaseSparkMem();
            prepareNextRun();
            nodeGenerator.initFlowGraph(this);
            solveConstraints();
            n_obs = updateCallGraph();
            finalizeInternalData();
        }

        if(rounds < Parameters.cg_refine_times)
            ps.printf("\nThe points-to information has converged. We stop here.\n", new Object[0]);
        Date end = new Date();
        solve_time += end.getTime() - begin.getTime();
        long mem = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        ps.println();
        ps.printf("[Geom] Preprocessing time: %.2f s\n", new Object[] {
            Double.valueOf((double)prepare_time / 1000D)
        });
        ps.printf("[Geom] Total time: %.2f s\n", new Object[] {
            Double.valueOf((double)solve_time / 1000D)
        });
        ps.printf("[Geom] Memory: %.1f MB\n", new Object[] {
            Double.valueOf((double)mem / 1024D / 1024D)
        });
        if(evalLevel != 0)
        {
            ge.profileGeomBasicMetrics(evalLevel > 1);
            if(evalLevel > 1)
            {
                ge.checkCallGraph();
                ge.checkCastsSafety();
                ge.checkAliasAnalysis();
            }
        }
        finalizeSootData();
        releaseUselessResources();
        hasExecuted = true;
    }

    public void ddSolve(Set qryNodes)
    {
        long solve_time = 0L;
        long prepare_time = 0L;
        if(!hasExecuted)
            solve();
        if(!ddPrepared || offlineProcessor == null)
        {
            offlineProcessor = new OfflineProcessor(this);
            IFigureManager.cleanCache();
            ddPrepared = true;
            ps.println();
            ps.println("==> Entering demand-driven mode (experimental).");
        }
        int init_size = qryNodes.size();
        if(init_size == 0)
        {
            ps.println("Please provide at least one pointer.");
            return;
        } else
        {
            Date prepare_begin = new Date();
            offlineProcessor.init();
            offlineProcessor.addUserDefPts(qryNodes);
            offlineProcessor.runOptimizations();
            Date prepare_end = new Date();
            prepare_time += prepare_end.getTime() - prepare_begin.getTime();
            Date begin = new Date();
            prepareNextRun();
            nodeGenerator.initFlowGraph(this);
            solveConstraints();
            Date end = new Date();
            solve_time += end.getTime() - begin.getTime();
            ps.println();
            ps.printf("[ddGeom] Preprocessing time: %.2f seconds\n", new Object[] {
                Double.valueOf((double)prepare_time / 1000D)
            });
            ps.printf("[ddGeom] Main propagation time: %.2f seconds\n", new Object[] {
                Double.valueOf((double)solve_time / 1000D)
            });
            return;
        }
    }

    public void cleanResult()
    {
        consG.clear();
        pointers.clear();
        allocations.clear();
        constraints.clear();
        func2int.clear();
        int2func.clear();
        edgeMapping.clear();
        hasTransformed = false;
        hasExecuted = false;
        System.gc();
        System.gc();
        System.gc();
        System.gc();
    }

    public void keepOnly(Set usefulPointers)
    {
        Set reps = new HashSet();
        IVarAbstraction pn;
        for(Iterator iterator = usefulPointers.iterator(); iterator.hasNext(); reps.add(pn.getRepresentative()))
            pn = (IVarAbstraction)iterator.next();

        usefulPointers.addAll(reps);
        reps = null;
        Iterator iterator1 = pointers.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            IVarAbstraction pn = (IVarAbstraction)iterator1.next();
            if(!usefulPointers.contains(pn))
                pn.deleteAll();
        } while(true);
        System.gc();
    }

    public int getIDFromSootMethod(SootMethod sm)
    {
        Integer ans = (Integer)func2int.get(sm);
        return ans != null ? ans.intValue() : -1;
    }

    public SootMethod getSootMethodFromID(int fid)
    {
        return (SootMethod)int2func.get(Integer.valueOf(fid));
    }

    public boolean isReachableMethod(int fid)
    {
        return fid != -1 ? vis_cg[fid] != 0 : false;
    }

    public boolean isReachableMethod(SootMethod sm)
    {
        int id = getIDFromSootMethod(sm);
        return isReachableMethod(id);
    }

    public boolean isValidMethod(SootMethod sm)
    {
        if(validMethods != null)
        {
            String sig = sm.toString();
            if(!validMethods.containsKey(sig))
                return false;
            validMethods.put(sig, Boolean.TRUE);
        }
        return true;
    }

    public void outputNotEvaluatedMethods()
    {
        if(validMethods != null)
        {
            ps.println("\nThe following methods are not evaluated because they are unreachable:");
            Iterator iterator = validMethods.entrySet().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
                if(!((Boolean)entry.getValue()).booleanValue())
                    ps.println((String)entry.getKey());
            } while(true);
            ps.println();
        }
    }

    public Set getAllReachableMethods()
    {
        return func2int.keySet();
    }

    public CgEdge getCallEgesOutFrom(int fid)
    {
        return call_graph[fid];
    }

    public LinkedList getCallEdgesInto(int fid)
    {
        if(rev_call_graph == null)
            buildRevCallGraph();
        return (LinkedList)rev_call_graph.get(Integer.valueOf(fid));
    }

    public int getMethodIDFromPtr(IVarAbstraction pn)
    {
        SootMethod sm = null;
        int ret = 0;
        Node node = pn.getWrappedNode();
        if(node instanceof AllocNode)
            sm = ((AllocNode)node).getMethod();
        else
        if(node instanceof LocalVarNode)
            sm = ((LocalVarNode)node).getMethod();
        else
        if(node instanceof AllocDotField)
            sm = ((AllocDotField)node).getBase().getMethod();
        if(sm != null && func2int.containsKey(sm))
        {
            int id = ((Integer)func2int.get(sm)).intValue();
            if(vis_cg[id] == 0)
                ret = -1;
            else
                ret = id;
        }
        return ret;
    }

    public IVarAbstraction makeInternalNode(Node v)
    {
        IVarAbstraction ret = (IVarAbstraction)consG.get(v);
        if(ret == null)
        {
            ret = nodeGenerator.generateNode(v);
            consG.put(v, ret);
        }
        return ret;
    }

    public IVarAbstraction findInternalNode(Node v)
    {
        return (IVarAbstraction)consG.get(v);
    }

    public boolean castNeverFails(Type src, Type dst)
    {
        return typeManager.castNeverFails(src, dst);
    }

    public int getNumberOfPointers()
    {
        return pointers.size();
    }

    public int getNumberOfObjects()
    {
        return allocations.size();
    }

    public int getNumberOfSparkMethods()
    {
        return n_func;
    }

    public int getNumberOfMethods()
    {
        return n_reach_methods;
    }

    public IWorklist getWorklist()
    {
        return worklist;
    }

    public IVarAbstraction findInstanceField(AllocNode obj, SparkField field)
    {
        AllocDotField af = findAllocDotField(obj, field);
        return (IVarAbstraction)consG.get(af);
    }

    public IVarAbstraction findAndInsertInstanceField(AllocNode obj, SparkField field)
    {
        AllocDotField af = findAllocDotField(obj, field);
        IVarAbstraction pn = null;
        if(af == null)
        {
            Type decType = ((SootField)field).getDeclaringClass().getType();
            Type baseType = obj.getType();
            if(typeManager.castNeverFails(baseType, decType))
            {
                af = makeAllocDotField(obj, field);
                pn = makeInternalNode(af);
                pointers.add(pn);
            }
        } else
        {
            pn = (IVarAbstraction)consG.get(af);
        }
        return pn;
    }

    public CgEdge getInternalEdgeFromSootEdge(Edge e)
    {
        return (CgEdge)edgeMapping.get(e);
    }

    public boolean isExceptionPointer(Node v)
    {
        if(v.getType() instanceof RefType)
        {
            SootClass sc = ((RefType)v.getType()).getSootClass();
            if(!sc.isInterface() && Scene.v().getActiveHierarchy().isClassSubclassOfIncluding(sc, Constants.exeception_type.getSootClass()))
                return true;
        }
        return false;
    }

    public boolean isValidGeometricNode(Node sparkNode)
    {
        IVarAbstraction pNode = (IVarAbstraction)consG.get(sparkNode);
        return pNode != null && pNode.reachable();
    }

    public boolean hasGeomExecuted()
    {
        return hasExecuted;
    }

    public FileOutputStream createOutputFile(String file_name)
        throws FileNotFoundException
    {
        return new FileOutputStream(new File(dump_dir, file_name));
    }

    private PointsToSetInternal field_p2set(PointsToSet s, final SparkField f)
    {
        if(!(s instanceof PointsToSetInternal))
        {
            throw new RuntimeException("Base pointers must be stored in *PointsToSetInternal*.");
        } else
        {
            PointsToSetInternal bases = (PointsToSetInternal)s;
            final PointsToSetInternal ret = getSetFactory().newSet(f.getType(), this);
            bases.forall(new P2SetVisitor() {

                public final void visit(Node n)
                {
                    Node nDotF = ((AllocNode)n).dot(f);
                    if(nDotF != null)
                    {
                        IVarAbstraction pn = (IVarAbstraction)consG.get(nDotF);
                        if(pn == null || hasTransformed || nDotF.getP2Set() != EmptyPointsToSet.v())
                        {
                            ret.addAll(nDotF.getP2Set(), null);
                            return;
                        }
                        pn = pn.getRepresentative();
                        AllocNode obj;
                        for(Iterator iterator = pn.get_all_points_to_objects().iterator(); iterator.hasNext(); ret.add(obj))
                            obj = (AllocNode)iterator.next();

                    }
                }

                final SparkField val$f;
                final PointsToSetInternal val$ret;
                final GeomPointsTo this$0;

            
            {
                this.this$0 = GeomPointsTo.this;
                f = sparkfield;
                ret = pointstosetinternal;
                super();
            }
            }
);
            return ret;
        }
    }

    public PointsToSet reachingObjects(Local l)
    {
        if(!hasExecuted)
            return super.reachingObjects(l);
        LocalVarNode vn = findLocalVarNode(l);
        if(vn == null)
            return EmptyPointsToSet.v();
        IVarAbstraction pn = (IVarAbstraction)consG.get(vn);
        if(pn == null || hasTransformed || vn.getP2Set() != EmptyPointsToSet.v())
            return vn.getP2Set();
        pn = pn.getRepresentative();
        PointsToSetInternal ptSet = vn.makeP2Set();
        AllocNode obj;
        for(Iterator iterator = pn.get_all_points_to_objects().iterator(); iterator.hasNext(); ptSet.add(obj))
            obj = (AllocNode)iterator.next();

        return ptSet;
    }

    public PointsToSet reachingObjects(Context c, Local l)
    {
        if(!hasExecuted)
            return super.reachingObjects(c, l);
        if(hasTransformed || !(c instanceof Unit))
            return reachingObjects(l);
        LocalVarNode vn = findLocalVarNode(l);
        if(vn == null)
            return EmptyPointsToSet.v();
        IVarAbstraction pn = (IVarAbstraction)consG.get(vn);
        if(pn == null)
            return vn.getP2Set();
        pn = pn.getRepresentative();
        SootMethod callee = vn.getMethod();
        Edge e = Scene.v().getCallGraph().findEdge((Unit)c, callee);
        if(e == null)
            return vn.getP2Set();
        CgEdge myEdge = getInternalEdgeFromSootEdge(e);
        if(myEdge == null)
            return vn.getP2Set();
        long low = myEdge.map_offset;
        long high = low + max_context_size_block[myEdge.s];
        ContextVarNode cvn = vn.context(c);
        if(cvn != null)
        {
            PointsToSetInternal ans = cvn.getP2Set();
            if(ans != EmptyPointsToSet.v())
                return ans;
        } else
        {
            cvn = makeContextVarNode(vn, c);
        }
        PointsToSetInternal ptset = cvn.makeP2Set();
        Iterator iterator = pn.get_all_points_to_objects().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            AllocNode an = (AllocNode)iterator.next();
            if(pn.pointer_interval_points_to(low, high, an))
                ptset.add(an);
        } while(true);
        return ptset;
    }

    public PointsToSet reachingObjects(SootField f)
    {
        if(!hasExecuted)
            return super.reachingObjects(f);
        if(!f.isStatic())
            throw new RuntimeException("The parameter f must be a *static* field.");
        VarNode vn = findGlobalVarNode(f);
        if(vn == null)
            return EmptyPointsToSet.v();
        IVarAbstraction pn = (IVarAbstraction)consG.get(vn);
        if(pn == null || hasTransformed || vn.getP2Set() != EmptyPointsToSet.v())
            return vn.getP2Set();
        pn = pn.getRepresentative();
        PointsToSetInternal ptSet = vn.makeP2Set();
        AllocNode obj;
        for(Iterator iterator = pn.getRepresentative().get_all_points_to_objects().iterator(); iterator.hasNext(); ptSet.add(obj))
            obj = (AllocNode)iterator.next();

        return ptSet;
    }

    public PointsToSet reachingObjects(PointsToSet s, SootField f)
    {
        if(!hasExecuted)
            return super.reachingObjects(s, f);
        else
            return field_p2set(s, f);
    }

    public PointsToSet reachingObjects(Local l, SootField f)
    {
        if(!hasExecuted)
            return super.reachingObjects(l, f);
        else
            return reachingObjects(reachingObjects(l), f);
    }

    public PointsToSet reachingObjects(Context c, Local l, SootField f)
    {
        if(!hasExecuted)
            return super.reachingObjects(c, l, f);
        else
            return reachingObjects(reachingObjects(c, l), f);
    }

    public PointsToSet reachingObjectsOfArrayElement(PointsToSet s)
    {
        if(!hasExecuted)
            return super.reachingObjectsOfArrayElement(s);
        else
            return field_p2set(s, ArrayElement.v());
    }

    public PointsToSet reachingObjects(AllocNode an, SootField f)
    {
        AllocDotField adf = an.dot(f);
        IVarAbstraction pn = (IVarAbstraction)consG.get(adf);
        if(adf == null)
            return EmptyPointsToSet.v();
        if(pn == null || hasTransformed || adf.getP2Set() != EmptyPointsToSet.v())
            return adf.getP2Set();
        pn = pn.getRepresentative();
        PointsToSetInternal ptSet = adf.makeP2Set();
        AllocNode obj;
        for(Iterator iterator = pn.getRepresentative().get_all_points_to_objects().iterator(); iterator.hasNext(); ptSet.add(obj))
            obj = (AllocNode)iterator.next();

        return ptSet;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/spark/geom/geomPA/GeomPointsTo);
    protected IWorklist worklist;
    protected IEncodingBroker nodeGenerator;
    protected TypeManager typeManager;
    protected OfflineProcessor offlineProcessor;
    public Map consG;
    public ZArrayNumberer pointers;
    public ZArrayNumberer allocations;
    public ZArrayNumberer constraints;
    public Set thread_run_callsites;
    public Set multiCallsites;
    public long context_size[];
    public long max_context_size_block[];
    public int block_num[];
    public int max_scc_size;
    public int max_scc_id;
    public int n_func;
    public int n_calls;
    public int n_reach_methods;
    public int n_reach_user_methods;
    public int n_reach_spark_user_methods;
    public int n_init_constraints;
    public String dump_dir;
    public PrintStream ps;
    protected Map validMethods;
    protected CgEdge call_graph[];
    protected Vector obsoletedEdges;
    protected Map rev_call_graph;
    protected Deque queue_cg;
    protected int vis_cg[];
    protected int low_cg[];
    protected int rep_cg[];
    protected int indeg_cg[];
    protected int scc_size[];
    protected int pre_cnt;
    protected Map func2int;
    protected Map int2func;
    protected Map edgeMapping;
    private boolean hasTransformed;
    private boolean hasExecuted;
    private boolean ddPrepared;


}
