// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractPolynomialSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.exception.NullArgumentException;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            BaseAbstractUnivariateSolver, PolynomialSolver

public abstract class AbstractPolynomialSolver extends BaseAbstractUnivariateSolver
    implements PolynomialSolver
{

    protected AbstractPolynomialSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    protected AbstractPolynomialSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy);
    }

    protected AbstractPolynomialSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy);
    }

    protected void setup(int maxEval, PolynomialFunction f, double min, double max, double startValue)
    {
        super.setup(maxEval, f, min, max, startValue);
        polynomialFunction = f;
    }

    protected double[] getCoefficients()
    {
        return polynomialFunction.getCoefficients();
    }

    protected volatile void setup(int x0, UnivariateFunction x1, double x2, double x3, double x4)
        throws NullArgumentException
    {
        setup(x0, (PolynomialFunction)x1, x2, x3, x4);
    }

    private PolynomialFunction polynomialFunction;
}
