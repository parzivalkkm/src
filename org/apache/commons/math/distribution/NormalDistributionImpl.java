// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.*;
import org.apache.commons.math.special.Erf;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractContinuousDistribution, NormalDistribution

public class NormalDistributionImpl extends AbstractContinuousDistribution
    implements NormalDistribution, Serializable
{

    public NormalDistributionImpl(double mean, double sd)
    {
        this(mean, sd, 1.0000000000000001E-009D);
    }

    public NormalDistributionImpl(double mean, double sd, double inverseCumAccuracy)
    {
        this.mean = 0.0D;
        standardDeviation = 1.0D;
        setMeanInternal(mean);
        setStandardDeviationInternal(sd);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    public NormalDistributionImpl()
    {
        this(0.0D, 1.0D);
    }

    public double getMean()
    {
        return mean;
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
        mean = newMean;
    }

    public double getStandardDeviation()
    {
        return standardDeviation;
    }

    /**
     * @deprecated Method setStandardDeviation is deprecated
     */

    public void setStandardDeviation(double sd)
    {
        setStandardDeviationInternal(sd);
    }

    private void setStandardDeviationInternal(double sd)
    {
        if(sd <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("standard deviation must be positive ({0})", new Object[] {
                Double.valueOf(sd)
            });
        } else
        {
            standardDeviation = sd;
            return;
        }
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
        double x0 = x - mean;
        return Math.exp((-x0 * x0) / (2D * standardDeviation * standardDeviation)) / (standardDeviation * SQRT2PI);
    }

    public double cumulativeProbability(double x)
        throws MathException
    {
        try
        {
            return 0.5D * (1.0D + Erf.erf((x - mean) / (standardDeviation * Math.sqrt(2D))));
        }
        catch(MaxIterationsExceededException ex)
        {
            if(x < mean - 20D * standardDeviation)
                return 0.0D;
            if(x > mean + 20D * standardDeviation)
                return 1.0D;
            else
                throw ex;
        }
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double inverseCumulativeProbability(double p)
        throws MathException
    {
        if(p == 0.0D)
            return (-1.0D / 0.0D);
        if(p == 1.0D)
            return (1.0D / 0.0D);
        else
            return super.inverseCumulativeProbability(p);
    }

    protected double getDomainLowerBound(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = -1.7976931348623157E+308D;
        else
            ret = mean;
        return ret;
    }

    protected double getDomainUpperBound(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = mean;
        else
            ret = 1.7976931348623157E+308D;
        return ret;
    }

    protected double getInitialDomain(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = mean - standardDeviation;
        else
        if(p > 0.5D)
            ret = mean + standardDeviation;
        else
            ret = mean;
        return ret;
    }

    public volatile double density(Object x0)
        throws MathException
    {
        return density((Double)x0);
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x77342d30e8d1c6e4L;
    private static final double SQRT2PI = Math.sqrt(6.2831853071795862D);
    private double mean;
    private double standardDeviation;
    private final double solverAbsoluteAccuracy;

}
