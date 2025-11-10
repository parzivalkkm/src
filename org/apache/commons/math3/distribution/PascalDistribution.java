// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PascalDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Beta;
import org.apache.commons.math3.util.CombinatoricsUtils;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractIntegerDistribution

public class PascalDistribution extends AbstractIntegerDistribution
{

    public PascalDistribution(int r, double p)
        throws NotStrictlyPositiveException, OutOfRangeException
    {
        this(((RandomGenerator) (new Well19937c())), r, p);
    }

    public PascalDistribution(RandomGenerator rng, int r, double p)
        throws NotStrictlyPositiveException, OutOfRangeException
    {
        super(rng);
        if(r <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.NUMBER_OF_SUCCESSES, Integer.valueOf(r));
        if(p < 0.0D || p > 1.0D)
        {
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        } else
        {
            numberOfSuccesses = r;
            probabilityOfSuccess = p;
            logProbabilityOfSuccess = FastMath.log(p);
            log1mProbabilityOfSuccess = FastMath.log1p(-p);
            return;
        }
    }

    public int getNumberOfSuccesses()
    {
        return numberOfSuccesses;
    }

    public double getProbabilityOfSuccess()
    {
        return probabilityOfSuccess;
    }

    public double probability(int x)
    {
        double ret;
        if(x < 0)
            ret = 0.0D;
        else
            ret = CombinatoricsUtils.binomialCoefficientDouble((x + numberOfSuccesses) - 1, numberOfSuccesses - 1) * FastMath.pow(probabilityOfSuccess, numberOfSuccesses) * FastMath.pow(1.0D - probabilityOfSuccess, x);
        return ret;
    }

    public double logProbability(int x)
    {
        double ret;
        if(x < 0)
            ret = (-1.0D / 0.0D);
        else
            ret = CombinatoricsUtils.binomialCoefficientLog((x + numberOfSuccesses) - 1, numberOfSuccesses - 1) + logProbabilityOfSuccess * (double)numberOfSuccesses + log1mProbabilityOfSuccess * (double)x;
        return ret;
    }

    public double cumulativeProbability(int x)
    {
        double ret;
        if(x < 0)
            ret = 0.0D;
        else
            ret = Beta.regularizedBeta(probabilityOfSuccess, numberOfSuccesses, (double)x + 1.0D);
        return ret;
    }

    public double getNumericalMean()
    {
        double p = getProbabilityOfSuccess();
        double r = getNumberOfSuccesses();
        return (r * (1.0D - p)) / p;
    }

    public double getNumericalVariance()
    {
        double p = getProbabilityOfSuccess();
        double r = getNumberOfSuccesses();
        return (r * (1.0D - p)) / (p * p);
    }

    public int getSupportLowerBound()
    {
        return 0;
    }

    public int getSupportUpperBound()
    {
        return 0x7fffffff;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    private static final long serialVersionUID = 0x5db17834c1f59437L;
    private final int numberOfSuccesses;
    private final double probabilityOfSuccess;
    private final double logProbabilityOfSuccess;
    private final double log1mProbabilityOfSuccess;
}
