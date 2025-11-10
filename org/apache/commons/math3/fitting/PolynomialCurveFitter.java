// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolynomialCurveFitter.java

package org.apache.commons.math3.fitting;

import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.exception.MathInternalError;
import org.apache.commons.math3.fitting.leastsquares.LeastSquaresBuilder;
import org.apache.commons.math3.fitting.leastsquares.LeastSquaresProblem;
import org.apache.commons.math3.linear.DiagonalMatrix;

// Referenced classes of package org.apache.commons.math3.fitting:
//            AbstractCurveFitter, WeightedObservedPoint

public class PolynomialCurveFitter extends AbstractCurveFitter
{

    private PolynomialCurveFitter(double initialGuess[], int maxIter)
    {
        this.initialGuess = initialGuess;
        this.maxIter = maxIter;
    }

    public static PolynomialCurveFitter create(int degree)
    {
        return new PolynomialCurveFitter(new double[degree + 1], 0x7fffffff);
    }

    public PolynomialCurveFitter withStartPoint(double newStart[])
    {
        return new PolynomialCurveFitter((double[])newStart.clone(), maxIter);
    }

    public PolynomialCurveFitter withMaxIterations(int newMaxIter)
    {
        return new PolynomialCurveFitter(initialGuess, newMaxIter);
    }

    protected LeastSquaresProblem getProblem(Collection observations)
    {
        int len = observations.size();
        double target[] = new double[len];
        double weights[] = new double[len];
        int i = 0;
        for(Iterator i$ = observations.iterator(); i$.hasNext();)
        {
            WeightedObservedPoint obs = (WeightedObservedPoint)i$.next();
            target[i] = obs.getY();
            weights[i] = obs.getWeight();
            i++;
        }

        AbstractCurveFitter.TheoreticalValuesFunction model = new AbstractCurveFitter.TheoreticalValuesFunction(FUNCTION, observations);
        if(initialGuess == null)
            throw new MathInternalError();
        else
            return (new LeastSquaresBuilder()).maxEvaluations(0x7fffffff).maxIterations(maxIter).start(initialGuess).target(target).weight(new DiagonalMatrix(weights)).model(model.getModelFunction(), model.getModelFunctionJacobian()).build();
    }

    private static final org.apache.commons.math3.analysis.polynomials.PolynomialFunction.Parametric FUNCTION = new org.apache.commons.math3.analysis.polynomials.PolynomialFunction.Parametric();
    private final double initialGuess[];
    private final int maxIter;

}
