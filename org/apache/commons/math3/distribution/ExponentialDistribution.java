// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExponentialDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class ExponentialDistribution extends AbstractRealDistribution
{

    public ExponentialDistribution(double mean)
    {
        this(mean, 1.0000000000000001E-009D);
    }

    public ExponentialDistribution(double mean, double inverseCumAccuracy)
    {
        this(((RandomGenerator) (new Well19937c())), mean, inverseCumAccuracy);
    }

    public ExponentialDistribution(RandomGenerator rng, double mean)
        throws NotStrictlyPositiveException
    {
        this(rng, mean, 1.0000000000000001E-009D);
    }

    public ExponentialDistribution(RandomGenerator rng, double mean, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        super(rng);
        if(mean <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.MEAN, Double.valueOf(mean));
        } else
        {
            this.mean = mean;
            logMean = FastMath.log(mean);
            solverAbsoluteAccuracy = inverseCumAccuracy;
            return;
        }
    }

    public double getMean()
    {
        return mean;
    }

    public double density(double x)
    {
        double logDensity = logDensity(x);
        return logDensity != (-1.0D / 0.0D) ? FastMath.exp(logDensity) : 0.0D;
    }

    public double logDensity(double x)
    {
        if(x < 0.0D)
            return (-1.0D / 0.0D);
        else
            return -x / mean - logMean;
    }

    public double cumulativeProbability(double x)
    {
        double ret;
        if(x <= 0.0D)
            ret = 0.0D;
        else
            ret = 1.0D - FastMath.exp(-x / mean);
        return ret;
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D));
        double ret;
        if(p == 1.0D)
            ret = (1.0D / 0.0D);
        else
            ret = -mean * FastMath.log(1.0D - p);
        return ret;
    }

    public double sample()
    {
        double a = 0.0D;
        double u;
        for(u = random.nextDouble(); u < 0.5D; u *= 2D)
            a += EXPONENTIAL_SA_QI[0];

        u += u - 1.0D;
        if(u <= EXPONENTIAL_SA_QI[0])
            return mean * (a + u);
        int i = 0;
        double u2 = random.nextDouble();
        double umin = u2;
        do
        {
            i++;
            u2 = random.nextDouble();
            if(u2 < umin)
                umin = u2;
        } while(u > EXPONENTIAL_SA_QI[i]);
        return mean * (a + umin * EXPONENTIAL_SA_QI[0]);
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        return getMean();
    }

    public double getNumericalVariance()
    {
        double m = getMean();
        return m * m;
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
        return true;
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
    private static final long serialVersionUID = 0x21531e610042563cL;
    private static final double EXPONENTIAL_SA_QI[];
    private final double mean;
    private final double logMean;
    private final double solverAbsoluteAccuracy;

    static 
    {
        double LN2 = FastMath.log(2D);
        double qi = 0.0D;
        int i = 1;
        ResizableDoubleArray ra = new ResizableDoubleArray(20);
        while(qi < 1.0D) 
        {
            qi += FastMath.pow(LN2, i) / (double)CombinatoricsUtils.factorial(i);
            ra.addElement(qi);
            i++;
        }
        EXPONENTIAL_SA_QI = ra.getElements();
    }
}
