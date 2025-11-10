// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GuaranteedDefs.java

package soot.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.toolkits.graph.*;

// Referenced classes of package soot.toolkits.scalar:
//            ForwardFlowAnalysis, FlowSet, ArraySparseSet

class GuaranteedDefsAnalysis extends ForwardFlowAnalysis
{

    GuaranteedDefsAnalysis(UnitGraph graph)
    {
        super(graph);
        unitToGenerateSet = new HashMap(graph.size() * 2 + 1, 0.7F);
        DominatorsFinder df = new MHGDominatorsFinder(graph);
        Iterator iterator = graph.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit s = (Unit)iterator.next();
            FlowSet genSet = EMPTY_SET.clone();
            for(Iterator iterator1 = df.getDominators(s).iterator(); iterator1.hasNext();)
            {
                Unit dom = (Unit)iterator1.next();
                Iterator iterator2 = dom.getDefBoxes().iterator();
                while(iterator2.hasNext()) 
                {
                    ValueBox box = (ValueBox)iterator2.next();
                    soot.Value val = box.getValue();
                    if(val instanceof Local)
                        genSet.add(val, genSet);
                }
            }

            unitToGenerateSet.put(s, genSet);
        } while(true);
        doAnalysis();
    }

    protected FlowSet newInitialFlow()
    {
        return EMPTY_SET.clone();
    }

    protected FlowSet entryInitialFlow()
    {
        return EMPTY_SET.clone();
    }

    protected void flowThrough(FlowSet in, Unit unit, FlowSet out)
    {
        in.union((FlowSet)unitToGenerateSet.get(unit), out);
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

    private static final FlowSet EMPTY_SET = new ArraySparseSet();
    private final Map unitToGenerateSet;

}
