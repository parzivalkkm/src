// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChiSquaredDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution, GammaDistribution

public class ChiSquaredDistribution extends AbstractRealDistribution
{

    public ChiSquaredDistribution(double degreesOfFreedom)
    {
        this(degreesOfFreedom, 1.0000000000000001E-009D);
    }

    public ChiSquaredDistribution(double degreesOfFreedom, double inverseCumAccuracy)
    {
        this(((RandomGenerator) (new Well19937c())), degreesOfFreedom, inverseCumAccuracy);
    }

    public ChiSquaredDistribution(RandomGenerator rng, double degreesOfFreedom)
    {
        this(rng, degreesOfFreedom, 1.0000000000000001E-009D);
    }

    public ChiSquaredDistribution(RandomGenerator rng, double degreesOfFreedom, double inverseCumAccuracy)
    {
        super(rng);
        gamma = new GammaDistribution(degreesOfFreedom / 2D, 2D);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    public double getDegreesOfFreedom()
    {
        return gamma.getShape() * 2D;
    }

    public double density(double x)
    {
        return gamma.density(x);
    }

    public double logDensity(double x)
    {
        return gamma.logDensity(x);
    }

    public double cumulativeProbability(double x)
    {
        return gamma.cumulativeProbability(x);
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        return getDegreesOfFreedom();
    }

    public double getNumericalVariance()
    {
        return 2D * getDegreesOfFreedom();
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
    private static final long serialVersionUID = 0x8c1565c261d73e9aL;
    private final GammaDistribution gamma;
    private final double solverAbsoluteAccuracy;
}
