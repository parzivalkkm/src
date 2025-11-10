// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GammaDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.special.Gamma;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractContinuousDistribution, GammaDistribution

public class GammaDistributionImpl extends AbstractContinuousDistribution
    implements GammaDistribution, Serializable
{

    public GammaDistributionImpl(double alpha, double beta)
    {
        this(alpha, beta, 1.0000000000000001E-009D);
    }

    public GammaDistributionImpl(double alpha, double beta, double inverseCumAccuracy)
    {
        setAlphaInternal(alpha);
        setBetaInternal(beta);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    public double cumulativeProbability(double x)
        throws MathException
    {
        double ret;
        if(x <= 0.0D)
            ret = 0.0D;
        else
            ret = Gamma.regularizedGammaP(alpha, x / beta);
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

    /**
     * @deprecated Method setAlpha is deprecated
     */

    public void setAlpha(double alpha)
    {
        setAlphaInternal(alpha);
    }

    private void setAlphaInternal(double newAlpha)
    {
        if(newAlpha <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("alpha must be positive ({0})", new Object[] {
                Double.valueOf(newAlpha)
            });
        } else
        {
            alpha = newAlpha;
            return;
        }
    }

    public double getAlpha()
    {
        return alpha;
    }

    /**
     * @deprecated Method setBeta is deprecated
     */

    public void setBeta(double newBeta)
    {
        setBetaInternal(newBeta);
    }

    private void setBetaInternal(double newBeta)
    {
        if(newBeta <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("beta must be positive ({0})", new Object[] {
                Double.valueOf(newBeta)
            });
        } else
        {
            beta = newBeta;
            return;
        }
    }

    public double getBeta()
    {
        return beta;
    }

    public double density(double x)
    {
        if(x < 0.0D)
            return 0.0D;
        else
            return ((Math.pow(x / beta, alpha - 1.0D) / beta) * Math.exp(-x / beta)) / Math.exp(Gamma.logGamma(alpha));
    }

    /**
     * @deprecated Method density is deprecated
     */

    public double density(Double x)
    {
        return density(x.doubleValue());
    }

    protected double getDomainLowerBound(double p)
    {
        return 4.9406564584124654E-324D;
    }

    protected double getDomainUpperBound(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = alpha * beta;
        else
            ret = 1.7976931348623157E+308D;
        return ret;
    }

    protected double getInitialDomain(double p)
    {
        double ret;
        if(p < 0.5D)
            ret = alpha * beta * 0.5D;
        else
            ret = alpha * beta;
        return ret;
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
    private static final long serialVersionUID = 0xd30aceed59815927L;
    private double alpha;
    private double beta;
    private final double solverAbsoluteAccuracy;
}
