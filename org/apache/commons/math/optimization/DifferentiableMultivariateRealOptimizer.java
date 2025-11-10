// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableMultivariateRealOptimizer.java

package org.apache.commons.math.optimization;

import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.analysis.DifferentiableMultivariateRealFunction;

// Referenced classes of package org.apache.commons.math.optimization:
//            OptimizationException, RealConvergenceChecker, GoalType, RealPointValuePair

public interface DifferentiableMultivariateRealOptimizer
{

    public abstract void setMaxIterations(int i);

    public abstract int getMaxIterations();

    public abstract int getIterations();

    public abstract void setMaxEvaluations(int i);

    public abstract int getMaxEvaluations();

    public abstract int getEvaluations();

    public abstract int getGradientEvaluations();

    public abstract void setConvergenceChecker(RealConvergenceChecker realconvergencechecker);

    public abstract RealConvergenceChecker getConvergenceChecker();

    public abstract RealPointValuePair optimize(DifferentiableMultivariateRealFunction differentiablemultivariaterealfunction, GoalType goaltype, double ad[])
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException;
}
