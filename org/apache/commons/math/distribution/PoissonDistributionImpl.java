// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PoissonDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.special.Gamma;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractIntegerDistribution, NormalDistributionImpl, PoissonDistribution, NormalDistribution, 
//            SaddlePointExpansion

public class PoissonDistributionImpl extends AbstractIntegerDistribution
    implements PoissonDistribution, Serializable
{

    public PoissonDistributionImpl(double p)
    {
        this(p, ((NormalDistribution) (new NormalDistributionImpl())));
    }

    public PoissonDistributionImpl(double p, double epsilon, int maxIterations)
    {
        this.maxIterations = 0x989680;
        this.epsilon = 9.9999999999999998E-013D;
        setMean(p);
        this.epsilon = epsilon;
        this.maxIterations = maxIterations;
    }

    public PoissonDistributionImpl(double p, double epsilon)
    {
        maxIterations = 0x989680;
        this.epsilon = 9.9999999999999998E-013D;
        setMean(p);
        this.epsilon = epsilon;
    }

    public PoissonDistributionImpl(double p, int maxIterations)
    {
        this.maxIterations = 0x989680;
        epsilon = 9.9999999999999998E-013D;
        setMean(p);
        this.maxIterations = maxIterations;
    }

    /**
     * @deprecated Method PoissonDistributionImpl is deprecated
     */

    public PoissonDistributionImpl(double p, NormalDistribution z)
    {
        maxIterations = 0x989680;
        epsilon = 9.9999999999999998E-013D;
        setNormalAndMeanInternal(z, p);
    }

    public double getMean()
    {
        return mean;
    }

    /**
     * @deprecated Method setMean is deprecated
     */

    public void setMean(double p)
    {
        setNormalAndMeanInternal(normal, p);
    }

    private void setNormalAndMeanInternal(NormalDistribution z, double p)
    {
        if(p <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("the Poisson mean must be positive ({0})", new Object[] {
                Double.valueOf(p)
            });
        } else
        {
            mean = p;
            normal = z;
            normal.setMean(p);
            normal.setStandardDeviation(Math.sqrt(p));
            return;
        }
    }

    public double probability(int x)
    {
        double ret;
        if(x < 0 || x == 0x7fffffff)
            ret = 0.0D;
        else
        if(x == 0)
            ret = Math.exp(-mean);
        else
            ret = Math.exp(-SaddlePointExpansion.getStirlingError(x) - SaddlePointExpansion.getDeviancePart(x, mean)) / Math.sqrt(6.2831853071795862D * (double)x);
        return ret;
    }

    public double cumulativeProbability(int x)
        throws MathException
    {
        if(x < 0)
            return 0.0D;
        if(x == 0x7fffffff)
            return 1.0D;
        else
            return Gamma.regularizedGammaQ((double)x + 1.0D, mean, epsilon, maxIterations);
    }

    public double normalApproximateProbability(int x)
        throws MathException
    {
        return normal.cumulativeProbability((double)x + 0.5D);
    }

    protected int getDomainLowerBound(double p)
    {
        return 0;
    }

    protected int getDomainUpperBound(double p)
    {
        return 0x7fffffff;
    }

    /**
     * @deprecated Method setNormal is deprecated
     */

    public void setNormal(NormalDistribution value)
    {
        setNormalAndMeanInternal(value, mean);
    }

    public static final int DEFAULT_MAX_ITERATIONS = 0x989680;
    public static final double DEFAULT_EPSILON = 9.9999999999999998E-013D;
    private static final long serialVersionUID = 0xd182a3c189e6fa73L;
    private NormalDistribution normal;
    private double mean;
    private int maxIterations;
    private double epsilon;
}
