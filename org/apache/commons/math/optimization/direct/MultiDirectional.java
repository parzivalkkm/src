// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiDirectional.java

package org.apache.commons.math.optimization.direct;

import java.util.Comparator;
import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.optimization.*;

// Referenced classes of package org.apache.commons.math.optimization.direct:
//            DirectSearchOptimizer

public class MultiDirectional extends DirectSearchOptimizer
{

    public MultiDirectional()
    {
        khi = 2D;
        gamma = 0.5D;
    }

    public MultiDirectional(double khi, double gamma)
    {
        this.khi = khi;
        this.gamma = gamma;
    }

    protected void iterateSimplex(Comparator comparator)
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException
    {
        RealConvergenceChecker checker = getConvergenceChecker();
        boolean converged;
        do
        {
            incrementIterationsCounter();
            RealPointValuePair original[] = simplex;
            RealPointValuePair best = original[0];
            RealPointValuePair reflected = evaluateNewSimplex(original, 1.0D, comparator);
            if(comparator.compare(reflected, best) < 0)
            {
                RealPointValuePair reflectedSimplex[] = simplex;
                RealPointValuePair expanded = evaluateNewSimplex(original, khi, comparator);
                if(comparator.compare(reflected, expanded) <= 0)
                    simplex = reflectedSimplex;
                return;
            }
            RealPointValuePair contracted = evaluateNewSimplex(original, gamma, comparator);
            if(comparator.compare(contracted, best) < 0)
                return;
            int iter = getIterations();
            converged = true;
            for(int i = 0; i < simplex.length; i++)
                converged &= checker.converged(iter, original[i], simplex[i]);

        } while(!converged);
    }

    private RealPointValuePair evaluateNewSimplex(RealPointValuePair original[], double coeff, Comparator comparator)
        throws FunctionEvaluationException, OptimizationException
    {
        double xSmallest[] = original[0].getPointRef();
        int n = xSmallest.length;
        simplex = new RealPointValuePair[n + 1];
        simplex[0] = original[0];
        for(int i = 1; i <= n; i++)
        {
            double xOriginal[] = original[i].getPointRef();
            double xTransformed[] = new double[n];
            for(int j = 0; j < n; j++)
                xTransformed[j] = xSmallest[j] + coeff * (xSmallest[j] - xOriginal[j]);

            simplex[i] = new RealPointValuePair(xTransformed, (0.0D / 0.0D), false);
        }

        evaluateSimplex(comparator);
        return simplex[0];
    }

    private final double khi;
    private final double gamma;
}
