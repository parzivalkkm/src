// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PoissonDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Gamma;
import org.apache.commons.math3.util.CombinatoricsUtils;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractIntegerDistribution, NormalDistribution, ExponentialDistribution, SaddlePointExpansion

public class PoissonDistribution extends AbstractIntegerDistribution
{

    public PoissonDistribution(double p)
        throws NotStrictlyPositiveException
    {
        this(p, 9.9999999999999998E-013D, 0x989680);
    }

    public PoissonDistribution(double p, double epsilon, int maxIterations)
        throws NotStrictlyPositiveException
    {
        this(((RandomGenerator) (new Well19937c())), p, epsilon, maxIterations);
    }

    public PoissonDistribution(RandomGenerator rng, double p, double epsilon, int maxIterations)
        throws NotStrictlyPositiveException
    {
        super(rng);
        if(p <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.MEAN, Double.valueOf(p));
        } else
        {
            mean = p;
            this.epsilon = epsilon;
            this.maxIterations = maxIterations;
            normal = new NormalDistribution(rng, p, FastMath.sqrt(p), 1.0000000000000001E-009D);
            exponential = new ExponentialDistribution(rng, 1.0D, 1.0000000000000001E-009D);
            return;
        }
    }

    public PoissonDistribution(double p, double epsilon)
        throws NotStrictlyPositiveException
    {
        this(p, epsilon, 0x989680);
    }

    public PoissonDistribution(double p, int maxIterations)
    {
        this(p, 9.9999999999999998E-013D, maxIterations);
    }

    public double getMean()
    {
        return mean;
    }

    public double probability(int x)
    {
        double logProbability = logProbability(x);
        return logProbability != (-1.0D / 0.0D) ? FastMath.exp(logProbability) : 0.0D;
    }

    public double logProbability(int x)
    {
        double ret;
        if(x < 0 || x == 0x7fffffff)
            ret = (-1.0D / 0.0D);
        else
        if(x == 0)
            ret = -mean;
        else
            ret = -SaddlePointExpansion.getStirlingError(x) - SaddlePointExpansion.getDeviancePart(x, mean) - 0.5D * FastMath.log(6.2831853071795862D) - 0.5D * FastMath.log(x);
        return ret;
    }

    public double cumulativeProbability(int x)
    {
        if(x < 0)
            return 0.0D;
        if(x == 0x7fffffff)
            return 1.0D;
        else
            return Gamma.regularizedGammaQ((double)x + 1.0D, mean, epsilon, maxIterations);
    }

    public double normalApproximateProbability(int x)
    {
        return normal.cumulativeProbability((double)x + 0.5D);
    }

    public double getNumericalMean()
    {
        return getMean();
    }

    public double getNumericalVariance()
    {
        return getMean();
    }

    public int getSupportLowerBound()
    {
        return 0;
    }

    public int getSupportUpperBound()
    {
        return 0x7fffffff;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public int sample()
    {
        return (int)FastMath.min(nextPoisson(mean), 0x7fffffffL);
    }

    private long nextPoisson(double meanPoisson)
    {
        double pivot = 40D;
        if(meanPoisson < 40D)
        {
            double p = FastMath.exp(-meanPoisson);
            long n = 0L;
            double r = 1.0D;
            double rnd = 1.0D;
            while((double)n < 1000D * meanPoisson) 
            {
                rnd = random.nextDouble();
                r *= rnd;
                if(r >= p)
                    n++;
                else
                    return n;
            }
            return n;
        }
        double lambda = FastMath.floor(meanPoisson);
        double lambdaFractional = meanPoisson - lambda;
        double logLambda = FastMath.log(lambda);
        double logLambdaFactorial = CombinatoricsUtils.factorialLog((int)lambda);
        long y2 = lambdaFractional >= 4.9406564584124654E-324D ? nextPoisson(lambdaFractional) : 0L;
        double delta = FastMath.sqrt(lambda * FastMath.log((32D * lambda) / 3.1415926535897931D + 1.0D));
        double halfDelta = delta / 2D;
        double twolpd = 2D * lambda + delta;
        double a1 = FastMath.sqrt(3.1415926535897931D * twolpd) * FastMath.exp(1.0D / (8D * lambda));
        double a2 = (twolpd / delta) * FastMath.exp((-delta * (1.0D + delta)) / twolpd);
        double aSum = a1 + a2 + 1.0D;
        double p1 = a1 / aSum;
        double p2 = a2 / aSum;
        double c1 = 1.0D / (8D * lambda);
        double x = 0.0D;
        double y = 0.0D;
        double v = 0.0D;
        int a = 0;
        double t = 0.0D;
        double qr = 0.0D;
        double qa = 0.0D;
        do
        {
            double u = random.nextDouble();
            if(u <= p1)
            {
                double n = random.nextGaussian();
                x = n * FastMath.sqrt(lambda + halfDelta) - 0.5D;
                if(x > delta || x < -lambda)
                    continue;
                y = x >= 0.0D ? FastMath.ceil(x) : FastMath.floor(x);
                double e = exponential.sample();
                v = (-e - (n * n) / 2D) + c1;
            } else
            {
                if(u > p1 + p2)
                {
                    y = lambda;
                    break;
                }
                x = delta + (twolpd / delta) * exponential.sample();
                y = FastMath.ceil(x);
                v = -exponential.sample() - (delta * (x + 1.0D)) / twolpd;
            }
            a = x >= 0.0D ? 0 : 1;
            t = (y * (y + 1.0D)) / (2D * lambda);
            if(v < -t && a == 0)
            {
                y = lambda + y;
                break;
            }
            qr = t * ((2D * y + 1.0D) / (6D * lambda) - 1.0D);
            qa = qr - (t * t) / (3D * (lambda + (double)a * (y + 1.0D)));
            if(v < qa)
            {
                y = lambda + y;
                break;
            }
            if(v > qr || v >= (y * logLambda - CombinatoricsUtils.factorialLog((int)(y + lambda))) + logLambdaFactorial)
                continue;
            y = lambda + y;
            break;
        } while(true);
        return y2 + (long)y;
    }

    public static final int DEFAULT_MAX_ITERATIONS = 0x989680;
    public static final double DEFAULT_EPSILON = 9.9999999999999998E-013D;
    private static final long serialVersionUID = 0xd182a3c189e6fa73L;
    private final NormalDistribution normal;
    private final ExponentialDistribution exponential;
    private final double mean;
    private final int maxIterations;
    private final double epsilon;
}
