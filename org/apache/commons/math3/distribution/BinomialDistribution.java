// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinomialDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotPositiveException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Beta;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractIntegerDistribution, SaddlePointExpansion

public class BinomialDistribution extends AbstractIntegerDistribution
{

    public BinomialDistribution(int trials, double p)
    {
        this(((RandomGenerator) (new Well19937c())), trials, p);
    }

    public BinomialDistribution(RandomGenerator rng, int trials, double p)
    {
        super(rng);
        if(trials < 0)
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_TRIALS, Integer.valueOf(trials));
        if(p < 0.0D || p > 1.0D)
        {
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        } else
        {
            probabilityOfSuccess = p;
            numberOfTrials = trials;
            return;
        }
    }

    public int getNumberOfTrials()
    {
        return numberOfTrials;
    }

    public double getProbabilityOfSuccess()
    {
        return probabilityOfSuccess;
    }

    public double probability(int x)
    {
        double logProbability = logProbability(x);
        return logProbability != (-1.0D / 0.0D) ? FastMath.exp(logProbability) : 0.0D;
    }

    public double logProbability(int x)
    {
        if(numberOfTrials == 0)
            return x != 0 ? (-1.0D / 0.0D) : 0.0D;
        double ret;
        if(x < 0 || x > numberOfTrials)
            ret = (-1.0D / 0.0D);
        else
            ret = SaddlePointExpansion.logBinomialProbability(x, numberOfTrials, probabilityOfSuccess, 1.0D - probabilityOfSuccess);
        return ret;
    }

    public double cumulativeProbability(int x)
    {
        double ret;
        if(x < 0)
            ret = 0.0D;
        else
        if(x >= numberOfTrials)
            ret = 1.0D;
        else
            ret = 1.0D - Beta.regularizedBeta(probabilityOfSuccess, (double)x + 1.0D, numberOfTrials - x);
        return ret;
    }

    public double getNumericalMean()
    {
        return (double)numberOfTrials * probabilityOfSuccess;
    }

    public double getNumericalVariance()
    {
        double p = probabilityOfSuccess;
        return (double)numberOfTrials * p * (1.0D - p);
    }

    public int getSupportLowerBound()
    {
        return probabilityOfSuccess >= 1.0D ? numberOfTrials : 0;
    }

    public int getSupportUpperBound()
    {
        return probabilityOfSuccess <= 0.0D ? 0 : numberOfTrials;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    private static final long serialVersionUID = 0x5db17834c1f59437L;
    private final int numberOfTrials;
    private final double probabilityOfSuccess;
}
