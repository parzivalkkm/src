// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PessimisticAvailableExpressionsAnalysis.java

package soot.jimple.toolkits.scalar;

import soot.SideEffectTester;
import soot.SootMethod;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.FlowSet;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            SlowAvailableExpressionsAnalysis

public class PessimisticAvailableExpressionsAnalysis extends SlowAvailableExpressionsAnalysis
{

    public PessimisticAvailableExpressionsAnalysis(DirectedGraph dg, SootMethod m, SideEffectTester st)
    {
        super(dg);
    }

    protected FlowSet newInitialFlow()
    {
        return emptySet.clone();
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }
}
