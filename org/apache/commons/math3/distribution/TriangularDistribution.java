// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TriangularDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class TriangularDistribution extends AbstractRealDistribution
{

    public TriangularDistribution(double a, double c, double b)
        throws NumberIsTooLargeException, NumberIsTooSmallException
    {
        this(((RandomGenerator) (new Well19937c())), a, c, b);
    }

    public TriangularDistribution(RandomGenerator rng, double a, double c, double b)
        throws NumberIsTooLargeException, NumberIsTooSmallException
    {
        super(rng);
        if(a >= b)
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, Double.valueOf(a), Double.valueOf(b), false);
        if(c < a)
            throw new NumberIsTooSmallException(LocalizedFormats.NUMBER_TOO_SMALL, Double.valueOf(c), Double.valueOf(a), true);
        if(c > b)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.NUMBER_TOO_LARGE, Double.valueOf(c), Double.valueOf(b), true);
        } else
        {
            this.a = a;
            this.c = c;
            this.b = b;
            solverAbsoluteAccuracy = FastMath.max(FastMath.ulp(a), FastMath.ulp(b));
            return;
        }
    }

    public double getMode()
    {
        return c;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double density(double x)
    {
        if(x < a)
            return 0.0D;
        if(a <= x && x < c)
        {
            double divident = 2D * (x - a);
            double divisor = (b - a) * (c - a);
            return divident / divisor;
        }
        if(x == c)
            return 2D / (b - a);
        if(c < x && x <= b)
        {
            double divident = 2D * (b - x);
            double divisor = (b - a) * (b - c);
            return divident / divisor;
        } else
        {
            return 0.0D;
        }
    }

    public double cumulativeProbability(double x)
    {
        if(x < a)
            return 0.0D;
        if(a <= x && x < c)
        {
            double divident = (x - a) * (x - a);
            double divisor = (b - a) * (c - a);
            return divident / divisor;
        }
        if(x == c)
            return (c - a) / (b - a);
        if(c < x && x <= b)
        {
            double divident = (b - x) * (b - x);
            double divisor = (b - a) * (b - c);
            return 1.0D - divident / divisor;
        } else
        {
            return 1.0D;
        }
    }

    public double getNumericalMean()
    {
        return (a + b + c) / 3D;
    }

    public double getNumericalVariance()
    {
        return ((a * a + b * b + c * c) - a * b - a * c - b * c) / 18D;
    }

    public double getSupportLowerBound()
    {
        return a;
    }

    public double getSupportUpperBound()
    {
        return b;
    }

    public boolean isSupportLowerBoundInclusive()
    {
        return true;
    }

    public boolean isSupportUpperBoundInclusive()
    {
        return true;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        if(p == 0.0D)
            return a;
        if(p == 1.0D)
            return b;
        if(p < (c - a) / (b - a))
            return a + FastMath.sqrt(p * (b - a) * (c - a));
        else
            return b - FastMath.sqrt((1.0D - p) * (b - a) * (b - c));
    }

    private static final long serialVersionUID = 0x1330230L;
    private final double a;
    private final double b;
    private final double c;
    private final double solverAbsoluteAccuracy;
}
