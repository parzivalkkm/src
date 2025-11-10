// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseAbstractUnivariateSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.Incrementor;
import org.apache.commons.math3.util.MathUtils;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            BaseUnivariateSolver, UnivariateSolverUtils

public abstract class BaseAbstractUnivariateSolver
    implements BaseUnivariateSolver
{

    protected BaseAbstractUnivariateSolver(double absoluteAccuracy)
    {
        this(1E-014D, absoluteAccuracy, 1.0000000000000001E-015D);
    }

    protected BaseAbstractUnivariateSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        this(relativeAccuracy, absoluteAccuracy, 1.0000000000000001E-015D);
    }

    protected BaseAbstractUnivariateSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy)
    {
        evaluations = new Incrementor();
        this.absoluteAccuracy = absoluteAccuracy;
        this.relativeAccuracy = relativeAccuracy;
        this.functionValueAccuracy = functionValueAccuracy;
    }

    public int getMaxEvaluations()
    {
        return evaluations.getMaximalCount();
    }

    public int getEvaluations()
    {
        return evaluations.getCount();
    }

    public double getMin()
    {
        return searchMin;
    }

    public double getMax()
    {
        return searchMax;
    }

    public double getStartValue()
    {
        return searchStart;
    }

    public double getAbsoluteAccuracy()
    {
        return absoluteAccuracy;
    }

    public double getRelativeAccuracy()
    {
        return relativeAccuracy;
    }

    public double getFunctionValueAccuracy()
    {
        return functionValueAccuracy;
    }

    protected double computeObjectiveValue(double point)
        throws TooManyEvaluationsException
    {
        incrementEvaluationCount();
        return function.value(point);
    }

    protected void setup(int maxEval, UnivariateFunction f, double min, double max, double startValue)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(f);
        searchMin = min;
        searchMax = max;
        searchStart = startValue;
        function = f;
        evaluations.setMaximalCount(maxEval);
        evaluations.resetCount();
    }

    public double solve(int maxEval, UnivariateFunction f, double min, double max, double startValue)
        throws TooManyEvaluationsException, NoBracketingException
    {
        setup(maxEval, f, min, max, startValue);
        return doSolve();
    }

    public double solve(int maxEval, UnivariateFunction f, double min, double max)
    {
        return solve(maxEval, f, min, max, min + 0.5D * (max - min));
    }

    public double solve(int maxEval, UnivariateFunction f, double startValue)
        throws TooManyEvaluationsException, NoBracketingException
    {
        return solve(maxEval, f, (0.0D / 0.0D), (0.0D / 0.0D), startValue);
    }

    protected abstract double doSolve()
        throws TooManyEvaluationsException, NoBracketingException;

    protected boolean isBracketing(double lower, double upper)
    {
        return UnivariateSolverUtils.isBracketing(function, lower, upper);
    }

    protected boolean isSequence(double start, double mid, double end)
    {
        return UnivariateSolverUtils.isSequence(start, mid, end);
    }

    protected void verifyInterval(double lower, double upper)
        throws NumberIsTooLargeException
    {
        UnivariateSolverUtils.verifyInterval(lower, upper);
    }

    protected void verifySequence(double lower, double initial, double upper)
        throws NumberIsTooLargeException
    {
        UnivariateSolverUtils.verifySequence(lower, initial, upper);
    }

    protected void verifyBracketing(double lower, double upper)
        throws NullArgumentException, NoBracketingException
    {
        UnivariateSolverUtils.verifyBracketing(function, lower, upper);
    }

    protected void incrementEvaluationCount()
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
    }

    private static final double DEFAULT_RELATIVE_ACCURACY = 1E-014D;
    private static final double DEFAULT_FUNCTION_VALUE_ACCURACY = 1.0000000000000001E-015D;
    private final double functionValueAccuracy;
    private final double absoluteAccuracy;
    private final double relativeAccuracy;
    private final Incrementor evaluations;
    private double searchMin;
    private double searchMax;
    private double searchStart;
    private UnivariateFunction function;
}
