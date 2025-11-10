// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Gamma.java

package org.apache.commons.math.special;

import org.apache.commons.math.MathException;
import org.apache.commons.math.MaxIterationsExceededException;
import org.apache.commons.math.util.ContinuedFraction;

public class Gamma
{

    private Gamma()
    {
    }

    public static double logGamma(double x)
    {
        double ret;
        if(Double.isNaN(x) || x <= 0.0D)
        {
            ret = (0.0D / 0.0D);
        } else
        {
            double g = 4.7421875D;
            double sum = 0.0D;
            for(int i = LANCZOS.length - 1; i > 0; i--)
                sum += LANCZOS[i] / (x + (double)i);

            sum += LANCZOS[0];
            double tmp = x + g + 0.5D;
            ret = ((x + 0.5D) * Math.log(tmp) - tmp) + HALF_LOG_2_PI + Math.log(sum / x);
        }
        return ret;
    }

    public static double regularizedGammaP(double a, double x)
        throws MathException
    {
        return regularizedGammaP(a, x, 1E-014D, 0x7fffffff);
    }

    public static double regularizedGammaP(double a, double x, double epsilon, int maxIterations)
        throws MathException
    {
        double ret;
        if(Double.isNaN(a) || Double.isNaN(x) || a <= 0.0D || x < 0.0D)
            ret = (0.0D / 0.0D);
        else
        if(x == 0.0D)
            ret = 0.0D;
        else
        if(x >= a + 1.0D)
        {
            ret = 1.0D - regularizedGammaQ(a, x, epsilon, maxIterations);
        } else
        {
            double n = 0.0D;
            double an = 1.0D / a;
            double sum;
            for(sum = an; Math.abs(an / sum) > epsilon && n < (double)maxIterations && sum < (1.0D / 0.0D); sum += an)
            {
                n++;
                an *= x / (a + n);
            }

            if(n >= (double)maxIterations)
                throw new MaxIterationsExceededException(maxIterations);
            if(Double.isInfinite(sum))
                ret = 1.0D;
            else
                ret = Math.exp((-x + a * Math.log(x)) - logGamma(a)) * sum;
        }
        return ret;
    }

    public static double regularizedGammaQ(double a, double x)
        throws MathException
    {
        return regularizedGammaQ(a, x, 1E-014D, 0x7fffffff);
    }

    public static double regularizedGammaQ(double a, double x, double epsilon, int maxIterations)
        throws MathException
    {
        double ret;
        if(Double.isNaN(a) || Double.isNaN(x) || a <= 0.0D || x < 0.0D)
            ret = (0.0D / 0.0D);
        else
        if(x == 0.0D)
            ret = 1.0D;
        else
        if(x < a + 1.0D)
        {
            ret = 1.0D - regularizedGammaP(a, x, epsilon, maxIterations);
        } else
        {
            ContinuedFraction cf = new ContinuedFraction(a) {

                protected double getA(int n, double x)
                {
                    return ((2D * (double)n + 1.0D) - a) + x;
                }

                protected double getB(int n, double x)
                {
                    return (double)n * (a - (double)n);
                }

                final double val$a;

            
            {
                a = d;
                super();
            }
            }
;
            ret = 1.0D / cf.evaluate(x, epsilon, maxIterations);
            ret = Math.exp((-x + a * Math.log(x)) - logGamma(a)) * ret;
        }
        return ret;
    }

    public static double digamma(double x)
    {
        if(x > 0.0D && x <= 1.0000000000000001E-005D)
            return -0.57721566490153287D - 1.0D / x;
        if(x >= 49D)
        {
            double inv = 1.0D / (x * x);
            return Math.log(x) - 0.5D / x - inv * (0.083333333333333329D + inv * (0.0083333333333333332D - inv / 252D));
        } else
        {
            return digamma(x + 1.0D) - 1.0D / x;
        }
    }

    public static double trigamma(double x)
    {
        if(x > 0.0D && x <= 1.0000000000000001E-005D)
            return 1.0D / (x * x);
        if(x >= 49D)
        {
            double inv = 1.0D / (x * x);
            return 1.0D / x + inv / 2D + (inv / x) * (0.16666666666666666D - inv * (0.033333333333333333D + inv / 42D));
        } else
        {
            return trigamma(x + 1.0D) + 1.0D / (x * x);
        }
    }

    public static final double GAMMA = 0.57721566490153287D;
    private static final double DEFAULT_EPSILON = 1E-014D;
    private static final double LANCZOS[] = {
        0.99999999999999711D, 57.156235665862923D, -59.597960355475493D, 14.136097974741746D, -0.49191381609762019D, 3.3994649984811891E-005D, 4.6523628927048578E-005D, -9.8374475304879565E-005D, 0.00015808870322491249D, -0.00021026444172410488D, 
        0.00021743961811521265D, -0.00016431810653676389D, 8.441822398385275E-005D, -2.6190838401581408E-005D, 3.6899182659531625E-006D
    };
    private static final double HALF_LOG_2_PI = 0.5D * Math.log(6.2831853071795862D);
    private static final double C_LIMIT = 49D;
    private static final double S_LIMIT = 1.0000000000000001E-005D;

}
