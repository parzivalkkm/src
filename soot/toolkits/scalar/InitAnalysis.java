// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitAnalysis.java

package soot.toolkits.scalar;

import java.util.Iterator;
import java.util.List;
import soot.*;
import soot.toolkits.graph.DirectedBodyGraph;
import soot.util.Chain;

// Referenced classes of package soot.toolkits.scalar:
//            ForwardFlowAnalysis, ArraySparseSet, FlowSet

public class InitAnalysis extends ForwardFlowAnalysis
{

    public InitAnalysis(DirectedBodyGraph g)
    {
        super(g);
        FlowSet allLocalsRef = allLocals;
        Local loc;
        for(Iterator iterator = g.getBody().getLocals().iterator(); iterator.hasNext(); allLocalsRef.add(loc))
            loc = (Local)iterator.next();

        doAnalysis();
    }

    protected FlowSet entryInitialFlow()
    {
        return new ArraySparseSet();
    }

    protected FlowSet newInitialFlow()
    {
        FlowSet ret = new ArraySparseSet();
        allLocals.copy(ret);
        return ret;
    }

    protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
    {
        in.copy(out);
        Iterator iterator = unit.getDefBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox defBox = (ValueBox)iterator.next();
            soot.Value lhs = defBox.getValue();
            if(lhs instanceof Local)
                out.add((Local)lhs);
        } while(true);
    }

    protected void merge(FlowSet in1, FlowSet in2, FlowSet out)
    {
        in1.intersection(in2, out);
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

    protected final FlowSet allLocals = new ArraySparseSet();
}
