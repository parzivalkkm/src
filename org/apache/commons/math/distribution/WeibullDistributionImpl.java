// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeibullDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractContinuousDistribution, WeibullDistribution

public class WeibullDistributionImpl extends AbstractContinuousDistribution
    implements WeibullDistribution, Serializable
{

    public WeibullDistributionImpl(double alpha, double beta)
    {
        this(alpha, beta, 1.0000000000000001E-009D);
    }

    public WeibullDistributionImpl(double alpha, double beta, double inverseCumAccuracy)
    {
        setShapeInternal(alpha);
        setScaleInternal(beta);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    public double cumulativeProbability(double x)
    {
        double ret;
        if(x <= 0.0D)
            ret = 0.0D;
        else
            ret = 1.0D - Math.exp(-Math.pow(x / scale, shape));
        return ret;
    }

    public double getShape()
    {
        return shape;
    }

    public double getScale()
    {
        return scale;
    }

    public double density(double x)
    {
        if(x < 0.0D)
        {
            return 0.0D;
        } else
        {
            double xscale = x / scale;
            double xscalepow = Math.pow(xscale, shape - 1.0D);
            double xscalepowshape = xscalepow * xscale;
            return (shape / scale) * xscalepow * Math.exp(-xscalepowshape);
        }
    }

    public double inverseCumulativeProbability(double p)
    {
        if(p < 0.0D || p > 1.0D)
            throw MathRuntimeException.createIllegalArgumentException("{0} out of [{1}, {2}] range", new Object[] {
                Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D)
            });
        double ret;
        if(p == 0.0D)
            ret = 0.0D;
        else
        if(p == 1.0D)
            ret = (1.0D / 0.0D);
        else
            ret = scale * Math.pow(-Math.log(1.0D - p), 1.0D / shape);
        return ret;
    }

    /**
     * @deprecated Method setShape is deprecated
     */

    public void setShape(double alpha)
    {
        setShapeInternal(alpha);
    }

    private void setShapeInternal(double alpha)
    {
        if(alpha <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("shape must be positive ({0})", new Object[] {
                Double.valueOf(alpha)
            });
        } else
        {
            shape = alpha;
            return;
        }
    }

    /**
     * @deprecated Method setScale is deprecated
     */

    public void setScale(double beta)
    {
        setScaleInternal(beta);
    }

    private void setScaleInternal(double beta)
    {
        if(beta <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("scale must be positive ({0})", new Object[] {
                Double.valueOf(beta)
            });
        } else
        {
            scale = beta;
            return;
        }
    }

    protected double getDomainLowerBound(double p)
    {
        return 0.0D;
    }

    protected double getDomainUpperBound(double p)
    {
        return 1.7976931348623157E+308D;
    }

    protected double getInitialDomain(double p)
    {
        return Math.pow(scale * Math.log(2D), 1.0D / shape);
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x77342d30e8d1c6e4L;
    private double shape;
    private double scale;
    private final double solverAbsoluteAccuracy;
}
