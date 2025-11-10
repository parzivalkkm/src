// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HypergeometricDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractIntegerDistribution, SaddlePointExpansion

public class HypergeometricDistribution extends AbstractIntegerDistribution
{

    public HypergeometricDistribution(int populationSize, int numberOfSuccesses, int sampleSize)
        throws NotPositiveException, NotStrictlyPositiveException, NumberIsTooLargeException
    {
        this(((RandomGenerator) (new Well19937c())), populationSize, numberOfSuccesses, sampleSize);
    }

    public HypergeometricDistribution(RandomGenerator rng, int populationSize, int numberOfSuccesses, int sampleSize)
        throws NotPositiveException, NotStrictlyPositiveException, NumberIsTooLargeException
    {
        super(rng);
        numericalVariance = (0.0D / 0.0D);
        numericalVarianceIsCalculated = false;
        if(populationSize <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.POPULATION_SIZE, Integer.valueOf(populationSize));
        if(numberOfSuccesses < 0)
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_SUCCESSES, Integer.valueOf(numberOfSuccesses));
        if(sampleSize < 0)
            throw new NotPositiveException(LocalizedFormats.NUMBER_OF_SAMPLES, Integer.valueOf(sampleSize));
        if(numberOfSuccesses > populationSize)
            throw new NumberIsTooLargeException(LocalizedFormats.NUMBER_OF_SUCCESS_LARGER_THAN_POPULATION_SIZE, Integer.valueOf(numberOfSuccesses), Integer.valueOf(populationSize), true);
        if(sampleSize > populationSize)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.SAMPLE_SIZE_LARGER_THAN_POPULATION_SIZE, Integer.valueOf(sampleSize), Integer.valueOf(populationSize), true);
        } else
        {
            this.numberOfSuccesses = numberOfSuccesses;
            this.populationSize = populationSize;
            this.sampleSize = sampleSize;
            return;
        }
    }

    public double cumulativeProbability(int x)
    {
        int domain[] = getDomain(populationSize, numberOfSuccesses, sampleSize);
        double ret;
        if(x < domain[0])
            ret = 0.0D;
        else
        if(x >= domain[1])
            ret = 1.0D;
        else
            ret = innerCumulativeProbability(domain[0], x, 1);
        return ret;
    }

    private int[] getDomain(int n, int m, int k)
    {
        return (new int[] {
            getLowerDomain(n, m, k), getUpperDomain(m, k)
        });
    }

    private int getLowerDomain(int n, int m, int k)
    {
        return FastMath.max(0, m - (n - k));
    }

    public int getNumberOfSuccesses()
    {
        return numberOfSuccesses;
    }

    public int getPopulationSize()
    {
        return populationSize;
    }

    public int getSampleSize()
    {
        return sampleSize;
    }

    private int getUpperDomain(int m, int k)
    {
        return FastMath.min(k, m);
    }

    public double probability(int x)
    {
        double logProbability = logProbability(x);
        return logProbability != (-1.0D / 0.0D) ? FastMath.exp(logProbability) : 0.0D;
    }

    public double logProbability(int x)
    {
        int domain[] = getDomain(populationSize, numberOfSuccesses, sampleSize);
        double ret;
        if(x < domain[0] || x > domain[1])
        {
            ret = (-1.0D / 0.0D);
        } else
        {
            double p = (double)sampleSize / (double)populationSize;
            double q = (double)(populationSize - sampleSize) / (double)populationSize;
            double p1 = SaddlePointExpansion.logBinomialProbability(x, numberOfSuccesses, p, q);
            double p2 = SaddlePointExpansion.logBinomialProbability(sampleSize - x, populationSize - numberOfSuccesses, p, q);
            double p3 = SaddlePointExpansion.logBinomialProbability(sampleSize, populationSize, p, q);
            ret = (p1 + p2) - p3;
        }
        return ret;
    }

    public double upperCumulativeProbability(int x)
    {
        int domain[] = getDomain(populationSize, numberOfSuccesses, sampleSize);
        double ret;
        if(x <= domain[0])
            ret = 1.0D;
        else
        if(x > domain[1])
            ret = 0.0D;
        else
            ret = innerCumulativeProbability(domain[1], x, -1);
        return ret;
    }

    private double innerCumulativeProbability(int x0, int x1, int dx)
    {
        double ret;
        for(ret = probability(x0); x0 != x1; ret += probability(x0))
            x0 += dx;

        return ret;
    }

    public double getNumericalMean()
    {
        return (double)getSampleSize() * ((double)getNumberOfSuccesses() / (double)getPopulationSize());
    }

    public double getNumericalVariance()
    {
        if(!numericalVarianceIsCalculated)
        {
            numericalVariance = calculateNumericalVariance();
            numericalVarianceIsCalculated = true;
        }
        return numericalVariance;
    }

    protected double calculateNumericalVariance()
    {
        double N = getPopulationSize();
        double m = getNumberOfSuccesses();
        double n = getSampleSize();
        return (n * m * (N - n) * (N - m)) / (N * N * (N - 1.0D));
    }

    public int getSupportLowerBound()
    {
        return FastMath.max(0, (getSampleSize() + getNumberOfSuccesses()) - getPopulationSize());
    }

    public int getSupportUpperBound()
    {
        return FastMath.min(getNumberOfSuccesses(), getSampleSize());
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    private static final long serialVersionUID = 0xf9efb78d739fed6dL;
    private final int numberOfSuccesses;
    private final int populationSize;
    private final int sampleSize;
    private double numericalVariance;
    private boolean numericalVarianceIsCalculated;
}
