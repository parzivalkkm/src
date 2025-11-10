// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SolverCallToReturnFlowFunction.java

package soot.jimple.infoflow.solver.functions;

import heros.FlowFunction;
import java.util.Set;
import soot.jimple.infoflow.data.Abstraction;

public abstract class SolverCallToReturnFlowFunction
    implements FlowFunction
{

    public SolverCallToReturnFlowFunction()
    {
    }

    public Set computeTargets(Abstraction source)
    {
        return computeTargets(null, source);
    }

    public abstract Set computeTargets(Abstraction abstraction, Abstraction abstraction1);

    public volatile Set computeTargets(Object obj)
    {
        return computeTargets((Abstraction)obj);
    }
}
