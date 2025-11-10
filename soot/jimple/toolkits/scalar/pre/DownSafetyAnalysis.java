// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DownSafetyAnalysis.java

package soot.jimple.toolkits.scalar.pre;

import java.util.*;
import soot.*;
import soot.jimple.FieldRef;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.*;

public class DownSafetyAnalysis extends BackwardFlowAnalysis
{

    /**
     * @deprecated Method DownSafetyAnalysis is deprecated
     */

    public DownSafetyAnalysis(DirectedGraph dg)
    {
        super(dg);
        throw new RuntimeException("Don't use this Constructor!");
    }

    public DownSafetyAnalysis(DirectedGraph dg, Map unitToGen, SideEffectTester sideEffect)
    {
        this(dg, unitToGen, sideEffect, ((BoundedFlowSet) (new ArrayPackedSet(new CollectionFlowUniverse(unitToGen.values())))));
    }

    public DownSafetyAnalysis(DirectedGraph dg, Map unitToGen, SideEffectTester sideEffect, BoundedFlowSet set)
    {
        super(dg);
        this.sideEffect = sideEffect;
        this.set = set;
        unitToGenerateMap = unitToGen;
        doAnalysis();
    }

    protected FlowSet newInitialFlow()
    {
        return set.topSet();
    }

    protected FlowSet entryInitialFlow()
    {
        return set.emptySet();
    }

    protected void flowThrough(FlowSet in, Unit u, FlowSet out)
    {
        in.copy(out);
        Iterator outIt = out.iterator();
label0:
        do
        {
            if(!outIt.hasNext())
                break;
            EquivalentValue equiVal = (EquivalentValue)outIt.next();
            Value avail = equiVal.getValue();
            if(avail instanceof FieldRef)
            {
                if(sideEffect.unitCanWriteTo(u, avail))
                    outIt.remove();
                continue;
            }
            Iterator iterator = avail.getUseBoxes().iterator();
            Value use;
            do
            {
                if(!iterator.hasNext())
                    continue label0;
                ValueBox next = (ValueBox)iterator.next();
                use = next.getValue();
            } while(!sideEffect.unitCanWriteTo(u, use));
            outIt.remove();
        } while(true);
        EquivalentValue add = (EquivalentValue)unitToGenerateMap.get(u);
        if(add != null)
            out.add(add, out);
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

    private final SideEffectTester sideEffect;
    private final Map unitToGenerateMap;
    private final BoundedFlowSet set;
}
