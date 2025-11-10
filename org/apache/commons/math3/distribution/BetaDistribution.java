// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BetaDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Beta;
import org.apache.commons.math3.special.Gamma;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class BetaDistribution extends AbstractRealDistribution
{

    public BetaDistribution(double alpha, double beta)
    {
        this(alpha, beta, 1.0000000000000001E-009D);
    }

    public BetaDistribution(double alpha, double beta, double inverseCumAccuracy)
    {
        this(((RandomGenerator) (new Well19937c())), alpha, beta, inverseCumAccuracy);
    }

    public BetaDistribution(RandomGenerator rng, double alpha, double beta)
    {
        this(rng, alpha, beta, 1.0000000000000001E-009D);
    }

    public BetaDistribution(RandomGenerator rng, double alpha, double beta, double inverseCumAccuracy)
    {
        super(rng);
        this.alpha = alpha;
        this.beta = beta;
        z = (0.0D / 0.0D);
        solverAbsoluteAccuracy = inverseCumAccuracy;
    }

    public double getAlpha()
    {
        return alpha;
    }

    public double getBeta()
    {
        return beta;
    }

    private void recomputeZ()
    {
        if(Double.isNaN(z))
            z = (Gamma.logGamma(alpha) + Gamma.logGamma(beta)) - Gamma.logGamma(alpha + beta);
    }

    public double density(double x)
    {
        double logDensity = logDensity(x);
        return logDensity != (-1.0D / 0.0D) ? FastMath.exp(logDensity) : 0.0D;
    }

    public double logDensity(double x)
    {
        recomputeZ();
        if(x < 0.0D || x > 1.0D)
            return (-1.0D / 0.0D);
        if(x == 0.0D)
            if(alpha < 1.0D)
                throw new NumberIsTooSmallException(LocalizedFormats.CANNOT_COMPUTE_BETA_DENSITY_AT_0_FOR_SOME_ALPHA, Double.valueOf(alpha), Integer.valueOf(1), false);
            else
                return (-1.0D / 0.0D);
        if(x == 1.0D)
        {
            if(beta < 1.0D)
                throw new NumberIsTooSmallException(LocalizedFormats.CANNOT_COMPUTE_BETA_DENSITY_AT_1_FOR_SOME_BETA, Double.valueOf(beta), Integer.valueOf(1), false);
            else
                return (-1.0D / 0.0D);
        } else
        {
            double logX = FastMath.log(x);
            double log1mX = FastMath.log1p(-x);
            return ((alpha - 1.0D) * logX + (beta - 1.0D) * log1mX) - z;
        }
    }

    public double cumulativeProbability(double x)
    {
        if(x <= 0.0D)
            return 0.0D;
        if(x >= 1.0D)
            return 1.0D;
        else
            return Beta.regularizedBeta(x, alpha, beta);
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        double a = getAlpha();
        return a / (a + getBeta());
    }

    public double getNumericalVariance()
    {
        double a = getAlpha();
        double b = getBeta();
        double alphabetasum = a + b;
        return (a * b) / (alphabetasum * alphabetasum * (alphabetasum + 1.0D));
    }

    public double getSupportLowerBound()
    {
        return 0.0D;
    }

    public double getSupportUpperBound()
    {
        return 1.0D;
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
    private static final long serialVersionUID = 0xef0ab46a7e0b1d5cL;
    private final double alpha;
    private final double beta;
    private double z;
    private final double solverAbsoluteAccuracy;
}
