// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateRealSolver.java

package org.apache.commons.math.analysis.solvers;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;

public interface UnivariateRealSolver
    extends ConvergingAlgorithm
{

    public abstract void setFunctionValueAccuracy(double d);

    public abstract double getFunctionValueAccuracy();

    public abstract void resetFunctionValueAccuracy();

    /**
     * @deprecated Method solve is deprecated
     */

    public abstract double solve(double d, double d1)
        throws ConvergenceException, FunctionEvaluationException;

    public abstract double solve(UnivariateRealFunction univariaterealfunction, double d, double d1)
        throws ConvergenceException, FunctionEvaluationException;

    /**
     * @deprecated Method solve is deprecated
     */

    public abstract double solve(double d, double d1, double d2)
        throws ConvergenceException, FunctionEvaluationException, IllegalArgumentException;

    public abstract double solve(UnivariateRealFunction univariaterealfunction, double d, double d1, double d2)
        throws ConvergenceException, FunctionEvaluationException, IllegalArgumentException;

    public abstract double getResult();

    public abstract double getFunctionValue();
}
