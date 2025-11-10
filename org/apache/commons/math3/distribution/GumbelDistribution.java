// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GumbelDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class GumbelDistribution extends AbstractRealDistribution
{

    public GumbelDistribution(double mu, double beta)
    {
        this(((RandomGenerator) (new Well19937c())), mu, beta);
    }

    public GumbelDistribution(RandomGenerator rng, double mu, double beta)
    {
        super(rng);
        if(beta <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.SCALE, Double.valueOf(beta));
        } else
        {
            this.beta = beta;
            this.mu = mu;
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
        double z = (x - mu) / beta;
        double t = FastMath.exp(-z);
        return FastMath.exp(-z - t) / beta;
    }

    public double cumulativeProbability(double x)
    {
        double z = (x - mu) / beta;
        return FastMath.exp(-FastMath.exp(-z));
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D));
        if(p == 0.0D)
            return (-1.0D / 0.0D);
        if(p == 1.0D)
            return (1.0D / 0.0D);
        else
            return mu - FastMath.log(-FastMath.log(p)) * beta;
    }

    public double getNumericalMean()
    {
        return mu + 0.57786367489546087D * beta;
    }

    public double getNumericalVariance()
    {
        return 1.6449340668482264D * (beta * beta);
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
    private static final double EULER = 0.57786367489546087D;
    private final double mu;
    private final double beta;
}
