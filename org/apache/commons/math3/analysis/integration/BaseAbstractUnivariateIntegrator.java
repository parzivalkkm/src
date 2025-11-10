// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseAbstractUnivariateIntegrator.java

package org.apache.commons.math3.analysis.integration;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.solvers.UnivariateSolverUtils;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.Incrementor;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.analysis.integration:
//            UnivariateIntegrator

public abstract class BaseAbstractUnivariateIntegrator
    implements UnivariateIntegrator
{

    protected BaseAbstractUnivariateIntegrator(double relativeAccuracy, double absoluteAccuracy, int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException
    {
        this.relativeAccuracy = relativeAccuracy;
        this.absoluteAccuracy = absoluteAccuracy;
        if(minimalIterationCount <= 0)
            throw new NotStrictlyPositiveException(Integer.valueOf(minimalIterationCount));
        if(maximalIterationCount <= minimalIterationCount)
        {
            throw new NumberIsTooSmallException(Integer.valueOf(maximalIterationCount), Integer.valueOf(minimalIterationCount), false);
        } else
        {
            this.minimalIterationCount = minimalIterationCount;
            iterations = new Incrementor();
            iterations.setMaximalCount(maximalIterationCount);
            evaluations = new Incrementor();
            return;
        }
    }

    protected BaseAbstractUnivariateIntegrator(double relativeAccuracy, double absoluteAccuracy)
    {
        this(relativeAccuracy, absoluteAccuracy, 3, 0x7fffffff);
    }

    protected BaseAbstractUnivariateIntegrator(int minimalIterationCount, int maximalIterationCount)
        throws NotStrictlyPositiveException, NumberIsTooSmallException
    {
        this(9.9999999999999995E-007D, 1.0000000000000001E-015D, minimalIterationCount, maximalIterationCount);
    }

    public double getRelativeAccuracy()
    {
        return relativeAccuracy;
    }

    public double getAbsoluteAccuracy()
    {
        return absoluteAccuracy;
    }

    public int getMinimalIterationCount()
    {
        return minimalIterationCount;
    }

    public int getMaximalIterationCount()
    {
        return iterations.getMaximalCount();
    }

    public int getEvaluations()
    {
        return evaluations.getCount();
    }

    public int getIterations()
    {
        return iterations.getCount();
    }

    protected double getMin()
    {
        return min;
    }

    protected double getMax()
    {
        return max;
    }

    protected double computeObjectiveValue(double point)
        throws TooManyEvaluationsException
    {
        try
        {
            evaluations.incrementCount();
        }
        catch(MaxCountExceededException e)
        {
            throw new TooManyEvaluationsException(e.getMax());
        }
        return function.value(point);
    }

    protected void setup(int maxEval, UnivariateFunction f, double lower, double upper)
        throws NullArgumentException, MathIllegalArgumentException
    {
        MathUtils.checkNotNull(f);
        UnivariateSolverUtils.verifyInterval(lower, upper);
        min = lower;
        max = upper;
        function = f;
        evaluations.setMaximalCount(maxEval);
        evaluations.resetCount();
        iterations.resetCount();
    }

    public double integrate(int maxEval, UnivariateFunction f, double lower, double upper)
        throws TooManyEvaluationsException, MaxCountExceededException, MathIllegalArgumentException, NullArgumentException
    {
        setup(maxEval, f, lower, upper);
        return doIntegrate();
    }

    protected abstract double doIntegrate()
        throws TooManyEvaluationsException, MaxCountExceededException;

    public static final double DEFAULT_ABSOLUTE_ACCURACY = 1.0000000000000001E-015D;
    public static final double DEFAULT_RELATIVE_ACCURACY = 9.9999999999999995E-007D;
    public static final int DEFAULT_MIN_ITERATIONS_COUNT = 3;
    public static final int DEFAULT_MAX_ITERATIONS_COUNT = 0x7fffffff;
    protected final Incrementor iterations;
    private final double absoluteAccuracy;
    private final double relativeAccuracy;
    private final int minimalIterationCount;
    private final Incrementor evaluations;
    private UnivariateFunction function;
    private double min;
    private double max;
}
