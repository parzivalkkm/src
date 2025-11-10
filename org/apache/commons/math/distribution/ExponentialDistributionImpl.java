// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExponentialDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractContinuousDistribution, ExponentialDistribution

public class ExponentialDistributionImpl extends AbstractContinuousDistribution
    implements ExponentialDistribution, Serializable
{

    public ExponentialDistributionImpl(double mean)
    {
        this(mean, 1.0000000000000001E-009D);
    }

    public ExponentialDistributionImpl(double mean, double inverseCumAccuracy)
    {
        setMeanInternal(mean);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    /**
     * @deprecated Method setMean is deprecated
     */

    public void setMean(double mean)
    {
        setMeanInternal(mean);
    }

    private void setMeanInternal(double newMean)
    {
        if(newMean <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("mean must be positive ({0})", new Object[] {
                Double.valueOf(newMean)
            });
        } else
        {
            mean = newMean;
            return;
        }
    }

    public double getMean()
    {
        return mean;
    }

    /**
     * @deprecated Method density is deprecated
     */

    public double density(Double x)
    {
        return density(x.doubleValue());
    }

    public double density(double x)
    {
        if(x < 0.0D)
            return 0.0D;
        else
            return Math.exp(-x / mean) / mean;
    }

    public double cumulativeProbability(double x)
        throws MathException
    {
        double ret;
        if(x <= 0.0D)
            ret = 0.0D;
        else
            ret = 1.0D - Math.exp(-x / mean);
        return ret;
    }

    public double inverseCumulativeProbability(double p)
        throws MathException
    {
        if(p < 0.0D || p > 1.0D)
            throw MathRuntimeException.createIllegalArgumentException("{0} out of [{1}, {2}] range", new Object[] {
                Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D)
            });
        double ret;
        if(p == 1.0D)
            ret = (1.0D / 0.0D);
        else
            ret = -mean * Math.log(1.0D - p);
        return ret;
    }

    protected double getDomainLowerBound(double p)
    {
        return 0.0D;
    }

    protected double getDomainUpperBound(double p)
    {
        if(p < 0.5D)
            return mean;
        else
            return 1.7976931348623157E+308D;
    }

    protected double getInitialDomain(double p)
    {
        if(p < 0.5D)
            return mean * 0.5D;
        else
            return mean;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public volatile double density(Object x0)
        throws MathException
    {
        return density((Double)x0);
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x21531e610042563cL;
    private double mean;
    private final double solverAbsoluteAccuracy;
}
