// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HeapInsNode.java

package soot.jimple.spark.geom.heapinsE;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jimple.spark.geom.dataMgr.PtSensVisitor;
import soot.jimple.spark.geom.dataRep.*;
import soot.jimple.spark.geom.geomPA.*;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;

// Referenced classes of package soot.jimple.spark.geom.heapinsE:
//            HeapInsIntervalManager

public class HeapInsNode extends IVarAbstraction
{

    public HeapInsNode(Node thisVar)
    {
        complex_cons = null;
        me = thisVar;
    }

    public void deleteAll()
    {
        flowto = null;
        pt_objs = null;
        new_pts = null;
        complex_cons = null;
    }

    public void reconstruct()
    {
        flowto = new HashMap();
        pt_objs = new HashMap();
        new_pts = new HashMap();
        complex_cons = null;
        lrf_value = 0;
    }

    public void do_before_propagation()
    {
        do_pts_interval_merge();
        do_flow_edge_interval_merge();
        Node wrappedNode = getWrappedNode();
        if((wrappedNode instanceof LocalVarNode) && ((LocalVarNode)wrappedNode).isThisPtr())
        {
            SootMethod func = ((LocalVarNode)wrappedNode).getMethod();
            if(!func.isConstructor())
            {
                SootClass defClass = func.getDeclaringClass();
                Hierarchy typeHierarchy = Scene.v().getActiveHierarchy();
                Iterator it = new_pts.keySet().iterator();
                do
                {
                    if(!it.hasNext())
                        break;
                    AllocNode obj = (AllocNode)it.next();
                    if(obj.getType() instanceof RefType)
                    {
                        SootClass sc = ((RefType)obj.getType()).getSootClass();
                        if(defClass != sc)
                            try
                            {
                                SootMethod rt_func = typeHierarchy.resolveConcreteDispatch(sc, func);
                                if(rt_func != func)
                                {
                                    it.remove();
                                    pt_objs.put(obj, (HeapInsIntervalManager)deadManager);
                                }
                            }
                            catch(RuntimeException runtimeexception) { }
                    }
                } while(true);
            }
        }
    }

    public void do_after_propagation()
    {
        HeapInsIntervalManager im;
        for(Iterator iterator = new_pts.values().iterator(); iterator.hasNext(); im.flush())
            im = (HeapInsIntervalManager)iterator.next();

        new_pts = new HashMap();
    }

    public int num_of_diff_objs()
    {
        if(parent != this)
            return getRepresentative().num_of_diff_objs();
        if(pt_objs == null)
            return -1;
        else
            return pt_objs.size();
    }

    public int num_of_diff_edges()
    {
        if(parent != this)
            return getRepresentative().num_of_diff_objs();
        if(flowto == null)
            return -1;
        else
            return flowto.size();
    }

    public boolean add_points_to_3(AllocNode obj, long I1, long I2, long L)
    {
        int code = 0;
        pres.I1 = I1;
        pres.I2 = I2;
        pres.L = L;
        if(I1 == 0L)
            code = I2 != 0L ? 0 : -1;
        else
            code = I2 != 0L ? 2 : 1;
        return addPointsTo(code, obj);
    }

    public boolean add_points_to_4(AllocNode obj, long I1, long l, long l1, 
            long l2)
    {
        return false;
    }

    public boolean add_simple_constraint_3(IVarAbstraction qv, long I1, long I2, long L)
    {
        int code = 0;
        pres.I1 = I1;
        pres.I2 = I2;
        pres.L = L;
        if(I1 == 0L)
            code = I2 != 0L ? 0 : -1;
        else
            code = I2 != 0L ? 2 : 1;
        return addFlowsTo(code, (HeapInsNode)qv);
    }

    public boolean add_simple_constraint_4(IVarAbstraction qv, long I1, long l, long l1, 
            long l2)
    {
        return false;
    }

    public void put_complex_constraint(PlainConstraint cons)
    {
        if(complex_cons == null)
            complex_cons = new Vector();
        complex_cons.add(cons);
    }

    public void drop_duplicates()
    {
        HeapInsIntervalManager im;
        for(Iterator iterator = pt_objs.values().iterator(); iterator.hasNext(); im.removeUselessSegments())
            im = (HeapInsIntervalManager)iterator.next();

    }

    public void propagate(GeomPointsTo ptAnalyzer, IWorklist worklist)
    {
        if(complex_cons == null) goto _L2; else goto _L1
_L1:
        Iterator iterator = new_pts.entrySet().iterator();
_L4:
        if(iterator.hasNext())
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            AllocNode obj = (AllocNode)entry.getKey();
            SegmentNode int_entry1[] = ((HeapInsIntervalManager)entry.getValue()).getFigures();
            Iterator iterator2 = complex_cons.iterator();
            do
            {
                HeapInsNode objn;
                PlainConstraint pcons;
                do
                {
                    if(iterator2.hasNext())
                    {
                        pcons = (PlainConstraint)iterator2.next();
                        objn = (HeapInsNode)ptAnalyzer.findAndInsertInstanceField(obj, pcons.f);
                        if(objn != null)
                            continue;
                        pt_objs.put(obj, (HeapInsIntervalManager)deadManager);
                        entry.setValue((HeapInsIntervalManager)deadManager);
                    }
                    continue; /* Loop/switch isn't completed */
                } while(!objn.willUpdate);
                HeapInsNode qn = (HeapInsNode)pcons.otherSide;
                int i = 0;
                while(i < HeapInsIntervalManager.Divisions) 
                {
                    for(SegmentNode pts = int_entry1[i]; pts != null && pts.is_new; pts = pts.next)
                        switch(pcons.type)
                        {
                        default:
                            break;

                        case 3: // '\003'
                            if(qn.add_simple_constraint_3(objn, pcons.code != 0 ? 0L : pts.I1, pts.I2, pts.L >= 0L ? pts.L : -pts.L))
                                worklist.push(qn);
                            break;

                        case 2: // '\002'
                            if(objn.add_simple_constraint_3(qn, pts.I2, pcons.code != 0 ? 0L : pts.I1, pts.L >= 0L ? pts.L : -pts.L))
                                worklist.push(objn);
                            break;
                        }

                    i++;
                }
            } while(true);
        }
_L2:
        Iterator iterator1 = flowto.entrySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            java.util.Map.Entry entry1 = (java.util.Map.Entry)iterator1.next();
            boolean added = false;
            HeapInsNode qn = (HeapInsNode)entry1.getKey();
            HeapInsIntervalManager him1 = (HeapInsIntervalManager)entry1.getValue();
            SegmentNode int_entry1[] = him1.getFigures();
            boolean has_new_edges = him1.isThereUnprocessedFigures();
            Map objs = ((Map) (has_new_edges ? ((Map) (pt_objs)) : new_pts));
            Iterator iterator3 = objs.entrySet().iterator();
            do
            {
                if(!iterator3.hasNext())
                    break;
                java.util.Map.Entry entry2 = (java.util.Map.Entry)iterator3.next();
                AllocNode obj = (AllocNode)entry2.getKey();
                HeapInsIntervalManager him2 = (HeapInsIntervalManager)entry2.getValue();
                if(him2 != deadManager && ptAnalyzer.castNeverFails(obj.getType(), qn.getWrappedNode().getType()))
                {
                    SegmentNode int_entry2[] = him2.getFigures();
                    int i = 0;
                    while(i < HeapInsIntervalManager.Divisions) 
                    {
                        for(SegmentNode pts = int_entry2[i]; pts != null && (has_new_edges || pts.is_new); pts = pts.next)
                        {
                            for(int j = 0; j < HeapInsIntervalManager.Divisions; j++)
                            {
                                for(SegmentNode pe = int_entry1[j]; pe != null && (pts.is_new || pe.is_new); pe = pe.next)
                                    if(add_new_points_to_tuple(pts, pe, obj, qn))
                                        added = true;

                            }

                        }

                        i++;
                    }
                }
            } while(true);
            if(added)
                worklist.push(qn);
            if(has_new_edges)
                him1.flush();
        } while(true);
        return;
        if(true) goto _L4; else goto _L3
_L3:
    }

    public int count_pts_intervals(AllocNode obj)
    {
        int ret = 0;
        SegmentNode int_entry[] = find_points_to(obj);
        for(int j = 0; j < HeapInsIntervalManager.Divisions; j++)
        {
            for(SegmentNode p = int_entry[j]; p != null; p = p.next)
                ret++;

        }

        return ret;
    }

    public int count_flow_intervals(IVarAbstraction qv)
    {
        int ret = 0;
        SegmentNode int_entry[] = find_flowto((HeapInsNode)qv);
        for(int j = 0; j < HeapInsIntervalManager.Divisions; j++)
        {
            for(SegmentNode p = int_entry[j]; p != null; p = p.next)
                ret++;

        }

        return ret;
    }

    public boolean heap_sensitive_intersection(IVarAbstraction qv)
    {
        HeapInsNode qn = (HeapInsNode)qv;
        Iterator it = pt_objs.keySet().iterator();
        do
        {
            if(!it.hasNext())
                break;
            AllocNode an = (AllocNode)it.next();
            if(!(an instanceof ClassConstantNode) && !(an instanceof StringConstantNode))
            {
                SegmentNode qt[] = qn.find_points_to(an);
                if(qt != null)
                {
                    SegmentNode pt[] = find_points_to(an);
                    int i = 0;
                    while(i < HeapInsIntervalManager.Divisions) 
                    {
                        for(SegmentNode p = pt[i]; p != null; p = p.next)
                        {
                            for(int j = 0; j < HeapInsIntervalManager.Divisions; j++)
                            {
                                for(SegmentNode q = qt[j]; q != null; q = q.next)
                                    if(quick_intersecting_test(p, q))
                                        return true;

                            }

                        }

                        i++;
                    }
                }
            }
        } while(true);
        return false;
    }

    public Set get_all_points_to_objects()
    {
        if(parent != this)
            return getRepresentative().get_all_points_to_objects();
        else
            return pt_objs.keySet();
    }

    public void print_context_sensitive_points_to(PrintStream outPrintStream)
    {
        for(Iterator it = pt_objs.keySet().iterator(); it.hasNext();)
        {
            AllocNode obj = (AllocNode)it.next();
            SegmentNode int_entry[] = find_points_to(obj);
            int j = 0;
            while(j < HeapInsIntervalManager.Divisions) 
            {
                for(SegmentNode p = int_entry[j]; p != null; p = p.next)
                    outPrintStream.println((new StringBuilder()).append("(").append(obj.toString()).append(", ").append(p.I1).append(", ").append(p.I2).append(", ").append(p.L).append(")").toString());

                j++;
            }
        }

    }

    public boolean pointer_interval_points_to(long l, long r, AllocNode obj)
    {
        SegmentNode int_entry[] = find_points_to(obj);
        if(int_entry == null)
            return false;
        if(int_entry[0] != null)
            return true;
        for(int i = 1; i < HeapInsIntervalManager.Divisions; i++)
        {
            for(SegmentNode p = int_entry[i]; p != null; p = p.next)
            {
                long R = p.I1 + p.L;
                if(l <= p.I1 && p.I1 < r || p.I1 <= l && l < R)
                    return true;
            }

        }

        return false;
    }

    public void remove_points_to(AllocNode obj)
    {
        pt_objs.remove(obj);
    }

    public void keepPointsToOnly()
    {
        flowto = null;
        new_pts = null;
        complex_cons = null;
    }

    public int count_new_pts_intervals()
    {
        int ans = 0;
        for(Iterator iterator = new_pts.values().iterator(); iterator.hasNext();)
        {
            HeapInsIntervalManager im = (HeapInsIntervalManager)iterator.next();
            SegmentNode int_entry[] = im.getFigures();
            int i = 0;
            while(i < HeapInsIntervalManager.Divisions) 
            {
                for(SegmentNode p = int_entry[i]; p != null && p.is_new; p = p.next)
                    ans++;

                i++;
            }
        }

        return ans;
    }

    public void get_all_context_sensitive_objects(long l, long r, PtSensVisitor visitor)
    {
        if(parent != this)
        {
            getRepresentative().get_all_context_sensitive_objects(l, r, visitor);
            return;
        }
        GeomPointsTo geomPTA = (GeomPointsTo)Scene.v().getPointsToAnalysis();
        for(Iterator iterator = pt_objs.entrySet().iterator(); iterator.hasNext();)
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            AllocNode obj = (AllocNode)entry.getKey();
            HeapInsIntervalManager im = (HeapInsIntervalManager)entry.getValue();
            SegmentNode int_entry[] = im.getFigures();
            SootMethod sm = obj.getMethod();
            int sm_int = 0;
            long n_contexts = 1L;
            if(sm != null)
            {
                sm_int = geomPTA.getIDFromSootMethod(sm);
                n_contexts = geomPTA.context_size[sm_int];
            }
            int i = 0;
            while(i < HeapInsIntervalManager.Divisions) 
            {
                for(SegmentNode p = int_entry[i]; p != null; p = p.next)
                {
                    long R = p.I1 + p.L;
                    long objL = -1L;
                    long objR = -1L;
                    if(i == 0)
                    {
                        objL = p.I2;
                        objR = p.I2 + p.L;
                    } else
                    if(l <= p.I1 && p.I1 < r)
                    {
                        if(i != 1)
                        {
                            long d = r - p.I1;
                            if(d > p.L)
                                d = p.L;
                            objL = p.I2;
                            objR = objL + d;
                        } else
                        {
                            objL = 1L;
                            objR = 1L + n_contexts;
                        }
                    } else
                    if(p.I1 <= l && l < R)
                        if(i != 1)
                        {
                            long d = R - l;
                            if(R > r)
                                d = r - l;
                            objL = (p.I2 + l) - p.I1;
                            objR = objL + d;
                        } else
                        {
                            objL = 1L;
                            objR = 1L + n_contexts;
                        }
                    if(objL != -1L && objR != -1L)
                        visitor.visit(obj, objL, objR, sm_int);
                }

                i++;
            }
        }

    }

    public void injectPts()
    {
        final GeomPointsTo geomPTA = (GeomPointsTo)Scene.v().getPointsToAnalysis();
        pt_objs = new HashMap();
        me.getP2Set().forall(new P2SetVisitor() {

            public void visit(Node n)
            {
                if(geomPTA.isValidGeometricNode(n))
                    pt_objs.put((AllocNode)n, (HeapInsIntervalManager)this$0);
            }

            final GeomPointsTo val$geomPTA;
            final HeapInsNode this$0;

            
            {
                this.this$0 = HeapInsNode.this;
                geomPTA = geompointsto;
                super();
            }
        }
);
        new_pts = null;
    }

    public boolean isDeadObject(AllocNode obj)
    {
        return pt_objs.get(obj) == deadManager;
    }

    private SegmentNode[] find_flowto(HeapInsNode qv)
    {
        HeapInsIntervalManager im = (HeapInsIntervalManager)flowto.get(qv);
        if(im == null)
            return null;
        else
            return im.getFigures();
    }

    private SegmentNode[] find_points_to(AllocNode obj)
    {
        HeapInsIntervalManager im = (HeapInsIntervalManager)pt_objs.get(obj);
        if(im == null)
            return null;
        else
            return im.getFigures();
    }

    private void do_pts_interval_merge()
    {
        HeapInsIntervalManager him;
        for(Iterator iterator = new_pts.values().iterator(); iterator.hasNext(); him.mergeFigures(Parameters.max_pts_budget))
            him = (HeapInsIntervalManager)iterator.next();

    }

    private void do_flow_edge_interval_merge()
    {
        HeapInsIntervalManager him;
        for(Iterator iterator = flowto.values().iterator(); iterator.hasNext(); him.mergeFigures(Parameters.max_cons_budget))
            him = (HeapInsIntervalManager)iterator.next();

    }

    private boolean addPointsTo(int code, AllocNode obj)
    {
        HeapInsIntervalManager im = (HeapInsIntervalManager)pt_objs.get(obj);
        if(im == null)
        {
            im = new HeapInsIntervalManager();
            pt_objs.put(obj, im);
        } else
        if(im == deadManager)
            return false;
        if(im.addNewFigure(code, pres) != null)
        {
            new_pts.put(obj, im);
            return true;
        } else
        {
            return false;
        }
    }

    private boolean addFlowsTo(int code, HeapInsNode qv)
    {
        HeapInsIntervalManager im = (HeapInsIntervalManager)flowto.get(qv);
        if(im == null)
        {
            im = new HeapInsIntervalManager();
            flowto.put(qv, im);
        }
        return im.addNewFigure(code, pres) != null;
    }

    private static boolean add_new_points_to_tuple(SegmentNode pts, SegmentNode pe, AllocNode obj, HeapInsNode qn)
    {
        int code = 0;
        if(pts.I1 == 0L || pe.I1 == 0L)
        {
            if(pe.I2 != 0L)
            {
                pres.I1 = pe.I2;
                pres.I2 = 0L;
                pres.L = pe.L;
                code = 1;
            } else
            {
                pres.I1 = 0L;
                pres.I2 = pts.I2;
                pres.L = pts.L;
                code = pts.I2 != 0L ? 0 : -1;
            }
        } else
        {
            long interI = pe.I1 >= pts.I1 ? pe.I1 : pts.I1;
            long interJ = pe.I1 + pe.L >= pts.I1 + pts.L ? pts.I1 + pts.L : pe.I1 + pe.L;
            if(interI >= interJ)
                return false;
            pres.I1 = pe.I2 != 0L ? (interI - pe.I1) + pe.I2 : 0L;
            pres.I2 = pts.I2 != 0L ? (interI - pts.I1) + pts.I2 : 0L;
            pres.L = interJ - interI;
            if(pres.I1 == 0L)
                code = pres.I2 != 0L ? 0 : -1;
            else
                code = pres.I2 != 0L ? 2 : 1;
        }
        return qn.addPointsTo(code, obj);
    }

    private static boolean quick_intersecting_test(SegmentNode p, SegmentNode q)
    {
        if(p.I2 == 0L || q.I2 == 0L)
            return true;
        if(p.I2 >= q.I2)
            return p.I2 < q.I2 + (q.L >= 0L ? q.L : -q.L);
        else
            return q.I2 < p.I2 + (p.L >= 0L ? p.L : -p.L);
    }

    public HashMap flowto;
    public HashMap pt_objs;
    public Map new_pts;
    public Vector complex_cons;

    static 
    {
        stubManager = new HeapInsIntervalManager();
        pres = new RectangleNode(0L, 0L, 0x7ffffffffffffffeL, 0x7ffffffffffffffeL);
        stubManager.addNewFigure(-1, pres);
        deadManager = new HeapInsIntervalManager();
    }

}
