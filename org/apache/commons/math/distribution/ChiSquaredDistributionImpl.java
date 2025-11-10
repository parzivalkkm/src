// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChiSquaredDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathException;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractContinuousDistribution, GammaDistributionImpl, ChiSquaredDistribution, GammaDistribution

public class ChiSquaredDistributionImpl extends AbstractContinuousDistribution
    implements ChiSquaredDistribution, Serializable
{

    public ChiSquaredDistributionImpl(double df)
    {
        this(df, ((GammaDistribution) (new GammaDistributionImpl(df / 2D, 2D))));
    }

    /**
     * @deprecated Method ChiSquaredDistributionImpl is deprecated
     */

    public ChiSquaredDistributionImpl(double df, GammaDistribution g)
    {
        setGammaInternal(g);
        setDegreesOfFreedomInternal(df);
        solverAbsoluteAccuracy = 1.0000000000000001E-009D;
    }

    public ChiSquaredDistributionImpl(double df, double inverseCumAccuracy)
    {
        gamma = new GammaDistributionImpl(df / 2D, 2D);
        setDegreesOfFreedomInternal(df);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    /**
     * @deprecated Method setDegreesOfFreedom is deprecated
     */

    public void setDegreesOfFreedom(double degreesOfFreedom)
    {
        setDegreesOfFreedomInternal(degreesOfFreedom);
    }

    private void setDegreesOfFreedomInternal(double degreesOfFreedom)
    {
        gamma.setAlpha(degreesOfFreedom / 2D);
    }

    public double getDegreesOfFreedom()
    {
        return gamma.getAlpha() * 2D;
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
        return gamma.density(Double.valueOf(x));
    }

    public double cumulativeProbability(double x)
        throws MathException
    {
        return gamma.cumulativeProbability(x);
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
        return 4.9406564584124654E-324D * gamma.getBeta();
    }

    protected double getDomainUpperBound(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = getDegreesOfFreedom();
        else
            ret = 1.7976931348623157E+308D;
        return ret;
    }

    protected double getInitialDomain(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = getDegreesOfFreedom() * 0.5D;
        else
            ret = getDegreesOfFreedom();
        return ret;
    }

    /**
     * @deprecated Method setGamma is deprecated
     */

    public void setGamma(GammaDistribution g)
    {
        setGammaInternal(g);
    }

    private void setGammaInternal(GammaDistribution g)
    {
        gamma = g;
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
    private static final long serialVersionUID = 0x8c1565c261d73e9aL;
    private GammaDistribution gamma;
    private final double solverAbsoluteAccuracy;
}
