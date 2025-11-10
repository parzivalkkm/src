// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractContinuousDistribution.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;
import org.apache.commons.math.analysis.solvers.UnivariateRealSolverUtils;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractDistribution, ContinuousDistribution

public abstract class AbstractContinuousDistribution extends AbstractDistribution
    implements ContinuousDistribution, Serializable
{

    protected AbstractContinuousDistribution()
    {
        solverAbsoluteAccuracy = 9.9999999999999995E-007D;
    }

    public double density(double x)
        throws MathRuntimeException
    {
        throw new MathRuntimeException(new UnsupportedOperationException(), "This distribution does not have a density function implemented", new Object[0]);
    }

    public double inverseCumulativeProbability(final double p)
        throws MathException
    {
        if(p < 0.0D || p > 1.0D)
            throw MathRuntimeException.createIllegalArgumentException("{0} out of [{1}, {2}] range", new Object[] {
                Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D)
            });
        UnivariateRealFunction rootFindingFunction = new UnivariateRealFunction() {

            public double value(double x)
                throws FunctionEvaluationException
            {
                double ret = (0.0D / 0.0D);
                try
                {
                    ret = cumulativeProbability(x) - p;
                }
                catch(MathException ex)
                {
                    throw new FunctionEvaluationException(ex, x, ex.getPattern(), ex.getArguments());
                }
                if(Double.isNaN(ret))
                    throw new FunctionEvaluationException(x, "Cumulative probability function returned NaN for argument {0} p = {1}", new Object[] {
                        Double.valueOf(x), Double.valueOf(p)
                    });
                else
                    return ret;
            }

            final double val$p;
            final AbstractContinuousDistribution this$0;

            
            {
                this$0 = AbstractContinuousDistribution.this;
                p = d;
                super();
            }
        }
;
        double lowerBound = getDomainLowerBound(p);
        double upperBound = getDomainUpperBound(p);
        double bracket[] = null;
        try
        {
            bracket = UnivariateRealSolverUtils.bracket(rootFindingFunction, getInitialDomain(p), lowerBound, upperBound);
        }
        catch(ConvergenceException ex)
        {
            if(Math.abs(rootFindingFunction.value(lowerBound)) < getSolverAbsoluteAccuracy())
                return lowerBound;
            if(Math.abs(rootFindingFunction.value(upperBound)) < getSolverAbsoluteAccuracy())
                return upperBound;
            else
                throw new MathException(ex);
        }
        double root = UnivariateRealSolverUtils.solve(rootFindingFunction, bracket[0], bracket[1], getSolverAbsoluteAccuracy());
        return root;
    }

    protected abstract double getInitialDomain(double d);

    protected abstract double getDomainLowerBound(double d);

    protected abstract double getDomainUpperBound(double d);

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    private static final long serialVersionUID = 0xff78dc981b341f3eL;
    private double solverAbsoluteAccuracy;
}
