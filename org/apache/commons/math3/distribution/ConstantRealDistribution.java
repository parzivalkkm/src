// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantRealDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.OutOfRangeException;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class ConstantRealDistribution extends AbstractRealDistribution
{

    public ConstantRealDistribution(double value)
    {
        super(null);
        this.value = value;
    }

    public double density(double x)
    {
        return x != value ? 0.0D : 1.0D;
    }

    public double cumulativeProbability(double x)
    {
        return x >= value ? 1.0D : 0.0D;
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        else
            return value;
    }

    public double getNumericalMean()
    {
        return value;
    }

    public double getNumericalVariance()
    {
        return 0.0D;
    }

    public double getSupportLowerBound()
    {
        return value;
    }

    public double getSupportUpperBound()
    {
        return value;
    }

    public boolean isSupportLowerBoundInclusive()
    {
        return true;
    }

    public boolean isSupportUpperBoundInclusive()
    {
        return true;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public double sample()
    {
        return value;
    }

    public void reseedRandomGenerator(long l)
    {
    }

    private static final long serialVersionUID = 0xc64cb8ccabf4763fL;
    private final double value;
}
