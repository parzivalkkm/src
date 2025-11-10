// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SolverReturnFlowFunction.java

package soot.jimple.infoflow.solver.functions;

import heros.FlowFunction;
import java.util.*;
import soot.jimple.infoflow.data.Abstraction;

public abstract class SolverReturnFlowFunction
    implements FlowFunction
{

    public SolverReturnFlowFunction()
    {
    }

    public Set computeTargets(Abstraction source)
    {
        return computeTargets(source, null, ((Collection) (Collections.emptySet())));
    }

    public abstract Set computeTargets(Abstraction abstraction, Abstraction abstraction1, Collection collection);

    public volatile Set computeTargets(Object obj)
    {
        return computeTargets((Abstraction)obj);
    }
}
