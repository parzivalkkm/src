// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnivariateDifferentiableSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.TooManyEvaluationsException;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            BaseAbstractUnivariateSolver, UnivariateDifferentiableSolver

public abstract class AbstractUnivariateDifferentiableSolver extends BaseAbstractUnivariateSolver
    implements UnivariateDifferentiableSolver
{

    protected AbstractUnivariateDifferentiableSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    protected AbstractUnivariateDifferentiableSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy);
    }

    protected DerivativeStructure computeObjectiveValueAndDerivative(double point)
        throws TooManyEvaluationsException
    {
        incrementEvaluationCount();
        return function.value(new DerivativeStructure(1, 1, 0, point));
    }

    protected void setup(int maxEval, UnivariateDifferentiableFunction f, double min, double max, double startValue)
    {
        super.setup(maxEval, f, min, max, startValue);
        function = f;
    }

    protected volatile void setup(int x0, UnivariateFunction x1, double x2, double x3, double x4)
        throws NullArgumentException
    {
        setup(x0, (UnivariateDifferentiableFunction)x1, x2, x3, x4);
    }

    private UnivariateDifferentiableFunction function;
}
