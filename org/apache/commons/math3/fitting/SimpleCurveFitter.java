// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleCurveFitter.java

package org.apache.commons.math3.fitting;

import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.math3.analysis.ParametricUnivariateFunction;
import org.apache.commons.math3.fitting.leastsquares.LeastSquaresBuilder;
import org.apache.commons.math3.fitting.leastsquares.LeastSquaresProblem;
import org.apache.commons.math3.linear.DiagonalMatrix;

// Referenced classes of package org.apache.commons.math3.fitting:
//            AbstractCurveFitter, WeightedObservedPoint

public class SimpleCurveFitter extends AbstractCurveFitter
{

    private SimpleCurveFitter(ParametricUnivariateFunction function, double initialGuess[], int maxIter)
    {
        this.function = function;
        this.initialGuess = initialGuess;
        this.maxIter = maxIter;
    }

    public static SimpleCurveFitter create(ParametricUnivariateFunction f, double start[])
    {
        return new SimpleCurveFitter(f, start, 0x7fffffff);
    }

    public SimpleCurveFitter withStartPoint(double newStart[])
    {
        return new SimpleCurveFitter(function, (double[])newStart.clone(), maxIter);
    }

    public SimpleCurveFitter withMaxIterations(int newMaxIter)
    {
        return new SimpleCurveFitter(function, initialGuess, newMaxIter);
    }

    protected LeastSquaresProblem getProblem(Collection observations)
    {
        int len = observations.size();
        double target[] = new double[len];
        double weights[] = new double[len];
        int count = 0;
        for(Iterator i$ = observations.iterator(); i$.hasNext();)
        {
            WeightedObservedPoint obs = (WeightedObservedPoint)i$.next();
            target[count] = obs.getY();
            weights[count] = obs.getWeight();
            count++;
        }

        AbstractCurveFitter.TheoreticalValuesFunction model = new AbstractCurveFitter.TheoreticalValuesFunction(function, observations);
        return (new LeastSquaresBuilder()).maxEvaluations(0x7fffffff).maxIterations(maxIter).start(initialGuess).target(target).weight(new DiagonalMatrix(weights)).model(model.getModelFunction(), model.getModelFunctionJacobian()).build();
    }

    private final ParametricUnivariateFunction function;
    private final double initialGuess[];
    private final int maxIter;
}
