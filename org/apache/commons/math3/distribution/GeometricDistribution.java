// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GeometricDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractIntegerDistribution

public class GeometricDistribution extends AbstractIntegerDistribution
{

    public GeometricDistribution(double p)
    {
        this(((RandomGenerator) (new Well19937c())), p);
    }

    public GeometricDistribution(RandomGenerator rng, double p)
    {
        super(rng);
        if(p <= 0.0D || p > 1.0D)
        {
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_RANGE_LEFT, Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        } else
        {
            probabilityOfSuccess = p;
            return;
        }
    }

    public double getProbabilityOfSuccess()
    {
        return probabilityOfSuccess;
    }

    public double probability(int x)
    {
        double ret;
        if(x < 0)
        {
            ret = 0.0D;
        } else
        {
            double p = probabilityOfSuccess;
            ret = FastMath.pow(1.0D - p, x) * p;
        }
        return ret;
    }

    public double logProbability(int x)
    {
        double ret;
        if(x < 0)
        {
            ret = (-1.0D / 0.0D);
        } else
        {
            double p = probabilityOfSuccess;
            ret = (double)x * FastMath.log1p(-p) + FastMath.log(p);
        }
        return ret;
    }

    public double cumulativeProbability(int x)
    {
        double ret;
        if(x < 0)
        {
            ret = 0.0D;
        } else
        {
            double p = probabilityOfSuccess;
            ret = 1.0D - FastMath.pow(1.0D - p, x + 1);
        }
        return ret;
    }

    public double getNumericalMean()
    {
        double p = probabilityOfSuccess;
        return (1.0D - p) / p;
    }

    public double getNumericalVariance()
    {
        double p = probabilityOfSuccess;
        return (1.0D - p) / (p * p);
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

    private static final long serialVersionUID = 0x1332acbL;
    private final double probabilityOfSuccess;
}
