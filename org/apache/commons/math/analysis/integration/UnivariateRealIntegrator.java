// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateRealIntegrator.java

package org.apache.commons.math.analysis.integration;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;

public interface UnivariateRealIntegrator
    extends ConvergingAlgorithm
{

    public abstract void setMinimalIterationCount(int i);

    public abstract int getMinimalIterationCount();

    public abstract void resetMinimalIterationCount();

    /**
     * @deprecated Method integrate is deprecated
     */

    public abstract double integrate(double d, double d1)
        throws ConvergenceException, FunctionEvaluationException, IllegalArgumentException;

    public abstract double integrate(UnivariateRealFunction univariaterealfunction, double d, double d1)
        throws ConvergenceException, FunctionEvaluationException, IllegalArgumentException;

    public abstract double getResult()
        throws IllegalStateException;
}
