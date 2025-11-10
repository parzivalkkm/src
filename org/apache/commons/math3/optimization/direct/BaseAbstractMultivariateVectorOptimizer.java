// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseAbstractMultivariateVectorOptimizer.java

package org.apache.commons.math3.optimization.direct;

import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.optimization.*;
import org.apache.commons.math3.util.Incrementor;

/**
 * @deprecated Class BaseAbstractMultivariateVectorOptimizer is deprecated
 */

public abstract class BaseAbstractMultivariateVectorOptimizer
    implements BaseMultivariateVectorOptimizer
{

    /**
     * @deprecated Method BaseAbstractMultivariateVectorOptimizer is deprecated
     */

    protected BaseAbstractMultivariateVectorOptimizer()
    {
        this(((ConvergenceChecker) (new SimpleVectorValueChecker())));
    }

    protected BaseAbstractMultivariateVectorOptimizer(ConvergenceChecker checker)
    {
        evaluations = new Incrementor();
        this.checker = checker;
    }

    public int getMaxEvaluations()
    {
        return evaluations.getMaximalCount();
    }

    public int getEvaluations()
    {
        return evaluations.getCount();
    }

    public ConvergenceChecker getConvergenceChecker()
    {
        return checker;
    }

    protected double[] computeObjectiveValue(double point[])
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

    /**
     * @deprecated Method optimize is deprecated
     */

    public PointVectorValuePair optimize(int maxEval, MultivariateVectorFunction f, double t[], double w[], double startPoint[])
    {
        return optimizeInternal(maxEval, f, t, w, startPoint);
    }

    protected transient PointVectorValuePair optimize(int maxEval, MultivariateVectorFunction f, OptimizationData optData[])
        throws TooManyEvaluationsException, DimensionMismatchException
    {
        return optimizeInternal(maxEval, f, optData);
    }

    /**
     * @deprecated Method optimizeInternal is deprecated
     */

    protected PointVectorValuePair optimizeInternal(int maxEval, MultivariateVectorFunction f, double t[], double w[], double startPoint[])
    {
        if(f == null)
            throw new NullArgumentException();
        if(t == null)
            throw new NullArgumentException();
        if(w == null)
            throw new NullArgumentException();
        if(startPoint == null)
            throw new NullArgumentException();
        if(t.length != w.length)
            throw new DimensionMismatchException(t.length, w.length);
        else
            return optimizeInternal(maxEval, f, new OptimizationData[] {
                new Target(t), new Weight(w), new InitialGuess(startPoint)
            });
    }

    protected transient PointVectorValuePair optimizeInternal(int maxEval, MultivariateVectorFunction f, OptimizationData optData[])
        throws TooManyEvaluationsException, DimensionMismatchException
    {
        evaluations.setMaximalCount(maxEval);
        evaluations.resetCount();
        function = f;
        parseOptimizationData(optData);
        checkParameters();
        setUp();
        return doOptimize();
    }

    public double[] getStartPoint()
    {
        return (double[])start.clone();
    }

    public RealMatrix getWeight()
    {
        return weightMatrix.copy();
    }

    public double[] getTarget()
    {
        return (double[])target.clone();
    }

    protected MultivariateVectorFunction getObjectiveFunction()
    {
        return function;
    }

    protected abstract PointVectorValuePair doOptimize();

    /**
     * @deprecated Method getTargetRef is deprecated
     */

    protected double[] getTargetRef()
    {
        return target;
    }

    /**
     * @deprecated Method getWeightRef is deprecated
     */

    protected double[] getWeightRef()
    {
        return weight;
    }

    protected void setUp()
    {
        int dim = target.length;
        weight = new double[dim];
        for(int i = 0; i < dim; i++)
            weight[i] = weightMatrix.getEntry(i, i);

    }

    private transient void parseOptimizationData(OptimizationData optData[])
    {
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof Target)
            {
                target = ((Target)data).getTarget();
                continue;
            }
            if(data instanceof Weight)
            {
                weightMatrix = ((Weight)data).getWeight();
                continue;
            }
            if(data instanceof InitialGuess)
                start = ((InitialGuess)data).getInitialGuess();
        }

    }

    private void checkParameters()
    {
        if(target.length != weightMatrix.getColumnDimension())
            throw new DimensionMismatchException(target.length, weightMatrix.getColumnDimension());
        else
            return;
    }

    protected final Incrementor evaluations;
    private ConvergenceChecker checker;
    private double target[];
    private RealMatrix weightMatrix;
    /**
     * @deprecated Field weight is deprecated
     */
    private double weight[];
    private double start[];
    private MultivariateVectorFunction function;
}
