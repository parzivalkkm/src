// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NakagamiDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Gamma;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class NakagamiDistribution extends AbstractRealDistribution
{

    public NakagamiDistribution(double mu, double omega)
    {
        this(mu, omega, 1.0000000000000001E-009D);
    }

    public NakagamiDistribution(double mu, double omega, double inverseAbsoluteAccuracy)
    {
        this(((RandomGenerator) (new Well19937c())), mu, omega, inverseAbsoluteAccuracy);
    }

    public NakagamiDistribution(RandomGenerator rng, double mu, double omega, double inverseAbsoluteAccuracy)
    {
        super(rng);
        if(mu < 0.5D)
            throw new NumberIsTooSmallException(Double.valueOf(mu), Double.valueOf(0.5D), true);
        if(omega <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.NOT_POSITIVE_SCALE, Double.valueOf(omega));
        } else
        {
            this.mu = mu;
            this.omega = omega;
            this.inverseAbsoluteAccuracy = inverseAbsoluteAccuracy;
            return;
        }
    }

    public double getShape()
    {
        return mu;
    }

    public double getScale()
    {
        return omega;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return inverseAbsoluteAccuracy;
    }

    public double density(double x)
    {
        if(x <= 0.0D)
            return 0.0D;
        else
            return ((2D * FastMath.pow(mu, mu)) / (Gamma.gamma(mu) * FastMath.pow(omega, mu))) * FastMath.pow(x, 2D * mu - 1.0D) * FastMath.exp((-mu * x * x) / omega);
    }

    public double cumulativeProbability(double x)
    {
        return Gamma.regularizedGammaP(mu, (mu * x * x) / omega);
    }

    public double getNumericalMean()
    {
        return (Gamma.gamma(mu + 0.5D) / Gamma.gamma(mu)) * FastMath.sqrt(omega / mu);
    }

    public double getNumericalVariance()
    {
        double v = Gamma.gamma(mu + 0.5D) / Gamma.gamma(mu);
        return omega * (1.0D - (1.0D / mu) * v * v);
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
    private static final long serialVersionUID = 0x13353cbL;
    private final double mu;
    private final double omega;
    private final double inverseAbsoluteAccuracy;
}
