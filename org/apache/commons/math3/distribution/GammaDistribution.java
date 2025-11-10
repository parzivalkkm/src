// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GammaDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Gamma;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class GammaDistribution extends AbstractRealDistribution
{

    public GammaDistribution(double shape, double scale)
        throws NotStrictlyPositiveException
    {
        this(shape, scale, 1.0000000000000001E-009D);
    }

    public GammaDistribution(double shape, double scale, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        this(((RandomGenerator) (new Well19937c())), shape, scale, inverseCumAccuracy);
    }

    public GammaDistribution(RandomGenerator rng, double shape, double scale)
        throws NotStrictlyPositiveException
    {
        this(rng, shape, scale, 1.0000000000000001E-009D);
    }

    public GammaDistribution(RandomGenerator rng, double shape, double scale, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        super(rng);
        if(shape <= 0.0D)
            throw new NotStrictlyPositiveException(LocalizedFormats.SHAPE, Double.valueOf(shape));
        if(scale <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.SCALE, Double.valueOf(scale));
        } else
        {
            this.shape = shape;
            this.scale = scale;
            solverAbsoluteAccuracy = inverseCumAccuracy;
            shiftedShape = shape + 4.7421875D + 0.5D;
            double aux = 2.7182818284590451D / (6.2831853071795862D * shiftedShape);
            densityPrefactor2 = (shape * FastMath.sqrt(aux)) / Gamma.lanczos(shape);
            logDensityPrefactor2 = (FastMath.log(shape) + 0.5D * FastMath.log(aux)) - FastMath.log(Gamma.lanczos(shape));
            densityPrefactor1 = (densityPrefactor2 / scale) * FastMath.pow(shiftedShape, -shape) * FastMath.exp(shape + 4.7421875D);
            logDensityPrefactor1 = (logDensityPrefactor2 - FastMath.log(scale) - FastMath.log(shiftedShape) * shape) + shape + 4.7421875D;
            minY = (shape + 4.7421875D) - FastMath.log(1.7976931348623157E+308D);
            maxLogY = FastMath.log(1.7976931348623157E+308D) / (shape - 1.0D);
            return;
        }
    }

    /**
     * @deprecated Method getAlpha is deprecated
     */

    public double getAlpha()
    {
        return shape;
    }

    public double getShape()
    {
        return shape;
    }

    /**
     * @deprecated Method getBeta is deprecated
     */

    public double getBeta()
    {
        return scale;
    }

    public double getScale()
    {
        return scale;
    }

    public double density(double x)
    {
        if(x < 0.0D)
            return 0.0D;
        double y = x / scale;
        if(y <= minY || FastMath.log(y) >= maxLogY)
        {
            double aux1 = (y - shiftedShape) / shiftedShape;
            double aux2 = shape * (FastMath.log1p(aux1) - aux1);
            double aux3 = (-y * 5.2421875D) / shiftedShape + 4.7421875D + aux2;
            return (densityPrefactor2 / x) * FastMath.exp(aux3);
        } else
        {
            return densityPrefactor1 * FastMath.exp(-y) * FastMath.pow(y, shape - 1.0D);
        }
    }

    public double logDensity(double x)
    {
        if(x < 0.0D)
            return (-1.0D / 0.0D);
        double y = x / scale;
        if(y <= minY || FastMath.log(y) >= maxLogY)
        {
            double aux1 = (y - shiftedShape) / shiftedShape;
            double aux2 = shape * (FastMath.log1p(aux1) - aux1);
            double aux3 = (-y * 5.2421875D) / shiftedShape + 4.7421875D + aux2;
            return (logDensityPrefactor2 - FastMath.log(x)) + aux3;
        } else
        {
            return (logDensityPrefactor1 - y) + FastMath.log(y) * (shape - 1.0D);
        }
    }

    public double cumulativeProbability(double x)
    {
        double ret;
        if(x <= 0.0D)
            ret = 0.0D;
        else
            ret = Gamma.regularizedGammaP(shape, x / scale);
        return ret;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        return shape * scale;
    }

    public double getNumericalVariance()
    {
        return shape * scale * scale;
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
        if(shape < 1.0D)
        {
            double x;
            double u2;
            do
            {
                double bGS;
                double p;
                do
                {
                    double u = random.nextDouble();
                    bGS = 1.0D + shape / 2.7182818284590451D;
                    p = bGS * u;
                    if(p > 1.0D)
                        break;
                    x = FastMath.pow(p, 1.0D / shape);
                    u2 = random.nextDouble();
                    if(u2 <= FastMath.exp(-x))
                        return scale * x;
                } while(true);
                x = -1D * FastMath.log((bGS - p) / shape);
                u2 = random.nextDouble();
            } while(u2 > FastMath.pow(x, shape - 1.0D));
            return scale * x;
        } else
        {
            double d = shape - 0.33333333333333331D;
            double c = 1.0D / (3D * FastMath.sqrt(d));
            double v;
            double x2;
            double u;
            do
            {
                double x;
                do
                {
                    x = random.nextGaussian();
                    v = (1.0D + c * x) * (1.0D + c * x) * (1.0D + c * x);
                } while(v <= 0.0D);
                x2 = x * x;
                u = random.nextDouble();
                if(u < 1.0D - 0.033099999999999997D * x2 * x2)
                    return scale * d * v;
            } while(FastMath.log(u) >= 0.5D * x2 + d * ((1.0D - v) + FastMath.log(v)));
            return scale * d * v;
        }
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x13303ccL;
    private final double shape;
    private final double scale;
    private final double shiftedShape;
    private final double densityPrefactor1;
    private final double logDensityPrefactor1;
    private final double densityPrefactor2;
    private final double logDensityPrefactor2;
    private final double minY;
    private final double maxLogY;
    private final double solverAbsoluteAccuracy;
}
