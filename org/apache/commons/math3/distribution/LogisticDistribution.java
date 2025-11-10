// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogisticDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class LogisticDistribution extends AbstractRealDistribution
{

    public LogisticDistribution(double mu, double s)
    {
        this(((RandomGenerator) (new Well19937c())), mu, s);
    }

    public LogisticDistribution(RandomGenerator rng, double mu, double s)
    {
        super(rng);
        if(s <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.NOT_POSITIVE_SCALE, Double.valueOf(s));
        } else
        {
            this.mu = mu;
            this.s = s;
            return;
        }
    }

    public double getLocation()
    {
        return mu;
    }

    public double getScale()
    {
        return s;
    }

    public double density(double x)
    {
        double z = (x - mu) / s;
        double v = FastMath.exp(-z);
        return ((1.0D / s) * v) / ((1.0D + v) * (1.0D + v));
    }

    public double cumulativeProbability(double x)
    {
        double z = (1.0D / s) * (x - mu);
        return 1.0D / (1.0D + FastMath.exp(-z));
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D));
        if(p == 0.0D)
            return 0.0D;
        if(p == 1.0D)
            return (1.0D / 0.0D);
        else
            return s * Math.log(p / (1.0D - p)) + mu;
    }

    public double getNumericalMean()
    {
        return mu;
    }

    public double getNumericalVariance()
    {
        return 3.2898681336964528D * (1.0D / (s * s));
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
    private final double s;
}
