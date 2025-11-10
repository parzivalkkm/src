// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZipfDistributionImpl.java

package org.apache.commons.math.distribution;

import java.io.Serializable;
import org.apache.commons.math.MathRuntimeException;

// Referenced classes of package org.apache.commons.math.distribution:
//            AbstractIntegerDistribution, ZipfDistribution

public class ZipfDistributionImpl extends AbstractIntegerDistribution
    implements ZipfDistribution, Serializable
{

    public ZipfDistributionImpl(int numberOfElements, double exponent)
        throws IllegalArgumentException
    {
        setNumberOfElementsInternal(numberOfElements);
        setExponentInternal(exponent);
    }

    public int getNumberOfElements()
    {
        return numberOfElements;
    }

    /**
     * @deprecated Method setNumberOfElements is deprecated
     */

    public void setNumberOfElements(int n)
    {
        setNumberOfElementsInternal(n);
    }

    private void setNumberOfElementsInternal(int n)
        throws IllegalArgumentException
    {
        if(n <= 0)
        {
            throw MathRuntimeException.createIllegalArgumentException("invalid number of elements {0} (must be positive)", new Object[] {
                Integer.valueOf(n)
            });
        } else
        {
            numberOfElements = n;
            return;
        }
    }

    public double getExponent()
    {
        return exponent;
    }

    /**
     * @deprecated Method setExponent is deprecated
     */

    public void setExponent(double s)
    {
        setExponentInternal(s);
    }

    private void setExponentInternal(double s)
        throws IllegalArgumentException
    {
        if(s <= 0.0D)
        {
            throw MathRuntimeException.createIllegalArgumentException("invalid exponent {0} (must be positive)", new Object[] {
                Double.valueOf(s)
            });
        } else
        {
            exponent = s;
            return;
        }
    }

    public double probability(int x)
    {
        if(x <= 0 || x > numberOfElements)
            return 0.0D;
        else
            return 1.0D / Math.pow(x, exponent) / generalizedHarmonic(numberOfElements, exponent);
    }

    public double cumulativeProbability(int x)
    {
        if(x <= 0)
            return 0.0D;
        if(x >= numberOfElements)
            return 1.0D;
        else
            return generalizedHarmonic(x, exponent) / generalizedHarmonic(numberOfElements, exponent);
    }

    protected int getDomainLowerBound(double p)
    {
        return 0;
    }

    protected int getDomainUpperBound(double p)
    {
        return numberOfElements;
    }

    private double generalizedHarmonic(int n, double m)
    {
        double value = 0.0D;
        for(int k = n; k > 0; k--)
            value += 1.0D / Math.pow(k, m);

        return value;
    }

    private static final long serialVersionUID = 0xfe0c64266559a10cL;
    private int numberOfElements;
    private double exponent;
}
