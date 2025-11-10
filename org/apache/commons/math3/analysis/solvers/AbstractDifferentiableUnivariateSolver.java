// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDifferentiableUnivariateSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.DifferentiableUnivariateFunction;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.TooManyEvaluationsException;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            BaseAbstractUnivariateSolver, DifferentiableUnivariateSolver

/**
 * @deprecated Class AbstractDifferentiableUnivariateSolver is deprecated
 */

public abstract class AbstractDifferentiableUnivariateSolver extends BaseAbstractUnivariateSolver
    implements DifferentiableUnivariateSolver
{

    protected AbstractDifferentiableUnivariateSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    protected AbstractDifferentiableUnivariateSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy);
    }

    protected double computeDerivativeObjectiveValue(double point)
        throws TooManyEvaluationsException
    {
        incrementEvaluationCount();
        return functionDerivative.value(point);
    }

    protected void setup(int maxEval, DifferentiableUnivariateFunction f, double min, double max, double startValue)
    {
        super.setup(maxEval, f, min, max, startValue);
        functionDerivative = f.derivative();
    }

    protected volatile void setup(int x0, UnivariateFunction x1, double x2, double x3, double x4)
        throws NullArgumentException
    {
        setup(x0, (DifferentiableUnivariateFunction)x1, x2, x3, x4);
    }

    private UnivariateFunction functionDerivative;
}
