// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IVarAbstraction.java

package soot.jimple.spark.geom.geomPA;

import java.io.PrintStream;
import java.util.Set;
import soot.SootMethod;
import soot.Type;
import soot.jimple.spark.geom.dataMgr.PtSensVisitor;
import soot.jimple.spark.geom.dataRep.PlainConstraint;
import soot.jimple.spark.geom.dataRep.RectangleNode;
import soot.jimple.spark.pag.*;
import soot.util.Numberable;

// Referenced classes of package soot.jimple.spark.geom.geomPA:
//            IFigureManager, GeomPointsTo, IWorklist

public abstract class IVarAbstraction
    implements Numberable
{

    public IVarAbstraction()
    {
        id = -1;
        Qpos = 0;
        willUpdate = false;
        top_value = 1;
        lrf_value = 0;
        parent = this;
    }

    public boolean lessThan(IVarAbstraction other)
    {
        if(lrf_value != other.lrf_value)
            return lrf_value < other.lrf_value;
        else
            return top_value < other.top_value;
    }

    public IVarAbstraction getRepresentative()
    {
        return parent != this ? (parent = parent.getRepresentative()) : this;
    }

    public IVarAbstraction merge(IVarAbstraction other)
    {
        getRepresentative();
        parent = other.getRepresentative();
        return parent;
    }

    public void setNumber(int number)
    {
        id = number;
    }

    public int getNumber()
    {
        return id;
    }

    public String toString()
    {
        if(me != null)
            return me.toString();
        else
            return super.toString();
    }

    public boolean reachable()
    {
        return id != -1;
    }

    public boolean hasPTResult()
    {
        return num_of_diff_objs() != -1;
    }

    public Node getWrappedNode()
    {
        return me;
    }

    public Type getType()
    {
        return me.getType();
    }

    public boolean isLocalPointer()
    {
        return me instanceof LocalVarNode;
    }

    public SootMethod enclosingMethod()
    {
        if(me instanceof LocalVarNode)
            return ((LocalVarNode)me).getMethod();
        else
            return null;
    }

    public abstract boolean add_points_to_3(AllocNode allocnode, long l, long l1, long l2);

    public abstract boolean add_points_to_4(AllocNode allocnode, long l, long l1, long l2, 
            long l3);

    public abstract boolean add_simple_constraint_3(IVarAbstraction ivarabstraction, long l, long l1, long l2);

    public abstract boolean add_simple_constraint_4(IVarAbstraction ivarabstraction, long l, long l1, long l2, 
            long l3);

    public abstract void put_complex_constraint(PlainConstraint plainconstraint);

    public abstract void reconstruct();

    public abstract void do_before_propagation();

    public abstract void do_after_propagation();

    public abstract void propagate(GeomPointsTo geompointsto, IWorklist iworklist);

    public abstract void drop_duplicates();

    public abstract void remove_points_to(AllocNode allocnode);

    public abstract void deleteAll();

    public abstract void keepPointsToOnly();

    public abstract void injectPts();

    public abstract int num_of_diff_objs();

    public abstract int num_of_diff_edges();

    public abstract int count_pts_intervals(AllocNode allocnode);

    public abstract int count_new_pts_intervals();

    public abstract int count_flow_intervals(IVarAbstraction ivarabstraction);

    public abstract boolean heap_sensitive_intersection(IVarAbstraction ivarabstraction);

    public abstract boolean pointer_interval_points_to(long l, long l1, AllocNode allocnode);

    public abstract boolean isDeadObject(AllocNode allocnode);

    public abstract Set get_all_points_to_objects();

    public abstract void get_all_context_sensitive_objects(long l, long l1, PtSensVisitor ptsensvisitor);

    public abstract void print_context_sensitive_points_to(PrintStream printstream);

    protected static IFigureManager stubManager = null;
    protected static IFigureManager deadManager = null;
    protected static RectangleNode pres = null;
    public Node me;
    public int id;
    public int Qpos;
    public boolean willUpdate;
    public int top_value;
    public int lrf_value;
    protected IVarAbstraction parent;

}
