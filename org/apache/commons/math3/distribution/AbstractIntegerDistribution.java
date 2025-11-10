// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractIntegerDistribution.java

package org.apache.commons.math3.distribution;

import java.io.Serializable;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomDataImpl;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            IntegerDistribution

public abstract class AbstractIntegerDistribution
    implements IntegerDistribution, Serializable
{

    /**
     * @deprecated Method AbstractIntegerDistribution is deprecated
     */

    protected AbstractIntegerDistribution()
    {
        randomData = new RandomDataImpl();
        random = null;
    }

    protected AbstractIntegerDistribution(RandomGenerator rng)
    {
        randomData = new RandomDataImpl();
        random = rng;
    }

    public double cumulativeProbability(int x0, int x1)
        throws NumberIsTooLargeException
    {
        if(x1 < x0)
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT, Integer.valueOf(x0), Integer.valueOf(x1), true);
        else
            return cumulativeProbability(x1) - cumulativeProbability(x0);
    }

    public int inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        int lower = getSupportLowerBound();
        if(p == 0.0D)
            return lower;
        if(lower == 0x80000000)
        {
            if(checkedCumulativeProbability(lower) >= p)
                return lower;
        } else
        {
            lower--;
        }
        int upper = getSupportUpperBound();
        if(p == 1.0D)
            return upper;
        double mu = getNumericalMean();
        double sigma = FastMath.sqrt(getNumericalVariance());
        boolean chebyshevApplies = !Double.isInfinite(mu) && !Double.isNaN(mu) && !Double.isInfinite(sigma) && !Double.isNaN(sigma) && sigma != 0.0D;
        if(chebyshevApplies)
        {
            double k = FastMath.sqrt((1.0D - p) / p);
            double tmp = mu - k * sigma;
            if(tmp > (double)lower)
                lower = (int)FastMath.ceil(tmp) - 1;
            k = 1.0D / k;
            tmp = mu + k * sigma;
            if(tmp < (double)upper)
                upper = (int)FastMath.ceil(tmp) - 1;
        }
        return solveInverseCumulativeProbability(p, lower, upper);
    }

    protected int solveInverseCumulativeProbability(double p, int lower, int upper)
    {
        while(lower + 1 < upper) 
        {
            int xm = (lower + upper) / 2;
            if(xm < lower || xm > upper)
                xm = lower + (upper - lower) / 2;
            double pm = checkedCumulativeProbability(xm);
            if(pm >= p)
                upper = xm;
            else
                lower = xm;
        }
        return upper;
    }

    public void reseedRandomGenerator(long seed)
    {
        random.setSeed(seed);
        randomData.reSeed(seed);
    }

    public int sample()
    {
        return inverseCumulativeProbability(random.nextDouble());
    }

    public int[] sample(int sampleSize)
    {
        if(sampleSize <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, Integer.valueOf(sampleSize));
        int out[] = new int[sampleSize];
        for(int i = 0; i < sampleSize; i++)
            out[i] = sample();

        return out;
    }

    private double checkedCumulativeProbability(int argument)
        throws MathInternalError
    {
        double result = (0.0D / 0.0D);
        result = cumulativeProbability(argument);
        if(Double.isNaN(result))
            throw new MathInternalError(LocalizedFormats.DISCRETE_CUMULATIVE_PROBABILITY_RETURNED_NAN, new Object[] {
                Integer.valueOf(argument)
            });
        else
            return result;
    }

    public double logProbability(int x)
    {
        return FastMath.log(probability(x));
    }

    private static final long serialVersionUID = 0xf0177457e2152a4bL;
    /**
     * @deprecated Field randomData is deprecated
     */
    protected final RandomDataImpl randomData;
    protected final RandomGenerator random;
}
