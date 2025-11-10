// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableMultivariateVectorialOptimizer.java

package org.apache.commons.math.optimization;

import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.analysis.DifferentiableMultivariateVectorialFunction;

// Referenced classes of package org.apache.commons.math.optimization:
//            OptimizationException, VectorialConvergenceChecker, VectorialPointValuePair

public interface DifferentiableMultivariateVectorialOptimizer
{

    public abstract void setMaxIterations(int i);

    public abstract int getMaxIterations();

    public abstract int getIterations();

    public abstract void setMaxEvaluations(int i);

    public abstract int getMaxEvaluations();

    public abstract int getEvaluations();

    public abstract int getJacobianEvaluations();

    public abstract void setConvergenceChecker(VectorialConvergenceChecker vectorialconvergencechecker);

    public abstract VectorialConvergenceChecker getConvergenceChecker();

    public abstract VectorialPointValuePair optimize(DifferentiableMultivariateVectorialFunction differentiablemultivariatevectorialfunction, double ad[], double ad1[], double ad2[])
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException;
}
