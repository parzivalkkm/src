// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractRealDistribution.java

package org.apache.commons.math3.distribution;

import java.io.Serializable;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.solvers.UnivariateSolverUtils;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomDataImpl;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            RealDistribution

public abstract class AbstractRealDistribution
    implements RealDistribution, Serializable
{

    /**
     * @deprecated Method AbstractRealDistribution is deprecated
     */

    protected AbstractRealDistribution()
    {
        randomData = new RandomDataImpl();
        solverAbsoluteAccuracy = 9.9999999999999995E-007D;
        random = null;
    }

    protected AbstractRealDistribution(RandomGenerator rng)
    {
        randomData = new RandomDataImpl();
        solverAbsoluteAccuracy = 9.9999999999999995E-007D;
        random = rng;
    }

    /**
     * @deprecated Method cumulativeProbability is deprecated
     */

    public double cumulativeProbability(double x0, double x1)
        throws NumberIsTooLargeException
    {
        return probability(x0, x1);
    }

    public double probability(double x0, double x1)
    {
        if(x0 > x1)
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT, Double.valueOf(x0), Double.valueOf(x1), true);
        else
            return cumulativeProbability(x1) - cumulativeProbability(x0);
    }

    public double inverseCumulativeProbability(final double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        double lowerBound = getSupportLowerBound();
        if(p == 0.0D)
            return lowerBound;
        double upperBound = getSupportUpperBound();
        if(p == 1.0D)
            return upperBound;
        double mu = getNumericalMean();
        double sig = FastMath.sqrt(getNumericalVariance());
        boolean chebyshevApplies = !Double.isInfinite(mu) && !Double.isNaN(mu) && !Double.isInfinite(sig) && !Double.isNaN(sig);
        if(lowerBound == (-1.0D / 0.0D))
            if(chebyshevApplies)
                lowerBound = mu - sig * FastMath.sqrt((1.0D - p) / p);
            else
                for(lowerBound = -1D; cumulativeProbability(lowerBound) >= p; lowerBound *= 2D);
        if(upperBound == (1.0D / 0.0D))
            if(chebyshevApplies)
                upperBound = mu + sig * FastMath.sqrt(p / (1.0D - p));
            else
                for(upperBound = 1.0D; cumulativeProbability(upperBound) < p; upperBound *= 2D);
        UnivariateFunction toSolve = new UnivariateFunction() {

            public double value(double x)
            {
                return cumulativeProbability(x) - p;
            }

            final double val$p;
            final AbstractRealDistribution this$0;

            
            {
                this$0 = AbstractRealDistribution.this;
                p = d;
                super();
            }
        }
;
        double x = UnivariateSolverUtils.solve(toSolve, lowerBound, upperBound, getSolverAbsoluteAccuracy());
        if(!isSupportConnected())
        {
            double dx = getSolverAbsoluteAccuracy();
            if(x - dx >= getSupportLowerBound())
            {
                double px = cumulativeProbability(x);
                if(cumulativeProbability(x - dx) == px)
                {
                    for(upperBound = x; upperBound - lowerBound > dx;)
                    {
                        double midPoint = 0.5D * (lowerBound + upperBound);
                        if(cumulativeProbability(midPoint) < px)
                            lowerBound = midPoint;
                        else
                            upperBound = midPoint;
                    }

                    return upperBound;
                }
            }
        }
        return x;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public void reseedRandomGenerator(long seed)
    {
        random.setSeed(seed);
        randomData.reSeed(seed);
    }

    public double sample()
    {
        return inverseCumulativeProbability(random.nextDouble());
    }

    public double[] sample(int sampleSize)
    {
        if(sampleSize <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, Integer.valueOf(sampleSize));
        double out[] = new double[sampleSize];
        for(int i = 0; i < sampleSize; i++)
            out[i] = sample();

        return out;
    }

    public double probability(double x)
    {
        return 0.0D;
    }

    public double logDensity(double x)
    {
        return FastMath.log(density(x));
    }

    public static final double SOLVER_DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
    private static final long serialVersionUID = 0xff78dc981b341f3eL;
    /**
     * @deprecated Field randomData is deprecated
     */
    protected RandomDataImpl randomData;
    protected final RandomGenerator random;
    private double solverAbsoluteAccuracy;
}
