// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnivariateRealOptimizer.java

package org.apache.commons.math.optimization.univariate;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;
import org.apache.commons.math.optimization.UnivariateRealOptimizer;

public abstract class AbstractUnivariateRealOptimizer extends ConvergingAlgorithmImpl
    implements UnivariateRealOptimizer
{

    protected AbstractUnivariateRealOptimizer(int defaultMaximalIterationCount, double defaultAbsoluteAccuracy)
    {
        super(defaultMaximalIterationCount, defaultAbsoluteAccuracy);
        resultComputed = false;
        setMaxEvaluations(0x7fffffff);
    }

    protected void checkResultComputed()
        throws IllegalStateException
    {
        if(!resultComputed)
            throw MathRuntimeException.createIllegalStateException("no result available", new Object[0]);
        else
            return;
    }

    public double getResult()
    {
        checkResultComputed();
        return result;
    }

    public double getFunctionValue()
    {
        checkResultComputed();
        return functionValue;
    }

    protected final void setResult(double x, double fx, int iterationCount)
    {
        result = x;
        functionValue = fx;
        this.iterationCount = iterationCount;
        resultComputed = true;
    }

    protected final void clearResult()
    {
        resultComputed = false;
    }

    public void setMaxEvaluations(int maxEvaluations)
    {
        this.maxEvaluations = maxEvaluations;
    }

    public int getMaxEvaluations()
    {
        return maxEvaluations;
    }

    public int getEvaluations()
    {
        return evaluations;
    }

    protected double computeObjectiveValue(UnivariateRealFunction f, double point)
        throws FunctionEvaluationException
    {
        if(++evaluations > maxEvaluations)
            throw new FunctionEvaluationException(new MaxEvaluationsExceededException(maxEvaluations), point);
        else
            return f.value(point);
    }

    protected boolean resultComputed;
    protected double result;
    protected double functionValue;
    private int maxEvaluations;
    private int evaluations;
}
