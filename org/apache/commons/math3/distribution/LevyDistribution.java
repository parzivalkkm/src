// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LevyDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Erf;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class LevyDistribution extends AbstractRealDistribution
{

    public LevyDistribution(double mu, double c)
    {
        this(((RandomGenerator) (new Well19937c())), mu, c);
    }

    public LevyDistribution(RandomGenerator rng, double mu, double c)
    {
        super(rng);
        this.mu = mu;
        this.c = c;
        halfC = 0.5D * c;
    }

    public double density(double x)
    {
        if(x < mu)
        {
            return (0.0D / 0.0D);
        } else
        {
            double delta = x - mu;
            double f = halfC / delta;
            return (FastMath.sqrt(f / 3.1415926535897931D) * FastMath.exp(-f)) / delta;
        }
    }

    public double logDensity(double x)
    {
        if(x < mu)
        {
            return (0.0D / 0.0D);
        } else
        {
            double delta = x - mu;
            double f = halfC / delta;
            return 0.5D * FastMath.log(f / 3.1415926535897931D) - f - FastMath.log(delta);
        }
    }

    public double cumulativeProbability(double x)
    {
        if(x < mu)
            return (0.0D / 0.0D);
        else
            return Erf.erfc(FastMath.sqrt(halfC / (x - mu)));
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
        {
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        } else
        {
            double t = Erf.erfcInv(p);
            return mu + halfC / (t * t);
        }
    }

    public double getScale()
    {
        return c;
    }

    public double getLocation()
    {
        return mu;
    }

    public double getNumericalMean()
    {
        return (1.0D / 0.0D);
    }

    public double getNumericalVariance()
    {
        return (1.0D / 0.0D);
    }

    public double getSupportLowerBound()
    {
        return mu;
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

    private static final long serialVersionUID = 0x1332a0aL;
    private final double mu;
    private final double c;
    private final double halfC;
}
