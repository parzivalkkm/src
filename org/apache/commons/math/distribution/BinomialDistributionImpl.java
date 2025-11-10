// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinomialDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.special.Beta;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractIntegerDistribution, BinomialDistribution, SaddlePointExpansion

public class BinomialDistributionImpl extends AbstractIntegerDistribution
    implements BinomialDistribution, Serializable
{

    public BinomialDistributionImpl(int trials, double p)
    {
        setNumberOfTrialsInternal(trials);
        setProbabilityOfSuccessInternal(p);
    }

    public int getNumberOfTrials()
    {
        return numberOfTrials;
    }

    public double getProbabilityOfSuccess()
    {
        return probabilityOfSuccess;
    }

    /**
     * @deprecated Method setNumberOfTrials is deprecated
     */

    public void setNumberOfTrials(int trials)
    {
        setNumberOfTrialsInternal(trials);
    }

    private void setNumberOfTrialsInternal(int trials)
    {
        if(trials < 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("number of trials must be non-negative ({0})", new Object[] {
                Integer.valueOf(trials)
            });
        } else
        {
            numberOfTrials = trials;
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
        return numberOfTrials;
    }

    public double cumulativeProbability(int x)
        throws MathException
    {
        double ret;
        if(x < 0)
            ret = 0.0D;
        else
        if(x >= numberOfTrials)
            ret = 1.0D;
        else
            ret = 1.0D - Beta.regularizedBeta(getProbabilityOfSuccess(), (double)x + 1.0D, numberOfTrials - x);
        return ret;
    }

    public double probability(int x)
    {
        double ret;
        if(x < 0 || x > numberOfTrials)
            ret = 0.0D;
        else
            ret = Math.exp(SaddlePointExpansion.logBinomialProbability(x, numberOfTrials, probabilityOfSuccess, 1.0D - probabilityOfSuccess));
        return ret;
    }

    public int inverseCumulativeProbability(double p)
        throws MathException
    {
        if(p == 0.0D)
            return -1;
        if(p == 1.0D)
            return 0x7fffffff;
        else
            return super.inverseCumulativeProbability(p);
    }

    private static final long serialVersionUID = 0x5db17834c1f59437L;
    private int numberOfTrials;
    private double probabilityOfSuccess;
}
