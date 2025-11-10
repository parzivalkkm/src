// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WeibullDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Gamma;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class WeibullDistribution extends AbstractRealDistribution
{

    public WeibullDistribution(double alpha, double beta)
        throws NotStrictlyPositiveException
    {
        this(alpha, beta, 1.0000000000000001E-009D);
    }

    public WeibullDistribution(double alpha, double beta, double inverseCumAccuracy)
    {
        this(((RandomGenerator) (new Well19937c())), alpha, beta, inverseCumAccuracy);
    }

    public WeibullDistribution(RandomGenerator rng, double alpha, double beta)
        throws NotStrictlyPositiveException
    {
        this(rng, alpha, beta, 1.0000000000000001E-009D);
    }

    public WeibullDistribution(RandomGenerator rng, double alpha, double beta, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        super(rng);
        numericalMean = (0.0D / 0.0D);
        numericalMeanIsCalculated = false;
        numericalVariance = (0.0D / 0.0D);
        numericalVarianceIsCalculated = false;
        if(alpha <= 0.0D)
            throw new NotStrictlyPositiveException(LocalizedFormats.SHAPE, Double.valueOf(alpha));
        if(beta <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.SCALE, Double.valueOf(beta));
        } else
        {
            scale = beta;
            shape = alpha;
            solverAbsoluteAccuracy = inverseCumAccuracy;
            return;
        }
    }

    public double getShape()
    {
        return shape;
    }

    public double getScale()
    {
        return scale;
    }

    public double density(double x)
    {
        if(x < 0.0D)
        {
            return 0.0D;
        } else
        {
            double xscale = x / scale;
            double xscalepow = FastMath.pow(xscale, shape - 1.0D);
            double xscalepowshape = xscalepow * xscale;
            return (shape / scale) * xscalepow * FastMath.exp(-xscalepowshape);
        }
    }

    public double logDensity(double x)
    {
        if(x < 0.0D)
        {
            return (-1.0D / 0.0D);
        } else
        {
            double xscale = x / scale;
            double logxscalepow = FastMath.log(xscale) * (shape - 1.0D);
            double xscalepowshape = FastMath.exp(logxscalepow) * xscale;
            return (FastMath.log(shape / scale) + logxscalepow) - xscalepowshape;
        }
    }

    public double cumulativeProbability(double x)
    {
        double ret;
        if(x <= 0.0D)
            ret = 0.0D;
        else
            ret = 1.0D - FastMath.exp(-FastMath.pow(x / scale, shape));
        return ret;
    }

    public double inverseCumulativeProbability(double p)
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Double.valueOf(0.0D), Double.valueOf(1.0D));
        double ret;
        if(p == 0.0D)
            ret = 0.0D;
        else
        if(p == 1.0D)
            ret = (1.0D / 0.0D);
        else
            ret = scale * FastMath.pow(-FastMath.log1p(-p), 1.0D / shape);
        return ret;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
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
        double sh = getShape();
        double sc = getScale();
        return sc * FastMath.exp(Gamma.logGamma(1.0D + 1.0D / sh));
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
        double sh = getShape();
        double sc = getScale();
        double mn = getNumericalMean();
        return sc * sc * FastMath.exp(Gamma.logGamma(1.0D + 2D / sh)) - mn * mn;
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
    private static final long serialVersionUID = 0x77342d30e8d1c6e4L;
    private final double shape;
    private final double scale;
    private final double solverAbsoluteAccuracy;
    private double numericalMean;
    private boolean numericalMeanIsCalculated;
    private double numericalVariance;
    private boolean numericalVarianceIsCalculated;
}
