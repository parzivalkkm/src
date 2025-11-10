// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PascalDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.special.Beta;
import org.apache.commons.math.util.MathUtils;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractIntegerDistribution, PascalDistribution

public class PascalDistributionImpl extends AbstractIntegerDistribution
    implements PascalDistribution, Serializable
{

    public PascalDistributionImpl(int r, double p)
    {
        setNumberOfSuccessesInternal(r);
        setProbabilityOfSuccessInternal(p);
    }

    public int getNumberOfSuccesses()
    {
        return numberOfSuccesses;
    }

    public double getProbabilityOfSuccess()
    {
        return probabilityOfSuccess;
    }

    /**
     * @deprecated Method setNumberOfSuccesses is deprecated
     */

    public void setNumberOfSuccesses(int successes)
    {
        setNumberOfSuccessesInternal(successes);
    }

    private void setNumberOfSuccessesInternal(int successes)
    {
        if(successes < 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("number of successes must be non-negative ({0})", new Object[] {
                Integer.valueOf(successes)
            });
        } else
        {
            numberOfSuccesses = successes;
            return;
        }
    }

    /**
     * @deprecated Method setProbabilityOfSuccess is deprecated
     */

    public void setProbabilityOfSuccess(double p)
    {
        setProbabilityOfSuccessInternal(p);
    }

    private void setProbabilityOfSuccessInternal(double p)
    {
        if(p < 0.0D || p > 1.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("{0} out of [{1}, {2}] range", new Object[] {
                Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D)
            });
        } else
        {
            probabilityOfSuccess = p;
            return;
        }
    }

    protected int getDomainLowerBound(double p)
    {
        return -1;
    }

    protected int getDomainUpperBound(double p)
    {
        return 0x7ffffffe;
    }

    public double cumulativeProbability(int x)
        throws MathException
    {
        double ret;
        if(x < 0)
            ret = 0.0D;
        else
            ret = Beta.regularizedBeta(probabilityOfSuccess, numberOfSuccesses, x + 1);
        return ret;
    }

    public double probability(int x)
    {
        double ret;
        if(x < 0)
            ret = 0.0D;
        else
            ret = MathUtils.binomialCoefficientDouble((x + numberOfSuccesses) - 1, numberOfSuccesses - 1) * Math.pow(probabilityOfSuccess, numberOfSuccesses) * Math.pow(1.0D - probabilityOfSuccess, x);
        return ret;
    }

    public int inverseCumulativeProbability(double p)
        throws MathException
    {
        int ret;
        if(p == 0.0D)
            ret = -1;
        else
        if(p == 1.0D)
            ret = 0x7fffffff;
        else
            ret = super.inverseCumulativeProbability(p);
        return ret;
    }

    private static final long serialVersionUID = 0x5db17834c1f59437L;
    private int numberOfSuccesses;
    private double probabilityOfSuccess;
}
