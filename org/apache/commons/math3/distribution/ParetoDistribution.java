// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParetoDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class ParetoDistribution extends AbstractRealDistribution
{

    public ParetoDistribution()
    {
        this(1.0D, 1.0D);
    }

    public ParetoDistribution(double scale, double shape)
        throws NotStrictlyPositiveException
    {
        this(scale, shape, 1.0000000000000001E-009D);
    }

    public ParetoDistribution(double scale, double shape, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        this(((RandomGenerator) (new Well19937c())), scale, shape, inverseCumAccuracy);
    }

    public ParetoDistribution(RandomGenerator rng, double scale, double shape)
        throws NotStrictlyPositiveException
    {
        this(rng, scale, shape, 1.0000000000000001E-009D);
    }

    public ParetoDistribution(RandomGenerator rng, double scale, double shape, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        super(rng);
        if(scale <= 0.0D)
            throw new NotStrictlyPositiveException(LocalizedFormats.SCALE, Double.valueOf(scale));
        if(shape <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.SHAPE, Double.valueOf(shape));
        } else
        {
            this.scale = scale;
            this.shape = shape;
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
        if(x < scale)
            return 0.0D;
        else
            return (FastMath.pow(scale, shape) / FastMath.pow(x, shape + 1.0D)) * shape;
    }

    public double logDensity(double x)
    {
        if(x < scale)
            return (-1.0D / 0.0D);
        else
            return (FastMath.log(scale) * shape - FastMath.log(x) * (shape + 1.0D)) + FastMath.log(shape);
    }

    public double cumulativeProbability(double x)
    {
        if(x <= scale)
            return 0.0D;
        else
            return 1.0D - FastMath.pow(scale / x, shape);
    }

    /**
     * @deprecated Method cumulativeProbability is deprecated
     */

    public double cumulativeProbability(double x0, double x1)
        throws NumberIsTooLargeException
    {
        return probability(x0, x1);
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        if(shape <= 1.0D)
            return (1.0D / 0.0D);
        else
            return (shape * scale) / (shape - 1.0D);
    }

    public double getNumericalVariance()
    {
        if(shape <= 2D)
        {
            return (1.0D / 0.0D);
        } else
        {
            double s = shape - 1.0D;
            return (scale * scale * shape) / (s * s) / (shape - 2D);
        }
    }

    public double getSupportLowerBound()
    {
        return scale;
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
        double n = random.nextDouble();
        return scale / FastMath.pow(n, 1.0D / shape);
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x1332a78L;
    private final double scale;
    private final double shape;
    private final double solverAbsoluteAccuracy;
}
