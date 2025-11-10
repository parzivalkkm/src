// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OptimizationProblem.java

package org.apache.commons.math3.optim;

import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.optim:
//            ConvergenceChecker

public interface OptimizationProblem
{

    public abstract Incrementor getEvaluationCounter();

    public abstract Incrementor getIterationCounter();

    public abstract ConvergenceChecker getConvergenceChecker();
}
