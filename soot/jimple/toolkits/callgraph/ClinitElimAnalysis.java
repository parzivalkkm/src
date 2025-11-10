// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClinitElimAnalysis.java

package soot.jimple.toolkits.callgraph;

import java.util.Iterator;
import soot.*;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            Edge, CallGraph

public class ClinitElimAnalysis extends ForwardFlowAnalysis
{

    public ClinitElimAnalysis(UnitGraph g)
    {
        super(g);
        this.g = g;
        doAnalysis();
    }

    public void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.intersection(in2, out);
    }

    public void copy(FlowSet src, FlowSet dest)
    {
        src.copy(dest);
    }

    protected void copyFreshToExisting(FlowSet in, FlowSet dest)
    {
        in.copyFreshToExisting(dest);
    }

    protected void flowThrough(FlowSet inVal, Unit stmt, FlowSet outVal)
    {
        inVal.copy(outVal);
        Iterator edges = cg.edgesOutOf(stmt);
        do
        {
            if(!edges.hasNext())
                break;
            Edge e = (Edge)edges.next();
            if(e.isClinit())
                outVal.add(e.tgt());
        } while(true);
    }

    protected FlowSet entryInitialFlow()
    {
        return new ArraySparseSet();
    }

    protected FlowSet newInitialFlow()
    {
        ArraySparseSet set = new ArraySparseSet();
        Iterator mIt = cg.edgesOutOf(g.getBody().getMethod());
        do
        {
            if(!mIt.hasNext())
                break;
            Edge edge = (Edge)mIt.next();
            if(edge.isClinit())
                set.add(edge.tgt());
        } while(true);
        return set;
    }

    protected volatile void copyFreshToExisting(Object obj, Object obj1)
    {
        copyFreshToExisting((FlowSet)obj, (FlowSet)obj1);
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((FlowSet)obj, (Unit)obj1, (FlowSet)obj2);
    }

    public volatile void copy(Object obj, Object obj1)
    {
        copy((FlowSet)obj, (FlowSet)obj1);
    }

    public volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((FlowSet)obj, (FlowSet)obj1, (FlowSet)obj2);
    }

    protected volatile Object entryInitialFlow()
    {
        return entryInitialFlow();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private final CallGraph cg = Scene.v().getCallGraph();
    private final UnitGraph g;
}
