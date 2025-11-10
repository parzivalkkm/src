// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CauchyDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractContinuousDistribution, CauchyDistribution

public class CauchyDistributionImpl extends AbstractContinuousDistribution
    implements CauchyDistribution, Serializable
{

    public CauchyDistributionImpl()
    {
        this(0.0D, 1.0D);
    }

    public CauchyDistributionImpl(double median, double s)
    {
        this(median, s, 1.0000000000000001E-009D);
    }

    public CauchyDistributionImpl(double median, double s, double inverseCumAccuracy)
    {
        this.median = 0.0D;
        scale = 1.0D;
        setMedianInternal(median);
        setScaleInternal(s);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    public double cumulativeProbability(double x)
    {
        return 0.5D + Math.atan((x - median) / scale) / 3.1415926535897931D;
    }

    public double getMedian()
    {
        return median;
    }

    public double getScale()
    {
        return scale;
    }

    public double density(double x)
    {
        double dev = x - median;
        return 0.31830988618379069D * (scale / (dev * dev + scale * scale));
    }

    public double inverseCumulativeProbability(double p)
    {
        if(p < 0.0D || p > 1.0D)
            throw MathRuntimeException.createIllegalArgumentException("{0} out of [{1}, {2}] range", new Object[] {
                Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D)
            });
        double ret;
        if(p == 0.0D)
            ret = (-1.0D / 0.0D);
        else
        if(p == 1.0D)
            ret = (1.0D / 0.0D);
        else
            ret = median + scale * Math.tan(3.1415926535897931D * (p - 0.5D));
        return ret;
    }

    /**
     * @deprecated Method setMedian is deprecated
     */

    public void setMedian(double median)
    {
        setMedianInternal(median);
    }

    private void setMedianInternal(double newMedian)
    {
        median = newMedian;
    }

    /**
     * @deprecated Method setScale is deprecated
     */

    public void setScale(double s)
    {
        setScaleInternal(s);
    }

    private void setScaleInternal(double s)
    {
        if(s <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("scale must be positive ({0})", new Object[] {
                Double.valueOf(s)
            });
        } else
        {
            scale = s;
            return;
        }
    }

    protected double getDomainLowerBound(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = -1.7976931348623157E+308D;
        else
            ret = median;
        return ret;
    }

    protected double getDomainUpperBound(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = median;
        else
            ret = 1.7976931348623157E+308D;
        return ret;
    }

    protected double getInitialDomain(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = median - scale;
        else
        if(p > 0.5D)
            ret = median + scale;
        else
            ret = median;
        return ret;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x77342d30e8d1c6e4L;
    private double median;
    private double scale;
    private final double solverAbsoluteAccuracy;
}
