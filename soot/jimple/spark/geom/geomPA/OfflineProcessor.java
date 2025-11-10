// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OfflineProcessor.java

package soot.jimple.spark.geom.geomPA;

import java.util.*;
import soot.SootClass;
import soot.SootMethod;
import soot.jimple.InstanceInvokeExpr;
import soot.jimple.Stmt;
import soot.jimple.spark.geom.dataRep.PlainConstraint;
import soot.jimple.spark.geom.utils.ZArrayNumberer;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;

// Referenced classes of package soot.jimple.spark.geom.geomPA:
//            IVarAbstraction, GeomPointsTo, Parameters

public class OfflineProcessor
{
    class off_graph_edge
    {

        int s;
        int t;
        IVarAbstraction base_var;
        off_graph_edge next;
        final OfflineProcessor this$0;

        off_graph_edge()
        {
            this.this$0 = OfflineProcessor.this;
            super();
        }
    }


    public OfflineProcessor(GeomPointsTo pta)
    {
        int2var = pta.pointers;
        int size = int2var.size();
        varGraph = new ArrayList(size);
        queue = new LinkedList();
        pre = new int[size];
        low = new int[size];
        count = new int[size];
        rep = new int[size];
        repsize = new int[size];
        geomPTA = pta;
        for(int i = 0; i < size; i++)
            varGraph.add(null);

    }

    public void init()
    {
        n_var = int2var.size();
        for(int i = 0; i < n_var; i++)
        {
            varGraph.set(i, null);
            ((IVarAbstraction)int2var.get(i)).willUpdate = false;
        }

    }

    public void defaultFeedPtsRoutines()
    {
        switch(Parameters.seedPts)
        {
        default:
            break;

        case 15: // '\017'
            setAllUserCodeVariablesUseful();
            break;

        case 2147483647: 
            for(int i = 0; i < n_var; i++)
            {
                IVarAbstraction pn = (IVarAbstraction)int2var.get(i);
                if(pn != null && pn.getRepresentative() == pn)
                    pn.willUpdate = true;
            }

            return;
        }
        Set multiBaseptrs = new HashSet();
        VarNode vn;
        for(Iterator iterator = geomPTA.multiCallsites.iterator(); iterator.hasNext(); multiBaseptrs.add(vn))
        {
            Stmt callsite = (Stmt)iterator.next();
            InstanceInvokeExpr iie = (InstanceInvokeExpr)callsite.getInvokeExpr();
            vn = geomPTA.findLocalVarNode(iie.getBase());
        }

        addUserDefPts(multiBaseptrs);
    }

    public void addUserDefPts(Set initVars)
    {
        Iterator iterator = initVars.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Node vn = (Node)iterator.next();
            IVarAbstraction pn = geomPTA.findInternalNode(vn);
            if(pn != null)
            {
                pn = pn.getRepresentative();
                if(pn.reachable())
                    pn.willUpdate = true;
            }
        } while(true);
    }

    public void releaseSparkMem()
    {
        for(int i = 0; i < n_var; i++)
        {
            IVarAbstraction pn = (IVarAbstraction)int2var.get(i);
            if(pn == pn.getRepresentative() && pn.willUpdate)
            {
                Node vn = pn.getWrappedNode();
                vn.discardP2Set();
            }
        }

        System.gc();
        System.gc();
        System.gc();
        System.gc();
    }

    public void runOptimizations()
    {
        buildDependenceGraph();
        distillConstraints();
        buildImpactGraph();
        computeWeightsForPts();
    }

    public void destroy()
    {
        pre = null;
        low = null;
        count = null;
        rep = null;
        repsize = null;
        varGraph = null;
        queue = null;
    }

    protected void buildDependenceGraph()
    {
        Iterator iterator = geomPTA.constraints.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PlainConstraint cons = (PlainConstraint)iterator.next();
            final IVarAbstraction lhs = cons.getLHS();
            final IVarAbstraction rhs = cons.getRHS();
            final SparkField field = cons.f;
            switch(cons.type)
            {
            case 1: // '\001'
            {
                add_graph_edge(rhs.id, lhs.id);
                break;
            }

            case 2: // '\002'
            {
                IVarAbstraction rep = lhs.getRepresentative();
                if(!rep.hasPTResult())
                {
                    lhs.getWrappedNode().getP2Set().forall(new P2SetVisitor() {

                        public void visit(Node n)
                        {
                            IVarAbstraction padf = geomPTA.findInstanceField((AllocNode)n, field);
                            if(padf == null || !padf.reachable())
                            {
                                return;
                            } else
                            {
                                off_graph_edge e = add_graph_edge(rhs.id, padf.id);
                                e.base_var = lhs;
                                return;
                            }
                        }

                        final SparkField val$field;
                        final IVarAbstraction val$rhs;
                        final IVarAbstraction val$lhs;
                        final OfflineProcessor this$0;

            
            {
                this.this$0 = OfflineProcessor.this;
                field = sparkfield;
                rhs = ivarabstraction;
                lhs = ivarabstraction1;
                super();
            }
                    }
);
                } else
                {
                    Iterator iterator1 = rep.get_all_points_to_objects().iterator();
                    while(iterator1.hasNext()) 
                    {
                        AllocNode o = (AllocNode)iterator1.next();
                        IVarAbstraction padf = geomPTA.findInstanceField(o, field);
                        if(padf != null && padf.reachable())
                        {
                            off_graph_edge e = add_graph_edge(rhs.id, padf.id);
                            e.base_var = lhs;
                        }
                    }
                }
                break;
            }

            case 3: // '\003'
            {
                IVarAbstraction rep = rhs.getRepresentative();
                if(!rep.hasPTResult())
                {
                    rhs.getWrappedNode().getP2Set().forall(new P2SetVisitor() {

                        public void visit(Node n)
                        {
                            IVarAbstraction padf = geomPTA.findInstanceField((AllocNode)n, field);
                            if(padf == null || !padf.reachable())
                            {
                                return;
                            } else
                            {
                                off_graph_edge e = add_graph_edge(padf.id, lhs.id);
                                e.base_var = rhs;
                                return;
                            }
                        }

                        final SparkField val$field;
                        final IVarAbstraction val$lhs;
                        final IVarAbstraction val$rhs;
                        final OfflineProcessor this$0;

            
            {
                this.this$0 = OfflineProcessor.this;
                field = sparkfield;
                lhs = ivarabstraction;
                rhs = ivarabstraction1;
                super();
            }
                    }
);
                } else
                {
                    Iterator iterator2 = rep.get_all_points_to_objects().iterator();
                    while(iterator2.hasNext()) 
                    {
                        AllocNode o = (AllocNode)iterator2.next();
                        IVarAbstraction padf = geomPTA.findInstanceField(o, field);
                        if(padf != null && padf.reachable())
                        {
                            off_graph_edge e = add_graph_edge(padf.id, lhs.id);
                            e.base_var = rhs;
                        }
                    }
                }
                break;
            }
            }
        } while(true);
    }

    protected void setAllUserCodeVariablesUseful()
    {
        for(int i = 0; i < n_var; i++)
        {
            IVarAbstraction pn = (IVarAbstraction)int2var.get(i);
            if(pn != pn.getRepresentative())
                continue;
            Node node = pn.getWrappedNode();
            int sm_id = geomPTA.getMethodIDFromPtr(pn);
            if(!geomPTA.isReachableMethod(sm_id) || !(node instanceof VarNode))
                continue;
            boolean defined_in_lib = false;
            if(node instanceof LocalVarNode)
                defined_in_lib = ((LocalVarNode)node).getMethod().isJavaLibraryMethod();
            else
            if(node instanceof GlobalVarNode)
            {
                SootClass sc = ((GlobalVarNode)node).getDeclaringClass();
                if(sc != null)
                    defined_in_lib = sc.isJavaLibraryClass();
            }
            if(!defined_in_lib && !geomPTA.isExceptionPointer(node))
                pn.willUpdate = true;
        }

    }

    protected void computeReachablePts()
    {
        queue.clear();
        for(int i = 0; i < n_var; i++)
        {
            IVarAbstraction pn = (IVarAbstraction)int2var.get(i);
            if(pn.willUpdate)
                queue.add(Integer.valueOf(i));
        }

        while(!queue.isEmpty()) 
        {
            int i = ((Integer)queue.getFirst()).intValue();
            queue.removeFirst();
            off_graph_edge p = (off_graph_edge)varGraph.get(i);
            while(p != null) 
            {
                IVarAbstraction pn = (IVarAbstraction)int2var.get(p.t);
                if(!pn.willUpdate)
                {
                    pn.willUpdate = true;
                    queue.add(Integer.valueOf(p.t));
                }
                pn = p.base_var;
                if(pn != null && !pn.willUpdate)
                {
                    pn.willUpdate = true;
                    queue.add(Integer.valueOf(pn.id));
                }
                p = p.next;
            }
        }
    }

    protected void distillConstraints()
    {
        computeReachablePts();
        for(Iterator iterator = geomPTA.constraints.iterator(); iterator.hasNext();)
        {
            PlainConstraint cons = (PlainConstraint)iterator.next();
            IVarAbstraction pn = cons.getRHS();
            final SparkField field = cons.f;
            visitedFlag = false;
label0:
            switch(cons.type)
            {
            default:
                break;

            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
                visitedFlag = pn.willUpdate;
                break;

            case 3: // '\003'
                pn = pn.getRepresentative();
                if(!pn.hasPTResult())
                {
                    pn.getWrappedNode().getP2Set().forall(new P2SetVisitor() {

                        public void visit(Node n)
                        {
                            if(visitedFlag)
                                return;
                            IVarAbstraction padf = geomPTA.findInstanceField((AllocNode)n, field);
                            if(padf == null || !padf.reachable())
                            {
                                return;
                            } else
                            {
                                visitedFlag = visitedFlag | padf.willUpdate;
                                return;
                            }
                        }

                        final SparkField val$field;
                        final OfflineProcessor this$0;

            
            {
                this.this$0 = OfflineProcessor.this;
                field = sparkfield;
                super();
            }
                    }
);
                    break;
                }
                Iterator iterator1 = pn.get_all_points_to_objects().iterator();
                do
                {
                    IVarAbstraction padf;
                    do
                    {
                        if(!iterator1.hasNext())
                            break label0;
                        AllocNode o = (AllocNode)iterator1.next();
                        padf = geomPTA.findInstanceField(o, field);
                    } while(padf == null || !padf.reachable());
                    visitedFlag |= padf.willUpdate;
                } while(!visitedFlag);
                break;
            }
            cons.isActive = visitedFlag;
        }

    }

    protected void buildImpactGraph()
    {
        for(int i = 0; i < n_var; i++)
            varGraph.set(i, null);

        queue.clear();
        Iterator iterator = geomPTA.constraints.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            PlainConstraint cons = (PlainConstraint)iterator.next();
            if(!cons.isActive)
                continue;
            final IVarAbstraction lhs = cons.getLHS();
            final IVarAbstraction rhs = cons.getRHS();
            final SparkField field = cons.f;
            switch(cons.type)
            {
            case 0: // '\0'
            {
                queue.add(Integer.valueOf(rhs.id));
                break;
            }

            case 1: // '\001'
            {
                add_graph_edge(lhs.id, rhs.id);
                break;
            }

            case 2: // '\002'
            {
                IVarAbstraction rep = lhs.getRepresentative();
                if(!rep.hasPTResult())
                {
                    lhs.getWrappedNode().getP2Set().forall(new P2SetVisitor() {

                        public void visit(Node n)
                        {
                            IVarAbstraction padf = geomPTA.findInstanceField((AllocNode)n, field);
                            if(padf == null || !padf.reachable())
                            {
                                return;
                            } else
                            {
                                add_graph_edge(padf.id, rhs.id);
                                return;
                            }
                        }

                        final SparkField val$field;
                        final IVarAbstraction val$rhs;
                        final OfflineProcessor this$0;

            
            {
                this.this$0 = OfflineProcessor.this;
                field = sparkfield;
                rhs = ivarabstraction;
                super();
            }
                    }
);
                } else
                {
                    Iterator iterator1 = rep.get_all_points_to_objects().iterator();
                    while(iterator1.hasNext()) 
                    {
                        AllocNode o = (AllocNode)iterator1.next();
                        IVarAbstraction padf = geomPTA.findInstanceField(o, field);
                        if(padf != null && padf.reachable())
                            add_graph_edge(padf.id, rhs.id);
                    }
                }
                break;
            }

            case 3: // '\003'
            {
                IVarAbstraction rep = rhs.getRepresentative();
                if(!rep.hasPTResult())
                {
                    rhs.getWrappedNode().getP2Set().forall(new P2SetVisitor() {

                        public void visit(Node n)
                        {
                            IVarAbstraction padf = geomPTA.findInstanceField((AllocNode)n, field);
                            if(padf == null || !padf.reachable())
                            {
                                return;
                            } else
                            {
                                add_graph_edge(lhs.id, padf.id);
                                return;
                            }
                        }

                        final SparkField val$field;
                        final IVarAbstraction val$lhs;
                        final OfflineProcessor this$0;

            
            {
                this.this$0 = OfflineProcessor.this;
                field = sparkfield;
                lhs = ivarabstraction;
                super();
            }
                    }
);
                } else
                {
                    Iterator iterator2 = rep.get_all_points_to_objects().iterator();
                    while(iterator2.hasNext()) 
                    {
                        AllocNode o = (AllocNode)iterator2.next();
                        IVarAbstraction padf = geomPTA.findInstanceField(o, field);
                        if(padf != null && padf.reachable())
                            add_graph_edge(lhs.id, padf.id);
                    }
                }
                break;
            }
            }
        } while(true);
    }

    protected void computeWeightsForPts()
    {
        pre_cnt = 0;
        int i;
        for(i = 0; i < n_var; i++)
        {
            pre[i] = -1;
            count[i] = 0;
            rep[i] = i;
            repsize[i] = 1;
            IVarAbstraction node = (IVarAbstraction)int2var.get(i);
            node.top_value = 0x80000000;
        }

        for(i = 0; i < n_var; i++)
            if(pre[i] == -1)
                tarjan_scc(i);

        for(i = 0; i < n_var; i++)
        {
            off_graph_edge p = (off_graph_edge)varGraph.get(i);
            int s = find_parent(i);
            for(; p != null; p = p.next)
            {
                int t = find_parent(p.t);
                if(t != s)
                    count[t]++;
            }

        }

        for(i = 0; i < n_var; i++)
        {
            off_graph_edge p = (off_graph_edge)varGraph.get(i);
            if(p == null || rep[i] == i)
                continue;
            int t = find_parent(i);
            for(; p.next != null; p = p.next);
            p.next = (off_graph_edge)varGraph.get(t);
            varGraph.set(t, varGraph.get(i));
            varGraph.set(i, null);
        }

        queue.clear();
        for(i = 0; i < n_var; i++)
            if(rep[i] == i && count[i] == 0)
                queue.addLast(Integer.valueOf(i));

        i = 0;
        while(!queue.isEmpty()) 
        {
            int s = ((Integer)queue.getFirst()).intValue();
            queue.removeFirst();
            IVarAbstraction node = (IVarAbstraction)int2var.get(s);
            node.top_value = i;
            i += repsize[s];
            off_graph_edge p = (off_graph_edge)varGraph.get(s);
            while(p != null) 
            {
                int t = find_parent(p.t);
                if(t != s && --count[t] == 0)
                    queue.addLast(Integer.valueOf(t));
                p = p.next;
            }
        }
        for(i = n_var - 1; i > -1; i--)
            if(rep[i] != i)
            {
                IVarAbstraction node = (IVarAbstraction)int2var.get(find_parent(i));
                IVarAbstraction me = (IVarAbstraction)int2var.get(i);
                me.top_value = (node.top_value + repsize[node.id]) - 1;
                repsize[node.id]--;
            }

    }

    private off_graph_edge add_graph_edge(int s, int t)
    {
        off_graph_edge e = new off_graph_edge();
        e.s = s;
        e.t = t;
        e.next = (off_graph_edge)varGraph.get(s);
        varGraph.set(s, e);
        return e;
    }

    private void tarjan_scc(int s)
    {
        pre[s] = low[s] = pre_cnt++;
        queue.addLast(Integer.valueOf(s));
        int t;
        for(off_graph_edge p = (off_graph_edge)varGraph.get(s); p != null; p = p.next)
        {
            t = p.t;
            if(pre[t] == -1)
                tarjan_scc(t);
            if(low[t] < low[s])
                low[s] = low[t];
        }

        if(low[s] < pre[s])
            return;
        int w = s;
        do
        {
            t = ((Integer)queue.getLast()).intValue();
            queue.removeLast();
            low[t] += n_var;
            w = merge_nodes(w, t);
        } while(t != s);
    }

    private int find_parent(int v)
    {
        return v != rep[v] ? (rep[v] = find_parent(rep[v])) : v;
    }

    private int merge_nodes(int v1, int v2)
    {
        v1 = find_parent(v1);
        v2 = find_parent(v2);
        if(v1 != v2)
        {
            if(repsize[v1] < repsize[v2])
            {
                int t = v1;
                v1 = v2;
                v2 = t;
            }
            rep[v2] = v1;
            repsize[v1] += repsize[v2];
        }
        return v1;
    }

    private boolean visitedFlag;
    GeomPointsTo geomPTA;
    ZArrayNumberer int2var;
    ArrayList varGraph;
    int pre[];
    int low[];
    int count[];
    int rep[];
    int repsize[];
    Deque queue;
    int pre_cnt;
    int n_var;



}
