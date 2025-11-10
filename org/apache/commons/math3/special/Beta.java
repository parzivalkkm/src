// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Beta.java

package org.apache.commons.math3.special;

import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.util.ContinuedFraction;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.special:
//            Gamma

public class Beta
{

    private Beta()
    {
    }

    public static double regularizedBeta(double x, double a, double b)
    {
        return regularizedBeta(x, a, b, 1E-014D, 0x7fffffff);
    }

    public static double regularizedBeta(double x, double a, double b, double epsilon)
    {
        return regularizedBeta(x, a, b, epsilon, 0x7fffffff);
    }

    public static double regularizedBeta(double x, double a, double b, int maxIterations)
    {
        return regularizedBeta(x, a, b, 1E-014D, maxIterations);
    }

    public static double regularizedBeta(double x, double a, double b, double epsilon, 
            int maxIterations)
    {
        double ret;
        if(Double.isNaN(x) || Double.isNaN(a) || Double.isNaN(b) || x < 0.0D || x > 1.0D || a <= 0.0D || b <= 0.0D)
            ret = (0.0D / 0.0D);
        else
        if(x > (a + 1.0D) / (2D + b + a) && 1.0D - x <= (b + 1.0D) / (2D + b + a))
        {
            ret = 1.0D - regularizedBeta(1.0D - x, b, a, epsilon, maxIterations);
        } else
        {
            ContinuedFraction fraction = new ContinuedFraction(b, a) {

                protected double getB(int n, double x)
                {
                    double ret;
                    if(n % 2 == 0)
                    {
                        double m = (double)n / 2D;
                        ret = (m * (b - m) * x) / (((a + 2D * m) - 1.0D) * (a + 2D * m));
                    } else
                    {
                        double m = ((double)n - 1.0D) / 2D;
                        ret = -((a + m) * (a + b + m) * x) / ((a + 2D * m) * (a + 2D * m + 1.0D));
                    }
                    return ret;
                }

                protected double getA(int n, double x)
                {
                    return 1.0D;
                }

                final double val$b;
                final double val$a;

            
            {
                b = d;
                a = d1;
                super();
            }
            }
;
            ret = (FastMath.exp((a * FastMath.log(x) + b * FastMath.log1p(-x)) - FastMath.log(a) - logBeta(a, b)) * 1.0D) / fraction.evaluate(x, epsilon, maxIterations);
        }
        return ret;
    }

    /**
     * @deprecated Method logBeta is deprecated
     */

    public static double logBeta(double a, double b, double epsilon, int maxIterations)
    {
        return logBeta(a, b);
    }

    private static double logGammaSum(double a, double b)
        throws OutOfRangeException
    {
        if(a < 1.0D || a > 2D)
            throw new OutOfRangeException(Double.valueOf(a), Double.valueOf(1.0D), Double.valueOf(2D));
        if(b < 1.0D || b > 2D)
            throw new OutOfRangeException(Double.valueOf(b), Double.valueOf(1.0D), Double.valueOf(2D));
        double x = (a - 1.0D) + (b - 1.0D);
        if(x <= 0.5D)
            return Gamma.logGamma1p(1.0D + x);
        if(x <= 1.5D)
            return Gamma.logGamma1p(x) + FastMath.log1p(x);
        else
            return Gamma.logGamma1p(x - 1.0D) + FastMath.log(x * (1.0D + x));
    }

    private static double logGammaMinusLogGammaSum(double a, double b)
        throws NumberIsTooSmallException
    {
        if(a < 0.0D)
            throw new NumberIsTooSmallException(Double.valueOf(a), Double.valueOf(0.0D), true);
        if(b < 10D)
            throw new NumberIsTooSmallException(Double.valueOf(b), Double.valueOf(10D), true);
        double d;
        double w;
        if(a <= b)
        {
            d = b + (a - 0.5D);
            w = deltaMinusDeltaSum(a, b);
        } else
        {
            d = a + (b - 0.5D);
            w = deltaMinusDeltaSum(b, a);
        }
        double u = d * FastMath.log1p(a / b);
        double v = a * (FastMath.log(b) - 1.0D);
        return u > v ? w - v - u : w - u - v;
    }

    private static double deltaMinusDeltaSum(double a, double b)
        throws OutOfRangeException, NumberIsTooSmallException
    {
        if(a < 0.0D || a > b)
            throw new OutOfRangeException(Double.valueOf(a), Integer.valueOf(0), Double.valueOf(b));
        if(b < 10D)
            throw new NumberIsTooSmallException(Double.valueOf(b), Integer.valueOf(10), true);
        double h = a / b;
        double p = h / (1.0D + h);
        double q = 1.0D / (1.0D + h);
        double q2 = q * q;
        double s[] = new double[DELTA.length];
        s[0] = 1.0D;
        for(int i = 1; i < s.length; i++)
            s[i] = 1.0D + (q + q2 * s[i - 1]);

        double sqrtT = 10D / b;
        double t = sqrtT * sqrtT;
        double w = DELTA[DELTA.length - 1] * s[s.length - 1];
        for(int i = DELTA.length - 2; i >= 0; i--)
            w = t * w + DELTA[i] * s[i];

        return (w * p) / b;
    }

    private static double sumDeltaMinusDeltaSum(double p, double q)
    {
        if(p < 10D)
            throw new NumberIsTooSmallException(Double.valueOf(p), Double.valueOf(10D), true);
        if(q < 10D)
            throw new NumberIsTooSmallException(Double.valueOf(q), Double.valueOf(10D), true);
        double a = FastMath.min(p, q);
        double b = FastMath.max(p, q);
        double sqrtT = 10D / a;
        double t = sqrtT * sqrtT;
        double z = DELTA[DELTA.length - 1];
        for(int i = DELTA.length - 2; i >= 0; i--)
            z = t * z + DELTA[i];

        return z / a + deltaMinusDeltaSum(a, b);
    }

    public static double logBeta(double p, double q)
    {
        if(Double.isNaN(p) || Double.isNaN(q) || p <= 0.0D || q <= 0.0D)
            return (0.0D / 0.0D);
        double a = FastMath.min(p, q);
        double b = FastMath.max(p, q);
        if(a >= 10D)
        {
            double w = sumDeltaMinusDeltaSum(a, b);
            double h = a / b;
            double c = h / (1.0D + h);
            double u = -(a - 0.5D) * FastMath.log(c);
            double v = b * FastMath.log1p(h);
            if(u <= v)
                return (-0.5D * FastMath.log(b) + 0.91893853320467267D + w) - u - v;
            else
                return (-0.5D * FastMath.log(b) + 0.91893853320467267D + w) - v - u;
        }
        if(a > 2D)
        {
            if(b > 1000D)
            {
                int n = (int)FastMath.floor(a - 1.0D);
                double prod = 1.0D;
                double ared = a;
                for(int i = 0; i < n; i++)
                {
                    ared--;
                    prod *= ared / (1.0D + ared / b);
                }

                return (FastMath.log(prod) - (double)n * FastMath.log(b)) + (Gamma.logGamma(ared) + logGammaMinusLogGammaSum(ared, b));
            }
            double prod1 = 1.0D;
            double ared;
            for(ared = a; ared > 2D;)
            {
                ared--;
                double h = ared / b;
                prod1 *= h / (1.0D + h);
            }

            if(b < 10D)
            {
                double prod2 = 1.0D;
                double bred;
                for(bred = b; bred > 2D;)
                {
                    bred--;
                    prod2 *= bred / (ared + bred);
                }

                return FastMath.log(prod1) + FastMath.log(prod2) + (Gamma.logGamma(ared) + (Gamma.logGamma(bred) - logGammaSum(ared, bred)));
            } else
            {
                return FastMath.log(prod1) + Gamma.logGamma(ared) + logGammaMinusLogGammaSum(ared, b);
            }
        }
        if(a >= 1.0D)
            if(b > 2D)
            {
                if(b < 10D)
                {
                    double prod = 1.0D;
                    double bred;
                    for(bred = b; bred > 2D;)
                    {
                        bred--;
                        prod *= bred / (a + bred);
                    }

                    return FastMath.log(prod) + (Gamma.logGamma(a) + (Gamma.logGamma(bred) - logGammaSum(a, bred)));
                } else
                {
                    return Gamma.logGamma(a) + logGammaMinusLogGammaSum(a, b);
                }
            } else
            {
                return (Gamma.logGamma(a) + Gamma.logGamma(b)) - logGammaSum(a, b);
            }
        if(b >= 10D)
            return Gamma.logGamma(a) + logGammaMinusLogGammaSum(a, b);
        else
            return FastMath.log((Gamma.gamma(a) * Gamma.gamma(b)) / Gamma.gamma(a + b));
    }

    private static final double DEFAULT_EPSILON = 1E-014D;
    private static final double HALF_LOG_TWO_PI = 0.91893853320467267D;
    private static final double DELTA[] = {
        0.083333333333333329D, -2.7777777777777779E-005D, 7.9365079365079371E-008D, -5.9523809523809525E-010D, 8.417508417508329E-012D, -1.9175269175185461E-013D, 6.4102564051032548E-015D, -2.9550651412533822E-016D, 1.7964371635940225E-017D, -1.3922896466162779E-018D, 
        1.338028550140209E-019D, -1.5424600986796609E-020D, 1.9770199298095743E-021D, -2.3406566479399704E-022D, 1.7134801496639859E-023D
    };

}
