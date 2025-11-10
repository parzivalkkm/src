// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ZipfDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractIntegerDistribution

public class ZipfDistribution extends AbstractIntegerDistribution
{

    public ZipfDistribution(int numberOfElements, double exponent)
    {
        this(((RandomGenerator) (new Well19937c())), numberOfElements, exponent);
    }

    public ZipfDistribution(RandomGenerator rng, int numberOfElements, double exponent)
        throws NotStrictlyPositiveException
    {
        super(rng);
        numericalMean = (0.0D / 0.0D);
        numericalMeanIsCalculated = false;
        numericalVariance = (0.0D / 0.0D);
        numericalVarianceIsCalculated = false;
        if(numberOfElements <= 0)
            throw new NotStrictlyPositiveException(LocalizedFormats.DIMENSION, Integer.valueOf(numberOfElements));
        if(exponent <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.EXPONENT, Double.valueOf(exponent));
        } else
        {
            this.numberOfElements = numberOfElements;
            this.exponent = exponent;
            return;
        }
    }

    public int getNumberOfElements()
    {
        return numberOfElements;
    }

    public double getExponent()
    {
        return exponent;
    }

    public double probability(int x)
    {
        if(x <= 0 || x > numberOfElements)
            return 0.0D;
        else
            return 1.0D / FastMath.pow(x, exponent) / generalizedHarmonic(numberOfElements, exponent);
    }

    public double logProbability(int x)
    {
        if(x <= 0 || x > numberOfElements)
            return (-1.0D / 0.0D);
        else
            return -FastMath.log(x) * exponent - FastMath.log(generalizedHarmonic(numberOfElements, exponent));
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

    public double getNumericalMean()
    {
        if(!numericalMeanIsCalculated)
        {
            numericalMean = calculateNumericalMean();
            numericalMeanIsCalculated = true;
        }
        return numericalMean;
    }

    protected double calculateNumericalMean()
    {
        int N = getNumberOfElements();
        double s = getExponent();
        double Hs1 = generalizedHarmonic(N, s - 1.0D);
        double Hs = generalizedHarmonic(N, s);
        return Hs1 / Hs;
    }

    public double getNumericalVariance()
    {
        if(!numericalVarianceIsCalculated)
        {
            numericalVariance = calculateNumericalVariance();
            numericalVarianceIsCalculated = true;
        }
        return numericalVariance;
    }

    protected double calculateNumericalVariance()
    {
        int N = getNumberOfElements();
        double s = getExponent();
        double Hs2 = generalizedHarmonic(N, s - 2D);
        double Hs1 = generalizedHarmonic(N, s - 1.0D);
        double Hs = generalizedHarmonic(N, s);
        return Hs2 / Hs - (Hs1 * Hs1) / (Hs * Hs);
    }

    private double generalizedHarmonic(int n, double m)
    {
        double value = 0.0D;
        for(int k = n; k > 0; k--)
            value += 1.0D / FastMath.pow(k, m);

        return value;
    }

    public int getSupportLowerBound()
    {
        return 1;
    }

    public int getSupportUpperBound()
    {
        return getNumberOfElements();
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    private static final long serialVersionUID = 0xfe0c64266559a10cL;
    private final int numberOfElements;
    private final double exponent;
    private double numericalMean;
    private boolean numericalMeanIsCalculated;
    private double numericalVariance;
    private boolean numericalVarianceIsCalculated;
}
