// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateRealOptimizer.java

package org.apache.commons.math.optimization;

import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.analysis.MultivariateRealFunction;

// Referenced classes of package org.apache.commons.math.optimization:
//            OptimizationException, RealConvergenceChecker, GoalType, RealPointValuePair

public interface MultivariateRealOptimizer
{

    public abstract void setMaxIterations(int i);

    public abstract int getMaxIterations();

    public abstract void setMaxEvaluations(int i);

    public abstract int getMaxEvaluations();

    public abstract int getIterations();

    public abstract int getEvaluations();

    public abstract void setConvergenceChecker(RealConvergenceChecker realconvergencechecker);

    public abstract RealConvergenceChecker getConvergenceChecker();

    public abstract RealPointValuePair optimize(MultivariateRealFunction multivariaterealfunction, GoalType goaltype, double ad[])
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException;
}
