// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Beta;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class FDistribution extends AbstractRealDistribution
{

    public FDistribution(double numeratorDegreesOfFreedom, double denominatorDegreesOfFreedom)
        throws NotStrictlyPositiveException
    {
        this(numeratorDegreesOfFreedom, denominatorDegreesOfFreedom, 1.0000000000000001E-009D);
    }

    public FDistribution(double numeratorDegreesOfFreedom, double denominatorDegreesOfFreedom, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        this(((RandomGenerator) (new Well19937c())), numeratorDegreesOfFreedom, denominatorDegreesOfFreedom, inverseCumAccuracy);
    }

    public FDistribution(RandomGenerator rng, double numeratorDegreesOfFreedom, double denominatorDegreesOfFreedom)
        throws NotStrictlyPositiveException
    {
        this(rng, numeratorDegreesOfFreedom, denominatorDegreesOfFreedom, 1.0000000000000001E-009D);
    }

    public FDistribution(RandomGenerator rng, double numeratorDegreesOfFreedom, double denominatorDegreesOfFreedom, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        super(rng);
        numericalVariance = (0.0D / 0.0D);
        numericalVarianceIsCalculated = false;
        if(numeratorDegreesOfFreedom <= 0.0D)
            throw new NotStrictlyPositiveException(LocalizedFormats.DEGREES_OF_FREEDOM, Double.valueOf(numeratorDegreesOfFreedom));
        if(denominatorDegreesOfFreedom <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.DEGREES_OF_FREEDOM, Double.valueOf(denominatorDegreesOfFreedom));
        } else
        {
            this.numeratorDegreesOfFreedom = numeratorDegreesOfFreedom;
            this.denominatorDegreesOfFreedom = denominatorDegreesOfFreedom;
            solverAbsoluteAccuracy = inverseCumAccuracy;
            return;
        }
    }

    public double density(double x)
    {
        return FastMath.exp(logDensity(x));
    }

    public double logDensity(double x)
    {
        double nhalf = numeratorDegreesOfFreedom / 2D;
        double mhalf = denominatorDegreesOfFreedom / 2D;
        double logx = FastMath.log(x);
        double logn = FastMath.log(numeratorDegreesOfFreedom);
        double logm = FastMath.log(denominatorDegreesOfFreedom);
        double lognxm = FastMath.log(numeratorDegreesOfFreedom * x + denominatorDegreesOfFreedom);
        return (((nhalf * logn + nhalf * logx) - logx) + mhalf * logm) - nhalf * lognxm - mhalf * lognxm - Beta.logBeta(nhalf, mhalf);
    }

    public double cumulativeProbability(double x)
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

    public double getNumeratorDegreesOfFreedom()
    {
        return numeratorDegreesOfFreedom;
    }

    public double getDenominatorDegreesOfFreedom()
    {
        return denominatorDegreesOfFreedom;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        double denominatorDF = getDenominatorDegreesOfFreedom();
        if(denominatorDF > 2D)
            return denominatorDF / (denominatorDF - 2D);
        else
            return (0.0D / 0.0D);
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
        double denominatorDF = getDenominatorDegreesOfFreedom();
        if(denominatorDF > 4D)
        {
            double numeratorDF = getNumeratorDegreesOfFreedom();
            double denomDFMinusTwo = denominatorDF - 2D;
            return (2D * (denominatorDF * denominatorDF) * ((numeratorDF + denominatorDF) - 2D)) / (numeratorDF * (denomDFMinusTwo * denomDFMinusTwo) * (denominatorDF - 4D));
        } else
        {
            return (0.0D / 0.0D);
        }
    }

    public double getSupportLowerBound()
    {
        return 0.0D;
    }

    public double getSupportUpperBound()
    {
        return (1.0D / 0.0D);
    }

    public boolean isSupportLowerBoundInclusive()
    {
        return false;
    }

    public boolean isSupportUpperBoundInclusive()
    {
        return false;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x89cfd4fb8fdf9f62L;
    private final double numeratorDegreesOfFreedom;
    private final double denominatorDegreesOfFreedom;
    private final double solverAbsoluteAccuracy;
    private double numericalVariance;
    private boolean numericalVarianceIsCalculated;
}
