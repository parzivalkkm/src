// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateRealOptimizer.java

package org.apache.commons.math.optimization;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;

// Referenced classes of package org.apache.commons.math.optimization:
//            GoalType

public interface UnivariateRealOptimizer
    extends ConvergingAlgorithm
{

    public abstract void setMaxEvaluations(int i);

    public abstract int getMaxEvaluations();

    public abstract int getEvaluations();

    public abstract double optimize(UnivariateRealFunction univariaterealfunction, GoalType goaltype, double d, double d1)
        throws ConvergenceException, FunctionEvaluationException;

    public abstract double optimize(UnivariateRealFunction univariaterealfunction, GoalType goaltype, double d, double d1, double d2)
        throws ConvergenceException, FunctionEvaluationException;

    public abstract double getResult();

    public abstract double getFunctionValue();
}
