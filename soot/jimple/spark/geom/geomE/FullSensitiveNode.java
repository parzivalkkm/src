// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FullSensitiveNode.java

package soot.jimple.spark.geom.geomE;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jimple.spark.geom.dataMgr.PtSensVisitor;
import soot.jimple.spark.geom.dataRep.*;
import soot.jimple.spark.geom.geomPA.*;
import soot.jimple.spark.pag.*;
import soot.jimple.spark.sets.P2SetVisitor;
import soot.jimple.spark.sets.PointsToSetInternal;

// Referenced classes of package soot.jimple.spark.geom.geomE:
//            GeometricManager

public class FullSensitiveNode extends IVarAbstraction
{

    public FullSensitiveNode(Node thisVar)
    {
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

    public void keepPointsToOnly()
    {
        flowto = null;
        new_pts = null;
        complex_cons = null;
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
                                    pt_objs.put(obj, (GeometricManager)deadManager);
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
        if(new_pts.size() > 0)
        {
            GeometricManager gm;
            for(Iterator iterator = new_pts.values().iterator(); iterator.hasNext(); gm.flush())
                gm = (GeometricManager)iterator.next();

        }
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
        pres.I1 = I1;
        pres.I2 = I2;
        pres.L = L;
        return addPointsTo(0, obj);
    }

    public boolean add_points_to_4(AllocNode obj, long I1, long I2, long L1, 
            long L2)
    {
        pres.I1 = I1;
        pres.I2 = I2;
        pres.L = L1;
        pres.L_prime = L2;
        return addPointsTo(1, obj);
    }

    public boolean add_simple_constraint_3(IVarAbstraction qv, long I1, long I2, long L)
    {
        pres.I1 = I1;
        pres.I2 = I2;
        pres.L = L;
        return addFlowsTo(0, qv);
    }

    public boolean add_simple_constraint_4(IVarAbstraction qv, long I1, long I2, long L1, 
            long L2)
    {
        pres.I1 = I1;
        pres.I2 = I2;
        pres.L = L1;
        pres.L_prime = L2;
        return addFlowsTo(1, qv);
    }

    public void put_complex_constraint(PlainConstraint cons)
    {
        if(complex_cons == null)
            complex_cons = new Vector();
        complex_cons.add(cons);
    }

    public void drop_duplicates()
    {
        GeometricManager gm;
        for(Iterator iterator = pt_objs.values().iterator(); iterator.hasNext(); gm.removeUselessSegments())
            gm = (GeometricManager)iterator.next();

    }

    public void propagate(GeomPointsTo ptAnalyzer, IWorklist worklist)
    {
        if(pt_objs.size() == 0)
            return;
        if(complex_cons == null) goto _L2; else goto _L1
_L1:
        Iterator iterator = new_pts.entrySet().iterator();
_L4:
        if(iterator.hasNext())
        {
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            AllocNode obj = (AllocNode)entry.getKey();
            SegmentNode entry_pts[] = ((GeometricManager)entry.getValue()).getFigures();
            Iterator iterator2 = complex_cons.iterator();
            do
            {
                FullSensitiveNode objn;
                PlainConstraint pcons;
                do
                {
                    if(iterator2.hasNext())
                    {
                        pcons = (PlainConstraint)iterator2.next();
                        objn = (FullSensitiveNode)ptAnalyzer.findInstanceField(obj, pcons.f);
                        if(objn != null)
                            continue;
                        pt_objs.put(obj, (GeometricManager)deadManager);
                        entry.setValue((GeometricManager)deadManager);
                    }
                    continue; /* Loop/switch isn't completed */
                } while(!objn.willUpdate);
                FullSensitiveNode qn = (FullSensitiveNode)pcons.otherSide;
                int i = 0;
                while(i < 2) 
                {
                    for(SegmentNode pts = entry_pts[i]; pts != null && pts.is_new; pts = pts.next)
                        switch(pcons.type)
                        {
                        default:
                            break;

                        case 3: // '\003'
                            if(instantiateStoreConstraint(qn, objn, pts, pcons.code << 8 | i))
                                worklist.push(qn);
                            break;

                        case 2: // '\002'
                            if(instantiateLoadConstraint(objn, qn, pts, pcons.code << 8 | i))
                                worklist.push(objn);
                            break;
                        }

                    i++;
                }
            } while(true);
        }
_L2:
        if(flowto.size() == 0)
            return;
        Iterator iterator1 = flowto.entrySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            java.util.Map.Entry entry1 = (java.util.Map.Entry)iterator1.next();
            boolean added = false;
            FullSensitiveNode qn = (FullSensitiveNode)entry1.getKey();
            GeometricManager gm1 = (GeometricManager)entry1.getValue();
            SegmentNode entry_pe[] = gm1.getFigures();
            if(gm1.isThereUnprocessedFigures())
            {
                Iterator iterator3 = pt_objs.entrySet().iterator();
                do
                {
                    if(!iterator3.hasNext())
                        break;
                    java.util.Map.Entry entry2 = (java.util.Map.Entry)iterator3.next();
                    AllocNode obj = (AllocNode)entry2.getKey();
                    GeometricManager gm2 = (GeometricManager)entry2.getValue();
                    if(gm2 != deadManager && ptAnalyzer.castNeverFails(obj.getType(), qn.getType()))
                    {
                        SegmentNode entry_pts[] = gm2.getFigures();
                        boolean hasNewPointsTo = gm2.isThereUnprocessedFigures();
                        int j = 0;
                        while(j < 2) 
                        {
                            for(SegmentNode pe = entry_pe[j]; pe != null && (pe.is_new || hasNewPointsTo); pe = pe.next)
                            {
                                for(int i = 0; i < 2; i++)
                                {
                                    for(SegmentNode pts = entry_pts[i]; pts != null && (pts.is_new || pe.is_new); pts = pts.next)
                                        if(reasonAndPropagate(qn, obj, pts, pe, i << 8 | j))
                                            added = true;

                                }

                            }

                            j++;
                        }
                    }
                } while(true);
                gm1.flush();
            } else
            {
                Iterator iterator4 = new_pts.entrySet().iterator();
                do
                {
                    if(!iterator4.hasNext())
                        break;
                    java.util.Map.Entry entry2 = (java.util.Map.Entry)iterator4.next();
                    AllocNode obj = (AllocNode)entry2.getKey();
                    GeometricManager gm2 = (GeometricManager)entry2.getValue();
                    if(gm2 != deadManager && ptAnalyzer.castNeverFails(obj.getType(), qn.getType()))
                    {
                        SegmentNode entry_pts[] = gm2.getFigures();
                        int i = 0;
                        while(i < 2) 
                        {
                            for(SegmentNode pts = entry_pts[i]; pts != null && pts.is_new; pts = pts.next)
                            {
                                for(int j = 0; j < 2; j++)
                                {
                                    for(SegmentNode pe = entry_pe[j]; pe != null; pe = pe.next)
                                        if(reasonAndPropagate(qn, obj, pts, pe, i << 8 | j))
                                            added = true;

                                }

                            }

                            i++;
                        }
                    }
                } while(true);
            }
            if(added)
                worklist.push(qn);
        } while(true);
        return;
        if(true) goto _L4; else goto _L3
_L3:
    }

    public boolean isDeadObject(AllocNode obj)
    {
        return pt_objs.get(obj) == deadManager;
    }

    public int count_pts_intervals(AllocNode obj)
    {
        int ret = 0;
        SegmentNode int_entry[] = find_points_to(obj);
        for(int j = 0; j < 2; j++)
        {
            for(SegmentNode p = int_entry[j]; p != null; p = p.next)
                ret++;

        }

        return ret;
    }

    public int count_flow_intervals(IVarAbstraction qv)
    {
        int ret = 0;
        SegmentNode int_entry[] = find_flowto((FullSensitiveNode)qv);
        for(int j = 0; j < 2; j++)
        {
            for(SegmentNode p = int_entry[j]; p != null; p = p.next)
                ret++;

        }

        return ret;
    }

    public boolean heap_sensitive_intersection(IVarAbstraction qv)
    {
        FullSensitiveNode qn = (FullSensitiveNode)qv;
        boolean localToSameMethod = enclosingMethod() == qv.enclosingMethod();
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
                    while(i < 2) 
                    {
                        for(SegmentNode p = pt[i]; p != null; p = p.next)
                        {
                            for(int j = 0; j < 2; j++)
                            {
                                for(SegmentNode q = qt[j]; q != null; q = q.next)
                                {
                                    if(localToSameMethod)
                                    {
                                        if(p.intersect(q))
                                            return true;
                                        continue;
                                    }
                                    if(p.projYIntersect(q))
                                        return true;
                                }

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
            while(j < 2) 
            {
                for(SegmentNode p = int_entry[j]; p != null; p = p.next)
                {
                    outPrintStream.print((new StringBuilder()).append("(").append(obj.toString()).append(", ").append(p.I1).append(", ").append(p.I2).append(", ").append(p.L).append(", ").toString());
                    if(p instanceof RectangleNode)
                        outPrintStream.print((new StringBuilder()).append(((RectangleNode)p).L_prime).append(", ").toString());
                    outPrintStream.println((new StringBuilder()).append(symbols[j]).append(")").toString());
                }

                j++;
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
                    pt_objs.put((AllocNode)n, (GeometricManager)this$0);
            }

            final GeomPointsTo val$geomPTA;
            final FullSensitiveNode this$0;

            
            {
                this.this$0 = FullSensitiveNode.this;
                geomPTA = geompointsto;
                super();
            }
        }
);
        new_pts = null;
    }

    public boolean pointer_interval_points_to(long l, long r, AllocNode obj)
    {
        SegmentNode int_entry[] = find_points_to(obj);
        for(int i = 0; i < 2; i++)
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

    public void get_all_context_sensitive_objects(long l, long r, PtSensVisitor visitor)
    {
        if(parent != this)
        {
            getRepresentative().get_all_context_sensitive_objects(l, r, visitor);
            return;
        }
        GeomPointsTo geomPTA = (GeomPointsTo)Scene.v().getPointsToAnalysis();
        Iterator iterator = pt_objs.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            AllocNode obj = (AllocNode)entry.getKey();
            SootMethod sm = obj.getMethod();
            int sm_int = geomPTA.getIDFromSootMethod(sm);
            if(sm_int != -1)
            {
                GeometricManager gm = (GeometricManager)entry.getValue();
                SegmentNode int_entry[] = gm.getFigures();
                int i = 0;
                while(i < 2) 
                {
                    for(SegmentNode p = int_entry[i]; p != null; p = p.next)
                    {
                        long L = p.I1;
                        long R = L + p.L;
                        long objL = -1L;
                        long objR = -1L;
                        if(l <= L && L < r)
                        {
                            if(i == 0)
                            {
                                long d = r - L;
                                if(R < r)
                                    d = p.L;
                                objL = p.I2;
                                objR = objL + d;
                            } else
                            {
                                objL = p.I2;
                                objR = p.I2 + ((RectangleNode)p).L_prime;
                            }
                        } else
                        if(L <= l && l < R)
                            if(i == 0)
                            {
                                long d = R - l;
                                if(R > r)
                                    d = r - l;
                                objL = (p.I2 + l) - L;
                                objR = objL + d;
                            } else
                            {
                                objL = p.I2;
                                objR = p.I2 + ((RectangleNode)p).L_prime;
                            }
                        if(objL != -1L && objR != -1L)
                            visitor.visit(obj, objL, objR, sm_int);
                    }

                    i++;
                }
            }
        } while(true);
    }

    public int count_new_pts_intervals()
    {
        int ans = 0;
        for(Iterator iterator = new_pts.values().iterator(); iterator.hasNext();)
        {
            GeometricManager gm = (GeometricManager)iterator.next();
            SegmentNode int_entry[] = gm.getFigures();
            int i = 0;
            while(i < 2) 
            {
                for(SegmentNode p = int_entry[i]; p != null && p.is_new; p = p.next)
                    ans++;

                i++;
            }
        }

        return ans;
    }

    private boolean addPointsTo(int code, AllocNode obj)
    {
        GeometricManager gm = (GeometricManager)pt_objs.get(obj);
        if(gm == null)
        {
            gm = new GeometricManager();
            pt_objs.put(obj, gm);
        } else
        if(gm == deadManager)
            return false;
        SegmentNode p = gm.addNewFigure(code, pres);
        if(p != null)
        {
            new_pts.put(obj, gm);
            return true;
        } else
        {
            return false;
        }
    }

    private boolean addFlowsTo(int code, IVarAbstraction qv)
    {
        GeometricManager gm = (GeometricManager)flowto.get(qv);
        if(gm == null)
        {
            gm = new GeometricManager();
            flowto.put((FullSensitiveNode)qv, gm);
        }
        return gm.addNewFigure(code, pres) != null;
    }

    private void do_pts_interval_merge()
    {
        GeometricManager gm;
        for(Iterator iterator = new_pts.values().iterator(); iterator.hasNext(); gm.mergeFigures(Parameters.max_pts_budget))
            gm = (GeometricManager)iterator.next();

    }

    private void do_flow_edge_interval_merge()
    {
        GeometricManager gm;
        for(Iterator iterator = flowto.values().iterator(); iterator.hasNext(); gm.mergeFigures(Parameters.max_cons_budget))
            gm = (GeometricManager)iterator.next();

    }

    private SegmentNode[] find_flowto(FullSensitiveNode qv)
    {
        GeometricManager im = (GeometricManager)flowto.get(qv);
        return im != null ? im.getFigures() : null;
    }

    private SegmentNode[] find_points_to(AllocNode obj)
    {
        GeometricManager im = (GeometricManager)pt_objs.get(obj);
        return im != null ? im.getFigures() : null;
    }

    private static int infer_pts_is_one_to_one(SegmentNode pts, SegmentNode pe, int code)
    {
        long interI = pe.I1 >= pts.I1 ? pe.I1 : pts.I1;
        long interJ = pe.I1 + pe.L >= pts.I1 + pts.L ? pts.I1 + pts.L : pe.I1 + pe.L;
        if(interI < interJ)
            switch(code)
            {
            case 0: // '\0'
                pres.I1 = (interI - pe.I1) + pe.I2;
                pres.I2 = (interI - pts.I1) + pts.I2;
                pres.L = interJ - interI;
                return 0;

            case 1: // '\001'
                pres.I1 = pe.I2;
                pres.I2 = (interI - pts.I1) + pts.I2;
                pres.L = ((RectangleNode)pe).L_prime;
                pres.L_prime = interJ - interI;
                return 1;
            }
        return -1;
    }

    private static int infer_pts_is_many_to_many(RectangleNode pts, SegmentNode pe, int code)
    {
        long interI = pe.I1 >= pts.I1 ? pe.I1 : pts.I1;
        long interJ = pe.I1 + pe.L >= pts.I1 + pts.L ? pts.I1 + pts.L : pe.I1 + pe.L;
        if(interI < interJ)
        {
            switch(code)
            {
            case 0: // '\0'
                pres.I1 = (interI - pe.I1) + pe.I2;
                pres.I2 = pts.I2;
                pres.L = interJ - interI;
                pres.L_prime = pts.L_prime;
                break;

            case 1: // '\001'
                pres.I1 = pe.I2;
                pres.I2 = pts.I2;
                pres.L = ((RectangleNode)pe).L_prime;
                pres.L_prime = pts.L_prime;
                break;
            }
            return 1;
        } else
        {
            return -1;
        }
    }

    private static boolean reasonAndPropagate(FullSensitiveNode qn, AllocNode obj, SegmentNode pts, SegmentNode pe, int code)
    {
        int ret_type = -1;
        switch(code >> 8)
        {
        case 0: // '\0'
            ret_type = infer_pts_is_one_to_one(pts, pe, code & 0xff);
            break;

        case 1: // '\001'
            ret_type = infer_pts_is_many_to_many((RectangleNode)pts, pe, code & 0xff);
            break;
        }
        if(ret_type != -1)
            return qn.addPointsTo(ret_type, obj);
        else
            return false;
    }

    private static boolean instantiateLoadConstraint(FullSensitiveNode objn, FullSensitiveNode qn, SegmentNode pts, int code)
    {
        int ret_type = -1;
        if(code >> 8 == 0)
        {
            pres.I1 = pts.I2;
            pres.I2 = pts.I1;
            switch(code & 0xff)
            {
            case 0: // '\0'
                pres.L = pts.L;
                ret_type = 0;
                break;

            case 1: // '\001'
                pres.L = ((RectangleNode)pts).L_prime;
                pres.L_prime = pts.L;
                ret_type = 1;
                break;
            }
        } else
        {
            pres.I1 = pts.I2;
            pres.I2 = 1L;
            pres.L_prime = 1L;
            switch(code & 0xff)
            {
            case 0: // '\0'
                pres.L = pts.L;
                ret_type = 1;
                break;

            case 1: // '\001'
                pres.L = ((RectangleNode)pts).L_prime;
                ret_type = 1;
                break;
            }
        }
        return objn.addFlowsTo(ret_type, qn);
    }

    private static boolean instantiateStoreConstraint(FullSensitiveNode qn, FullSensitiveNode objn, SegmentNode pts, int code)
    {
        int ret_type = -1;
        if(code >> 8 == 0)
        {
            pres.I1 = pts.I1;
            pres.I2 = pts.I2;
            pres.L = pts.L;
            switch(code & 0xff)
            {
            case 0: // '\0'
                ret_type = 0;
                break;

            case 1: // '\001'
                pres.L_prime = ((RectangleNode)pts).L_prime;
                ret_type = 1;
                break;
            }
        } else
        {
            pres.I1 = 1L;
            pres.I2 = pts.I2;
            pres.L = 1L;
            switch(code & 0xff)
            {
            case 0: // '\0'
                pres.L_prime = pts.L;
                ret_type = 1;
                break;

            case 1: // '\001'
                pres.L_prime = ((RectangleNode)pts).L_prime;
                ret_type = 1;
                break;
            }
        }
        return qn.addFlowsTo(ret_type, objn);
    }

    public Map flowto;
    public Map pt_objs;
    public Map new_pts;
    public Vector complex_cons;
    public static String symbols[] = {
        "/", "[]"
    };

    static 
    {
        stubManager = new GeometricManager();
        pres = new RectangleNode(1L, 1L, 0x7ffffffffffffffeL, 0x7ffffffffffffffeL);
        stubManager.addNewFigure(1, pres);
        deadManager = new GeometricManager();
    }

}
