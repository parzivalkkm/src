// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastAvailableExpressionsAnalysis.java

package soot.jimple.toolkits.scalar;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            ToppedSet

public class FastAvailableExpressionsAnalysis extends ForwardFlowAnalysis
{

    public FastAvailableExpressionsAnalysis(DirectedGraph dg, SootMethod m, SideEffectTester st)
    {
        super(dg);
        this.st = st;
        unitToGenerateSet = new HashMap(dg.size() * 2 + 1, 0.7F);
        Unit s;
        FlowSet genSet;
        for(Iterator iterator = dg.iterator(); iterator.hasNext(); unitToGenerateSet.put(s, genSet))
        {
            s = (Unit)iterator.next();
            genSet = emptySet.clone();
            if(!(s instanceof AssignStmt))
                continue;
            Value gen = ((AssignStmt)s).getRightOp();
            if(!(gen instanceof Expr) && !(gen instanceof FieldRef))
                continue;
            rhsToContainingStmt.put(gen, s);
            if(!(gen instanceof NewExpr) && !(gen instanceof NewArrayExpr) && !(gen instanceof NewMultiArrayExpr) && !(gen instanceof InvokeExpr))
                genSet.add(gen, genSet);
        }

        doAnalysis();
    }

    protected FlowSet newInitialFlow()
    {
        FlowSet newSet = emptySet.clone();
        ((ToppedSet)newSet).setTop(true);
        return newSet;
    }

    protected FlowSet entryInitialFlow()
    {
        return emptySet.clone();
    }

    protected void flowThrough(FlowSet in, Unit u, FlowSet out)
    {
        in.copy(out);
        if(((ToppedSet)in).isTop())
            return;
        out.union((FlowSet)unitToGenerateSet.get(u), out);
        if(((ToppedSet)out).isTop())
            throw new RuntimeException("trying to kill on topped set!");
        for(Iterator iterator = (new ArrayList(out.toList())).iterator(); iterator.hasNext();)
        {
            Value avail = (Value)iterator.next();
            if(avail instanceof FieldRef)
            {
                if(st.unitCanWriteTo(u, avail))
                    out.remove(avail, out);
            } else
            {
                Iterator iterator1 = avail.getUseBoxes().iterator();
                while(iterator1.hasNext()) 
                {
                    ValueBox vb = (ValueBox)iterator1.next();
                    Value use = vb.getValue();
                    if(st.unitCanWriteTo(u, use))
                        out.remove(avail, out);
                }
            }
        }

    }

    protected void merge(FlowSet inSet1, FlowSet inSet2, FlowSet outSet)
    {
        inSet1.intersection(inSet2, outSet);
    }

    protected void copy(FlowSet sourceSet, FlowSet destSet)
    {
        sourceSet.copy(destSet);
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

    protected final FlowSet emptySet = new ToppedSet(new ArraySparseSet());
    protected final SideEffectTester st;
    protected final Map rhsToContainingStmt = new HashMap();
    protected final Map unitToGenerateSet;
}
