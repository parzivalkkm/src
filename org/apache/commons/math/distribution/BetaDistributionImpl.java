// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BetaDistributionImpl.java

package org.apache.commons.math.distribution;

import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.special.Beta;
import org.apache.commons.math.special.Gamma;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractContinuousDistribution, BetaDistribution

public class BetaDistributionImpl extends AbstractContinuousDistribution
    implements BetaDistribution
{

    public BetaDistributionImpl(double alpha, double beta, double inverseCumAccuracy)
    {
        this.alpha = alpha;
        this.beta = beta;
        z = (0.0D / 0.0D);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    public BetaDistributionImpl(double alpha, double beta)
    {
        this(alpha, beta, 1.0000000000000001E-009D);
    }

    /**
     * @deprecated Method setAlpha is deprecated
     */

    public void setAlpha(double alpha)
    {
        this.alpha = alpha;
        z = (0.0D / 0.0D);
    }

    public double getAlpha()
    {
        return alpha;
    }

    /**
     * @deprecated Method setBeta is deprecated
     */

    public void setBeta(double beta)
    {
        this.beta = beta;
        z = (0.0D / 0.0D);
    }

    public double getBeta()
    {
        return beta;
    }

    private void recomputeZ()
    {
        if(Double.isNaN(z))
            z = (Gamma.logGamma(alpha) + Gamma.logGamma(beta)) - Gamma.logGamma(alpha + beta);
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
        recomputeZ();
        if(x < 0.0D || x > 1.0D)
            return 0.0D;
        if(x == 0.0D)
            if(alpha < 1.0D)
                throw MathRuntimeException.createIllegalArgumentException("Cannot compute beta density at 0 when alpha = {0,number}", new Object[] {
                    Double.valueOf(alpha)
                });
            else
                return 0.0D;
        if(x == 1.0D)
        {
            if(beta < 1.0D)
                throw MathRuntimeException.createIllegalArgumentException("Cannot compute beta density at 1 when beta = %.3g", new Object[] {
                    Double.valueOf(beta)
                });
            else
                return 0.0D;
        } else
        {
            double logX = Math.log(x);
            double log1mX = Math.log1p(-x);
            return Math.exp(((alpha - 1.0D) * logX + (beta - 1.0D) * log1mX) - z);
        }
    }

    public double inverseCumulativeProbability(double p)
        throws MathException
    {
        if(p == 0.0D)
            return 0.0D;
        if(p == 1.0D)
            return 1.0D;
        else
            return super.inverseCumulativeProbability(p);
    }

    protected double getInitialDomain(double p)
    {
        return p;
    }

    protected double getDomainLowerBound(double p)
    {
        return 0.0D;
    }

    protected double getDomainUpperBound(double p)
    {
        return 1.0D;
    }

    public double cumulativeProbability(double x)
        throws MathException
    {
        if(x <= 0.0D)
            return 0.0D;
        if(x >= 1.0D)
            return 1.0D;
        else
            return Beta.regularizedBeta(x, alpha, beta);
    }

    public double cumulativeProbability(double x0, double x1)
        throws MathException
    {
        return cumulativeProbability(x1) - cumulativeProbability(x0);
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
    private static final long serialVersionUID = 0xef0ab46a7e0b1d5cL;
    private double alpha;
    private double beta;
    private double z;
    private final double solverAbsoluteAccuracy;
}
