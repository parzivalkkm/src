// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.special.Beta;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractContinuousDistribution, FDistribution

public class FDistributionImpl extends AbstractContinuousDistribution
    implements FDistribution, Serializable
{

    public FDistributionImpl(double numeratorDegreesOfFreedom, double denominatorDegreesOfFreedom)
    {
        this(numeratorDegreesOfFreedom, denominatorDegreesOfFreedom, 1.0000000000000001E-009D);
    }

    public FDistributionImpl(double numeratorDegreesOfFreedom, double denominatorDegreesOfFreedom, double inverseCumAccuracy)
    {
        setNumeratorDegreesOfFreedomInternal(numeratorDegreesOfFreedom);
        setDenominatorDegreesOfFreedomInternal(denominatorDegreesOfFreedom);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    public double density(double x)
    {
        double nhalf = numeratorDegreesOfFreedom / 2D;
        double mhalf = denominatorDegreesOfFreedom / 2D;
        double logx = Math.log(x);
        double logn = Math.log(numeratorDegreesOfFreedom);
        double logm = Math.log(denominatorDegreesOfFreedom);
        double lognxm = Math.log(numeratorDegreesOfFreedom * x + denominatorDegreesOfFreedom);
        return Math.exp((((nhalf * logn + nhalf * logx) - logx) + mhalf * logm) - nhalf * lognxm - mhalf * lognxm - Beta.logBeta(nhalf, mhalf));
    }

    public double cumulativeProbability(double x)
        throws MathException
    {
        double ret;
        if(x <= 0.0D)
        {
            ret = 0.0D;
        } else
        {
            double n = numeratorDegreesOfFreedom;
            double m = denominatorDegreesOfFreedom;
            ret = Beta.regularizedBeta((n * x) / (m + n * x), 0.5D * n, 0.5D * m);
        }
        return ret;
    }

    public double inverseCumulativeProbability(double p)
        throws MathException
    {
        if(p == 0.0D)
            return 0.0D;
        if(p == 1.0D)
            return (1.0D / 0.0D);
        else
            return super.inverseCumulativeProbability(p);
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
        double ret = 1.0D;
        double d = denominatorDegreesOfFreedom;
        if(d > 2D)
            ret = d / (d - 2D);
        return ret;
    }

    /**
     * @deprecated Method setNumeratorDegreesOfFreedom is deprecated
     */

    public void setNumeratorDegreesOfFreedom(double degreesOfFreedom)
    {
        setNumeratorDegreesOfFreedomInternal(degreesOfFreedom);
    }

    private void setNumeratorDegreesOfFreedomInternal(double degreesOfFreedom)
    {
        if(degreesOfFreedom <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("degrees of freedom must be positive ({0})", new Object[] {
                Double.valueOf(degreesOfFreedom)
            });
        } else
        {
            numeratorDegreesOfFreedom = degreesOfFreedom;
            return;
        }
    }

    public double getNumeratorDegreesOfFreedom()
    {
        return numeratorDegreesOfFreedom;
    }

    /**
     * @deprecated Method setDenominatorDegreesOfFreedom is deprecated
     */

    public void setDenominatorDegreesOfFreedom(double degreesOfFreedom)
    {
        setDenominatorDegreesOfFreedomInternal(degreesOfFreedom);
    }

    private void setDenominatorDegreesOfFreedomInternal(double degreesOfFreedom)
    {
        if(degreesOfFreedom <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("degrees of freedom must be positive ({0})", new Object[] {
                Double.valueOf(degreesOfFreedom)
            });
        } else
        {
            denominatorDegreesOfFreedom = degreesOfFreedom;
            return;
        }
    }

    public double getDenominatorDegreesOfFreedom()
    {
        return denominatorDegreesOfFreedom;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final String NON_POSITIVE_DEGREES_OF_FREEDOM_MESSAGE = "degrees of freedom must be positive ({0})";
    private static final long serialVersionUID = 0x89cfd4fb8fdf9f62L;
    private double numeratorDegreesOfFreedom;
    private double denominatorDegreesOfFreedom;
    private final double solverAbsoluteAccuracy;
}
