// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HypergeometricDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.util.MathUtils;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractIntegerDistribution, HypergeometricDistribution, SaddlePointExpansion

public class HypergeometricDistributionImpl extends AbstractIntegerDistribution
    implements HypergeometricDistribution, Serializable
{

    public HypergeometricDistributionImpl(int populationSize, int numberOfSuccesses, int sampleSize)
    {
        if(numberOfSuccesses > populationSize)
            throw MathRuntimeException.createIllegalArgumentException("number of successes ({0}) must be less than or equal to population size ({1})", new Object[] {
                Integer.valueOf(numberOfSuccesses), Integer.valueOf(populationSize)
            });
        if(sampleSize > populationSize)
        {
            throw MathRuntimeException.createIllegalArgumentException("sample size ({0}) must be less than or equal to population size ({1})", new Object[] {
                Integer.valueOf(sampleSize), Integer.valueOf(populationSize)
            });
        } else
        {
            setPopulationSizeInternal(populationSize);
            setSampleSizeInternal(sampleSize);
            setNumberOfSuccessesInternal(numberOfSuccesses);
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
            ret = innerCumulativeProbability(domain[0], x, 1, populationSize, numberOfSuccesses, sampleSize);
        return ret;
    }

    private int[] getDomain(int n, int m, int k)
    {
        return (new int[] {
            getLowerDomain(n, m, k), getUpperDomain(m, k)
        });
    }

    protected int getDomainLowerBound(double p)
    {
        return getLowerDomain(populationSize, numberOfSuccesses, sampleSize);
    }

    protected int getDomainUpperBound(double p)
    {
        return getUpperDomain(sampleSize, numberOfSuccesses);
    }

    private int getLowerDomain(int n, int m, int k)
    {
        return Math.max(0, m - (n - k));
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
        return Math.min(k, m);
    }

    public double probability(int x)
    {
        int domain[] = getDomain(populationSize, numberOfSuccesses, sampleSize);
        double ret;
        if(x < domain[0] || x > domain[1])
        {
            ret = 0.0D;
        } else
        {
            double p = (double)sampleSize / (double)populationSize;
            double q = (double)(populationSize - sampleSize) / (double)populationSize;
            double p1 = SaddlePointExpansion.logBinomialProbability(x, numberOfSuccesses, p, q);
            double p2 = SaddlePointExpansion.logBinomialProbability(sampleSize - x, populationSize - numberOfSuccesses, p, q);
            double p3 = SaddlePointExpansion.logBinomialProbability(sampleSize, populationSize, p, q);
            ret = Math.exp((p1 + p2) - p3);
        }
        return ret;
    }

    private double probability(int n, int m, int k, int x)
    {
        return Math.exp((MathUtils.binomialCoefficientLog(m, x) + MathUtils.binomialCoefficientLog(n - m, k - x)) - MathUtils.binomialCoefficientLog(n, k));
    }

    /**
     * @deprecated Method setNumberOfSuccesses is deprecated
     */

    public void setNumberOfSuccesses(int num)
    {
        setNumberOfSuccessesInternal(num);
    }

    private void setNumberOfSuccessesInternal(int num)
    {
        if(num < 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("number of successes must be non-negative ({0})", new Object[] {
                Integer.valueOf(num)
            });
        } else
        {
            numberOfSuccesses = num;
            return;
        }
    }

    /**
     * @deprecated Method setPopulationSize is deprecated
     */

    public void setPopulationSize(int size)
    {
        setPopulationSizeInternal(size);
    }

    private void setPopulationSizeInternal(int size)
    {
        if(size <= 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("population size must be positive ({0})", new Object[] {
                Integer.valueOf(size)
            });
        } else
        {
            populationSize = size;
            return;
        }
    }

    /**
     * @deprecated Method setSampleSize is deprecated
     */

    public void setSampleSize(int size)
    {
        setSampleSizeInternal(size);
    }

    private void setSampleSizeInternal(int size)
    {
        if(size < 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("sample size must be positive ({0})", new Object[] {
                Integer.valueOf(size)
            });
        } else
        {
            sampleSize = size;
            return;
        }
    }

    public double upperCumulativeProbability(int x)
    {
        int domain[] = getDomain(populationSize, numberOfSuccesses, sampleSize);
        double ret;
        if(x < domain[0])
            ret = 1.0D;
        else
        if(x > domain[1])
            ret = 0.0D;
        else
            ret = innerCumulativeProbability(domain[1], x, -1, populationSize, numberOfSuccesses, sampleSize);
        return ret;
    }

    private double innerCumulativeProbability(int x0, int x1, int dx, int n, int m, int k)
    {
        double ret;
        for(ret = probability(n, m, k, x0); x0 != x1; ret += probability(n, m, k, x0))
            x0 += dx;

        return ret;
    }

    private static final long serialVersionUID = 0xf9efb78d739fed6dL;
    private int numberOfSuccesses;
    private int populationSize;
    private int sampleSize;
}
