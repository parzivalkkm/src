// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LaplaceDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class LaplaceDistribution extends AbstractRealDistribution
{

    public LaplaceDistribution(double mu, double beta)
    {
        this(((RandomGenerator) (new Well19937c())), mu, beta);
    }

    public LaplaceDistribution(RandomGenerator rng, double mu, double beta)
    {
        super(rng);
        if(beta <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.NOT_POSITIVE_SCALE, Double.valueOf(beta));
        } else
        {
            this.mu = mu;
            this.beta = beta;
            return;
        }
    }

    public double getLocation()
    {
        return mu;
    }

    public double getScale()
    {
        return beta;
    }

    public double density(double x)
    {
        return FastMath.exp(-FastMath.abs(x - mu) / beta) / (2D * beta);
    }

    public double cumulativeProbability(double x)
    {
        if(x <= mu)
            return FastMath.exp((x - mu) / beta) / 2D;
        else
            return 1.0D - FastMath.exp((mu - x) / beta) / 2D;
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D));
        if(p == 0.0D)
            return (-1.0D / 0.0D);
        if(p == 1.0D)
        {
            return (1.0D / 0.0D);
        } else
        {
            double x = p <= 0.5D ? Math.log(2D * p) : -Math.log(2D - 2D * p);
            return mu + beta * x;
        }
    }

    public double getNumericalMean()
    {
        return mu;
    }

    public double getNumericalVariance()
    {
        return 2D * beta * beta;
    }

    public double getSupportLowerBound()
    {
        return (-1.0D / 0.0D);
    }

    public double getSupportUpperBound()
    {
        return (1.0D / 0.0D);
    }

    public boolean isSupportLowerBoundInclusive()
    {
        return false;
    }

    public boolean isSupportUpperBoundInclusive()
    {
        return false;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    private static final long serialVersionUID = 0x13353cbL;
    private final double mu;
    private final double beta;
}
