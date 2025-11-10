// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Beta.java

package org.apache.commons.math.special;

import org.apache.commons.math.MathException;
import org.apache.commons.math.util.ContinuedFraction;

// Referenced classes of package org.apache.commons.math.special:
//            Gamma

public class Beta
{

    private Beta()
    {
    }

    public static double regularizedBeta(double x, double a, double b)
        throws MathException
    {
        return regularizedBeta(x, a, b, 1E-014D, 0x7fffffff);
    }

    public static double regularizedBeta(double x, double a, double b, double epsilon)
        throws MathException
    {
        return regularizedBeta(x, a, b, epsilon, 0x7fffffff);
    }

    public static double regularizedBeta(double x, double a, double b, int maxIterations)
        throws MathException
    {
        return regularizedBeta(x, a, b, 1E-014D, maxIterations);
    }

    public static double regularizedBeta(double x, double a, double b, double epsilon, 
            int maxIterations)
        throws MathException
    {
        double ret;
        if(Double.isNaN(x) || Double.isNaN(a) || Double.isNaN(b) || x < 0.0D || x > 1.0D || a <= 0.0D || b <= 0.0D)
            ret = (0.0D / 0.0D);
        else
        if(x > (a + 1.0D) / (a + b + 2D))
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
            ret = (Math.exp((a * Math.log(x) + b * Math.log(1.0D - x)) - Math.log(a) - logBeta(a, b, epsilon, maxIterations)) * 1.0D) / fraction.evaluate(x, epsilon, maxIterations);
        }
        return ret;
    }

    public static double logBeta(double a, double b)
    {
        return logBeta(a, b, 1E-014D, 0x7fffffff);
    }

    public static double logBeta(double a, double b, double epsilon, int maxIterations)
    {
        double ret;
        if(Double.isNaN(a) || Double.isNaN(b) || a <= 0.0D || b <= 0.0D)
            ret = (0.0D / 0.0D);
        else
            ret = (Gamma.logGamma(a) + Gamma.logGamma(b)) - Gamma.logGamma(a + b);
        return ret;
    }

    private static final double DEFAULT_EPSILON = 1E-014D;
}
