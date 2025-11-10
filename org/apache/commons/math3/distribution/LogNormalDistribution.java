// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogNormalDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Erf;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class LogNormalDistribution extends AbstractRealDistribution
{

    public LogNormalDistribution()
    {
        this(0.0D, 1.0D);
    }

    public LogNormalDistribution(double scale, double shape)
        throws NotStrictlyPositiveException
    {
        this(scale, shape, 1.0000000000000001E-009D);
    }

    public LogNormalDistribution(double scale, double shape, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        this(((RandomGenerator) (new Well19937c())), scale, shape, inverseCumAccuracy);
    }

    public LogNormalDistribution(RandomGenerator rng, double scale, double shape)
        throws NotStrictlyPositiveException
    {
        this(rng, scale, shape, 1.0000000000000001E-009D);
    }

    public LogNormalDistribution(RandomGenerator rng, double scale, double shape, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        super(rng);
        if(shape <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.SHAPE, Double.valueOf(shape));
        } else
        {
            this.scale = scale;
            this.shape = shape;
            logShapePlusHalfLog2Pi = FastMath.log(shape) + 0.5D * FastMath.log(6.2831853071795862D);
            solverAbsoluteAccuracy = inverseCumAccuracy;
            return;
        }
    }

    public double getScale()
    {
        return scale;
    }

    public double getShape()
    {
        return shape;
    }

    public double density(double x)
    {
        if(x <= 0.0D)
        {
            return 0.0D;
        } else
        {
            double x0 = FastMath.log(x) - scale;
            double x1 = x0 / shape;
            return FastMath.exp(-0.5D * x1 * x1) / (shape * SQRT2PI * x);
        }
    }

    public double logDensity(double x)
    {
        if(x <= 0.0D)
        {
            return (-1.0D / 0.0D);
        } else
        {
            double logX = FastMath.log(x);
            double x0 = logX - scale;
            double x1 = x0 / shape;
            return -0.5D * x1 * x1 - (logShapePlusHalfLog2Pi + logX);
        }
    }

    public double cumulativeProbability(double x)
    {
        if(x <= 0.0D)
            return 0.0D;
        double dev = FastMath.log(x) - scale;
        if(FastMath.abs(dev) > 40D * shape)
            return dev >= 0.0D ? 1.0D : 0.0D;
        else
            return 0.5D + 0.5D * Erf.erf(dev / (shape * SQRT2));
    }

    /**
     * @deprecated Method cumulativeProbability is deprecated
     */

    public double cumulativeProbability(double x0, double x1)
        throws NumberIsTooLargeException
    {
        return probability(x0, x1);
    }

    public double probability(double x0, double x1)
        throws NumberIsTooLargeException
    {
        if(x0 > x1)
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT, Double.valueOf(x0), Double.valueOf(x1), true);
        if(x0 <= 0.0D || x1 <= 0.0D)
        {
            return super.probability(x0, x1);
        } else
        {
            double denom = shape * SQRT2;
            double v0 = (FastMath.log(x0) - scale) / denom;
            double v1 = (FastMath.log(x1) - scale) / denom;
            return 0.5D * Erf.erf(v0, v1);
        }
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        double s = shape;
        return FastMath.exp(scale + (s * s) / 2D);
    }

    public double getNumericalVariance()
    {
        double s = shape;
        double ss = s * s;
        return FastMath.expm1(ss) * FastMath.exp(2D * scale + ss);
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

    public double sample()
    {
        double n = random.nextGaussian();
        return FastMath.exp(scale + shape * n);
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x1330230L;
    private static final double SQRT2PI = FastMath.sqrt(6.2831853071795862D);
    private static final double SQRT2 = FastMath.sqrt(2D);
    private final double scale;
    private final double shape;
    private final double logShapePlusHalfLog2Pi;
    private final double solverAbsoluteAccuracy;

}
