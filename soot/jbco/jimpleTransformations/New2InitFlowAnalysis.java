// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   New2InitFlowAnalysis.java

package soot.jbco.jimpleTransformations;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.jimple.DefinitionStmt;
import soot.jimple.NewExpr;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.*;

public class New2InitFlowAnalysis extends BackwardFlowAnalysis
{

    public New2InitFlowAnalysis(DirectedGraph graph)
    {
        super(graph);
        emptySet = new ArraySparseSet();
        doAnalysis();
    }

    protected void flowThrough(FlowSet in, Unit d, FlowSet out)
    {
        in.copy(out);
        if(d instanceof DefinitionStmt)
        {
            DefinitionStmt ds = (DefinitionStmt)d;
            if(ds.getRightOp() instanceof NewExpr)
            {
                soot.Value v = ds.getLeftOp();
                if((v instanceof Local) && in.contains(v))
                    out.remove(v);
            }
        } else
        {
            Iterator iterator = d.getUseBoxes().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ValueBox useBox = (ValueBox)iterator.next();
                soot.Value v = useBox.getValue();
                if(v instanceof Local)
                    out.add(v);
            } while(true);
        }
    }

    protected FlowSet newInitialFlow()
    {
        return emptySet.clone();
    }

    protected FlowSet entryInitialFlow()
    {
        return emptySet.clone();
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.union(in2, out);
    }

    protected void copy(FlowSet source, FlowSet dest)
    {
        source.copy(dest);
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((FlowSet)obj, (Unit)obj1, (FlowSet)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((FlowSet)obj, (FlowSet)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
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

    FlowSet emptySet;
}
