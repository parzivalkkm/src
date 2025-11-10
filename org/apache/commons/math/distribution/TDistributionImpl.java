// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.special.Beta;
import org.apache.commons.math.special.Gamma;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractContinuousDistribution, TDistribution

public class TDistributionImpl extends AbstractContinuousDistribution
    implements TDistribution, Serializable
{

    public TDistributionImpl(double degreesOfFreedom, double inverseCumAccuracy)
    {
        setDegreesOfFreedomInternal(degreesOfFreedom);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    public TDistributionImpl(double degreesOfFreedom)
    {
        this(degreesOfFreedom, 1.0000000000000001E-009D);
    }

    /**
     * @deprecated Method setDegreesOfFreedom is deprecated
     */

    public void setDegreesOfFreedom(double degreesOfFreedom)
    {
        setDegreesOfFreedomInternal(degreesOfFreedom);
    }

    private void setDegreesOfFreedomInternal(double newDegreesOfFreedom)
    {
        if(newDegreesOfFreedom <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("degrees of freedom must be positive ({0})", new Object[] {
                Double.valueOf(newDegreesOfFreedom)
            });
        } else
        {
            degreesOfFreedom = newDegreesOfFreedom;
            return;
        }
    }

    public double getDegreesOfFreedom()
    {
        return degreesOfFreedom;
    }

    public double density(double x)
    {
        double n = degreesOfFreedom;
        double nPlus1Over2 = (n + 1.0D) / 2D;
        return Math.exp(Gamma.logGamma(nPlus1Over2) - 0.5D * (Math.log(3.1415926535897931D) + Math.log(n)) - Gamma.logGamma(n / 2D) - nPlus1Over2 * Math.log(1.0D + (x * x) / n));
    }

    public double cumulativeProbability(double x)
        throws MathException
    {
        double ret;
        if(x == 0.0D)
        {
            ret = 0.5D;
        } else
        {
            double t = Beta.regularizedBeta(degreesOfFreedom / (degreesOfFreedom + x * x), 0.5D * degreesOfFreedom, 0.5D);
            if(x < 0.0D)
                ret = 0.5D * t;
            else
                ret = 1.0D - 0.5D * t;
        }
        return ret;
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
        return -1.7976931348623157E+308D;
    }

    protected double getDomainUpperBound(double p)
    {
        return 1.7976931348623157E+308D;
    }

    protected double getInitialDomain(double p)
    {
        return 0.0D;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0xaec7555076e5bbf2L;
    private double degreesOfFreedom;
    private final double solverAbsoluteAccuracy;
}
