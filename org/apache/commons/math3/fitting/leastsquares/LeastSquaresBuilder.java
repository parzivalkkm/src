// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeastSquaresBuilder.java

package org.apache.commons.math3.fitting.leastsquares;

import org.apache.commons.math3.analysis.MultivariateMatrixFunction;
import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.optim.ConvergenceChecker;

// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            LeastSquaresFactory, LeastSquaresProblem, MultivariateJacobianFunction, ParameterValidator

public class LeastSquaresBuilder
{

    public LeastSquaresBuilder()
    {
    }

    public LeastSquaresProblem build()
    {
        return LeastSquaresFactory.create(model, target, start, weight, checker, maxEvaluations, maxIterations, lazyEvaluation, paramValidator);
    }

    public LeastSquaresBuilder maxEvaluations(int newMaxEvaluations)
    {
        maxEvaluations = newMaxEvaluations;
        return this;
    }

    public LeastSquaresBuilder maxIterations(int newMaxIterations)
    {
        maxIterations = newMaxIterations;
        return this;
    }

    public LeastSquaresBuilder checker(ConvergenceChecker newChecker)
    {
        checker = newChecker;
        return this;
    }

    public LeastSquaresBuilder checkerPair(ConvergenceChecker newChecker)
    {
        return checker(LeastSquaresFactory.evaluationChecker(newChecker));
    }

    public LeastSquaresBuilder model(MultivariateVectorFunction value, MultivariateMatrixFunction jacobian)
    {
        return model(LeastSquaresFactory.model(value, jacobian));
    }

    public LeastSquaresBuilder model(MultivariateJacobianFunction newModel)
    {
        model = newModel;
        return this;
    }

    public LeastSquaresBuilder target(RealVector newTarget)
    {
        target = newTarget;
        return this;
    }

    public LeastSquaresBuilder target(double newTarget[])
    {
        return target(((RealVector) (new ArrayRealVector(newTarget, false))));
    }

    public LeastSquaresBuilder start(RealVector newStart)
    {
        start = newStart;
        return this;
    }

    public LeastSquaresBuilder start(double newStart[])
    {
        return start(((RealVector) (new ArrayRealVector(newStart, false))));
    }

    public LeastSquaresBuilder weight(RealMatrix newWeight)
    {
        weight = newWeight;
        return this;
    }

    public LeastSquaresBuilder lazyEvaluation(boolean newValue)
    {
        lazyEvaluation = newValue;
        return this;
    }

    public LeastSquaresBuilder parameterValidator(ParameterValidator newValidator)
    {
        paramValidator = newValidator;
        return this;
    }

    private int maxEvaluations;
    private int maxIterations;
    private ConvergenceChecker checker;
    private MultivariateJacobianFunction model;
    private RealVector target;
    private RealVector start;
    private RealMatrix weight;
    private boolean lazyEvaluation;
    private ParameterValidator paramValidator;
}
