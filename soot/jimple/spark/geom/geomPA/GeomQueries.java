// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeomQueries.java

package soot.jimple.spark.geom.geomPA;

import java.util.*;
import soot.*;
import soot.jimple.spark.geom.dataMgr.*;
import soot.jimple.spark.geom.dataRep.*;
import soot.jimple.spark.pag.*;
import soot.jimple.toolkits.callgraph.Edge;

// Referenced classes of package soot.jimple.spark.geom.geomPA:
//            Constants, GeomPointsTo, IVarAbstraction, Parameters

public class GeomQueries
{

    public GeomQueries(GeomPointsTo geom_pta)
    {
        geomPTA = null;
        prop_initialized = false;
        geomPTA = geom_pta;
        n_func = geomPTA.n_func;
        vis_cg = geomPTA.vis_cg;
        rep_cg = geomPTA.rep_cg;
        scc_size = geomPTA.scc_size;
        block_num = geomPTA.block_num;
        max_context_size_block = geomPTA.max_context_size_block;
        call_graph = new CgEdge[n_func];
        Arrays.fill(call_graph, null);
        in_degree = new int[n_func];
        Arrays.fill(in_degree, 0);
        CgEdge raw_call_graph[] = geomPTA.call_graph;
        for(int i = 0; i < n_func; i++)
        {
            if(vis_cg[i] == 0)
                continue;
            CgEdge p = raw_call_graph[i];
            int rep = rep_cg[i];
            for(; p != null; p = p.next)
                if(!p.scc_edge)
                {
                    CgEdge q = p.duplicate();
                    q.next = call_graph[rep];
                    call_graph[rep] = q;
                    in_degree[rep_cg[q.t]]++;
                }

        }

    }

    private void prepareIntervalPropagations()
    {
        if(prop_initialized)
            return;
        top_rank = new int[n_func];
        Arrays.fill(top_rank, 0);
        topQ = new LinkedList();
        topQ.add(Integer.valueOf(0));
        while(!topQ.isEmpty()) 
        {
            int s = ((Integer)topQ.poll()).intValue();
            CgEdge p = call_graph[s];
            while(p != null) 
            {
                int t = p.t;
                int rep_t = rep_cg[t];
                int w = top_rank[s] + 1;
                if(top_rank[rep_t] < w)
                    top_rank[rep_t] = w;
                if(--in_degree[rep_t] == 0)
                    topQ.add(Integer.valueOf(rep_t));
                p = p.next;
            }
        }
        contextsForMethods = new ContextsCollector[n_func];
        for(int i = 0; i < n_func; i++)
        {
            ContextsCollector cc = new ContextsCollector();
            cc.setBudget(Parameters.qryBudgetSize);
            contextsForMethods[i] = cc;
        }

        prop_initialized = true;
    }

    protected boolean dfsScanSubgraph(int s, int target)
    {
        int rep_s = rep_cg[s];
        int rep_target = rep_cg[target];
        if(rep_s == rep_target)
            return true;
        s = rep_s;
        boolean reachable = false;
        for(CgEdge p = call_graph[s]; p != null; p = p.next)
        {
            int t = p.t;
            int rep_t = rep_cg[t];
            if(in_degree[rep_t] != 0 || top_rank[rep_t] <= top_rank[rep_target] && dfsScanSubgraph(t, target))
            {
                in_degree[rep_t]++;
                reachable = true;
            }
        }

        return reachable;
    }

    protected void transferInSCC(int s, int t, long L, long R, ContextsCollector tContexts)
    {
        if(s == t && scc_size[s] == 1)
        {
            tContexts.insert(L, R);
            return;
        }
        int n_blocks = block_num[t];
        long block_size = max_context_size_block[rep_cg[s]];
        long offset = (L - 1L) % block_size;
        long ctxtLength = R - L;
        long block_offset = 0L;
        for(int i = 0; i < n_blocks; i++)
        {
            long lEnd = 1L + offset + block_offset;
            long rEnd = lEnd + ctxtLength;
            tContexts.insert(lEnd, rEnd);
            block_offset += block_size;
        }

    }

    protected boolean propagateIntervals(int start, long L, long R, int target)
    {
        if(!dfsScanSubgraph(start, target))
            return false;
        int rep_start = rep_cg[start];
        int rep_target = rep_cg[target];
        ContextsCollector targetContexts = contextsForMethods[target];
        if(rep_start == rep_target)
        {
            transferInSCC(start, target, L, R, targetContexts);
        } else
        {
            transferInSCC(start, rep_start, L, R, contextsForMethods[rep_start]);
            topQ.clear();
            topQ.add(Integer.valueOf(rep_start));
            ContextsCollector sContexts;
            for(; !topQ.isEmpty(); sContexts.clear())
            {
                int s = ((Integer)topQ.poll()).intValue();
                sContexts = contextsForMethods[s];
                for(CgEdge p = call_graph[s]; p != null; p = p.next)
                {
                    int t = p.t;
                    int rep_t = rep_cg[t];
                    if(in_degree[rep_t] == 0)
                        continue;
                    ContextsCollector reptContexts = contextsForMethods[rep_t];
                    long block_size = max_context_size_block[s];
                    for(Iterator iterator = sContexts.bars.iterator(); iterator.hasNext();)
                    {
                        SimpleInterval si = (SimpleInterval)iterator.next();
                        long in_block_offset = (si.L - 1L) % block_size;
                        long newL = p.map_offset + in_block_offset;
                        long newR = (si.R - si.L) + newL;
                        if(rep_t == rep_target)
                            transferInSCC(t, target, newL, newR, targetContexts);
                        else
                            transferInSCC(t, rep_t, newL, newR, reptContexts);
                    }

                    if(--in_degree[rep_t] == 0 && rep_t != rep_target)
                        topQ.add(Integer.valueOf(rep_t));
                }

            }

        }
        return true;
    }

    public boolean contextsGoBy(Edge sootEdge, Local l, PtSensVisitor visitor)
    {
        CgEdge ctxt = geomPTA.getInternalEdgeFromSootEdge(sootEdge);
        if(ctxt == null || ctxt.is_obsoleted)
            return false;
        LocalVarNode vn = geomPTA.findLocalVarNode(l);
        if(vn == null)
            return false;
        IVarAbstraction pn = geomPTA.findInternalNode(vn);
        if(pn == null)
            return false;
        pn = pn.getRepresentative();
        if(!pn.hasPTResult())
            return false;
        SootMethod sm = vn.getMethod();
        int target = geomPTA.getIDFromSootMethod(sm);
        if(target == -1)
            return false;
        long L = ctxt.map_offset;
        long R = L + max_context_size_block[rep_cg[ctxt.s]];
        if(!$assertionsDisabled && L >= R)
            throw new AssertionError();
        visitor.prepare();
        prepareIntervalPropagations();
        if(propagateIntervals(ctxt.t, L, R, target))
        {
            ContextsCollector targetContexts = contextsForMethods[target];
            SimpleInterval si;
            for(Iterator iterator = targetContexts.bars.iterator(); iterator.hasNext(); pn.get_all_context_sensitive_objects(si.L, si.R, visitor))
            {
                si = (SimpleInterval)iterator.next();
                if(!$assertionsDisabled && si.L >= si.R)
                    throw new AssertionError();
            }

            targetContexts.clear();
        }
        visitor.finish();
        return visitor.numOfDiffObjects() != 0;
    }

    /**
     * @deprecated Method contexsByAnyCallEdge is deprecated
     */

    public boolean contexsByAnyCallEdge(Edge sootEdge, Local l, PtSensVisitor visitor)
    {
        return contextsGoBy(sootEdge, l, visitor);
    }

    public boolean contextsGoBy(Edge sootEdge, Local l, SparkField field, PtSensVisitor visitor)
    {
        Obj_full_extractor pts_l = new Obj_full_extractor();
        if(!contextsGoBy(sootEdge, l, ((PtSensVisitor) (pts_l))))
            return false;
        visitor.prepare();
        Iterator iterator = pts_l.outList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IntervalContextVar icv = (IntervalContextVar)iterator.next();
            AllocNode obj = (AllocNode)icv.var;
            AllocDotField obj_f = geomPTA.findAllocDotField(obj, field);
            if(obj_f != null)
            {
                IVarAbstraction objField = geomPTA.findInternalNode(obj_f);
                if(objField != null)
                {
                    long L = icv.L;
                    long R = icv.R;
                    if(!$assertionsDisabled && L >= R)
                        throw new AssertionError();
                    objField.get_all_context_sensitive_objects(L, R, visitor);
                }
            }
        } while(true);
        pts_l = null;
        visitor.finish();
        return visitor.numOfDiffObjects() != 0;
    }

    /**
     * @deprecated Method contextsByAnyCallEdge is deprecated
     */

    public boolean contextsByAnyCallEdge(Edge sootEdge, Local l, SparkField field, PtSensVisitor visitor)
    {
        return contextsGoBy(sootEdge, l, visitor);
    }

    public boolean kCFA(Edge callEdgeChain[], Local l, PtSensVisitor visitor)
    {
        SootMethod firstMethod = callEdgeChain[0].src();
        int firstMethodID = geomPTA.getIDFromSootMethod(firstMethod);
        if(firstMethodID == -1)
            return false;
        LocalVarNode vn = geomPTA.findLocalVarNode(l);
        if(vn == null)
            return false;
        IVarAbstraction pn = geomPTA.findInternalNode(vn);
        if(pn == null)
            return false;
        pn = pn.getRepresentative();
        if(!pn.hasPTResult())
            return false;
        SootMethod sm = vn.getMethod();
        if(geomPTA.getIDFromSootMethod(sm) == -1)
            return false;
        visitor.prepare();
        long L = 1L;
        for(int i = 0; i < callEdgeChain.length; i++)
        {
            Edge sootEdge = callEdgeChain[i];
            CgEdge ctxt = geomPTA.getInternalEdgeFromSootEdge(sootEdge);
            if(ctxt == null || ctxt.is_obsoleted)
                return false;
            int caller = geomPTA.getIDFromSootMethod(sootEdge.src());
            long block_size = max_context_size_block[rep_cg[caller]];
            long in_block_offset = (L - 1L) % block_size;
            L = ctxt.map_offset + in_block_offset;
        }

        long ctxtLength = max_context_size_block[rep_cg[firstMethodID]];
        long R = L + ctxtLength;
        pn.get_all_context_sensitive_objects(L, R, visitor);
        visitor.finish();
        return visitor.numOfDiffObjects() != 0;
    }

    /**
     * @deprecated Method contextsByCallChain is deprecated
     */

    public boolean contextsByCallChain(Edge callEdgeChain[], Local l, PtSensVisitor visitor)
    {
        return kCFA(callEdgeChain, l, visitor);
    }

    public boolean kCFA(Edge callEdgeChain[], Local l, SparkField field, PtSensVisitor visitor)
    {
        Obj_full_extractor pts_l = new Obj_full_extractor();
        if(!kCFA(callEdgeChain, l, ((PtSensVisitor) (pts_l))))
            return false;
        visitor.prepare();
        Iterator iterator = pts_l.outList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            IntervalContextVar icv = (IntervalContextVar)iterator.next();
            AllocNode obj = (AllocNode)icv.var;
            AllocDotField obj_f = geomPTA.findAllocDotField(obj, field);
            if(obj_f != null)
            {
                IVarAbstraction objField = geomPTA.findInternalNode(obj_f);
                if(objField != null)
                {
                    long L = icv.L;
                    long R = icv.R;
                    if(!$assertionsDisabled && L >= R)
                        throw new AssertionError();
                    objField.get_all_context_sensitive_objects(L, R, visitor);
                }
            }
        } while(true);
        pts_l = null;
        visitor.finish();
        return visitor.numOfDiffObjects() != 0;
    }

    /**
     * @deprecated Method contextsByCallChain is deprecated
     */

    public boolean contextsByCallChain(Edge callEdgeChain[], Local l, SparkField field, PtSensVisitor visitor)
    {
        return kCFA(callEdgeChain, l, field, visitor);
    }

    public boolean isAliasCI(Local l1, Local l2)
    {
        PointsToSet pts1 = geomPTA.reachingObjects(l1);
        PointsToSet pts2 = geomPTA.reachingObjects(l2);
        return pts1.hasNonEmptyIntersection(pts2);
    }

    public boolean isAlias(IVarAbstraction pn1, IVarAbstraction pn2)
    {
        pn1 = pn1.getRepresentative();
        pn2 = pn2.getRepresentative();
        if(!pn1.hasPTResult() || !pn2.hasPTResult())
        {
            VarNode vn1 = (VarNode)pn1.getWrappedNode();
            VarNode vn2 = (VarNode)pn2.getWrappedNode();
            return isAliasCI((Local)vn1.getVariable(), (Local)vn2.getVariable());
        } else
        {
            return pn1.heap_sensitive_intersection(pn2);
        }
    }

    public boolean isAlias(Local l1, Local l2)
    {
        LocalVarNode vn1 = geomPTA.findLocalVarNode(l1);
        LocalVarNode vn2 = geomPTA.findLocalVarNode(l2);
        if(vn1 == null || vn2 == null)
            return false;
        IVarAbstraction pn1 = geomPTA.findInternalNode(vn1);
        IVarAbstraction pn2 = geomPTA.findInternalNode(vn2);
        if(pn1 == null || pn2 == null)
            return isAliasCI(l1, l2);
        pn1 = pn1.getRepresentative();
        pn2 = pn2.getRepresentative();
        if(!pn1.hasPTResult() || !pn2.hasPTResult())
            return isAliasCI(l1, l2);
        else
            return pn1.heap_sensitive_intersection(pn2);
    }

    protected GeomPointsTo geomPTA;
    protected int n_func;
    protected CgEdge call_graph[];
    protected int vis_cg[];
    protected int rep_cg[];
    protected int scc_size[];
    protected int block_num[];
    protected long max_context_size_block[];
    protected int top_rank[];
    private boolean prop_initialized;
    private Queue topQ;
    private int in_degree[];
    private ContextsCollector contextsForMethods[];
    static final boolean $assertionsDisabled = !soot/jimple/spark/geom/geomPA/GeomQueries.desiredAssertionStatus();

}
