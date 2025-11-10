// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Gamma.java

package org.apache.commons.math3.special;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.ContinuedFraction;
import org.apache.commons.math3.util.FastMath;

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
            if(x < 0.5D)
                return logGamma1p(x) - FastMath.log(x);
            if(x <= 2.5D)
                return logGamma1p(x - 0.5D - 0.5D);
            if(x <= 8D)
            {
                int n = (int)FastMath.floor(x - 1.5D);
                double prod = 1.0D;
                for(int i = 1; i <= n; i++)
                    prod *= x - (double)i;

                return logGamma1p(x - (double)(n + 1)) + FastMath.log(prod);
            }
            double sum = lanczos(x);
            double tmp = x + 4.7421875D + 0.5D;
            ret = ((x + 0.5D) * FastMath.log(tmp) - tmp) + HALF_LOG_2_PI + FastMath.log(sum / x);
        }
        return ret;
    }

    public static double regularizedGammaP(double a, double x)
    {
        return regularizedGammaP(a, x, 1E-014D, 0x7fffffff);
    }

    public static double regularizedGammaP(double a, double x, double epsilon, int maxIterations)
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
            for(sum = an; FastMath.abs(an / sum) > epsilon && n < (double)maxIterations && sum < (1.0D / 0.0D); sum += an)
            {
                n++;
                an *= x / (a + n);
            }

            if(n >= (double)maxIterations)
                throw new MaxCountExceededException(Integer.valueOf(maxIterations));
            if(Double.isInfinite(sum))
                ret = 1.0D;
            else
                ret = FastMath.exp((-x + a * FastMath.log(x)) - logGamma(a)) * sum;
        }
        return ret;
    }

    public static double regularizedGammaQ(double a, double x)
    {
        return regularizedGammaQ(a, x, 1E-014D, 0x7fffffff);
    }

    public static double regularizedGammaQ(double a, double x, double epsilon, int maxIterations)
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
            ret = FastMath.exp((-x + a * FastMath.log(x)) - logGamma(a)) * ret;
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
            return FastMath.log(x) - 0.5D / x - inv * (0.083333333333333329D + inv * (0.0083333333333333332D - inv / 252D));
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

    public static double lanczos(double x)
    {
        double sum = 0.0D;
        for(int i = LANCZOS.length - 1; i > 0; i--)
            sum += LANCZOS[i] / (x + (double)i);

        return sum + LANCZOS[0];
    }

    public static double invGamma1pm1(double x)
    {
        if(x < -0.5D)
            throw new NumberIsTooSmallException(Double.valueOf(x), Double.valueOf(-0.5D), true);
        if(x > 1.5D)
            throw new NumberIsTooLargeException(Double.valueOf(x), Double.valueOf(1.5D), true);
        double t = x > 0.5D ? x - 0.5D - 0.5D : x;
        double ret;
        if(t < 0.0D)
        {
            double a = 6.1160951044814161E-009D + t * 6.2473083011646549E-009D;
            double b = 1.9575583661463974E-010D;
            b = -6.0776189572282523E-008D + t * b;
            b = 9.9264184067277368E-007D + t * b;
            b = -6.4304548177935305E-006D + t * b;
            b = -8.5141943244031486E-006D + t * b;
            b = 0.00049394497938244685D + t * b;
            b = 0.026620534842894922D + t * b;
            b = 0.20361041406680699D + t * b;
            b = 1.0D + t * b;
            double c = -2.0563384169776071E-007D + t * (a / b);
            c = 1.1330272319816959E-006D + t * c;
            c = -1.2504934821426706E-006D + t * c;
            c = -2.0134854780788239E-005D + t * c;
            c = 0.0001280502823881162D + t * c;
            c = -0.00021524167411495098D + t * c;
            c = -0.0011651675918590652D + t * c;
            c = 0.0072189432466630999D + t * c;
            c = -0.009621971527876973D + t * c;
            c = -0.042197734555544333D + t * c;
            c = 0.16653861138229148D + t * c;
            c = -0.042002635034095237D + t * c;
            c = -0.6558780715202539D + t * c;
            c = -0.42278433509846713D + t * c;
            if(x > 0.5D)
                ret = (t * c) / x;
            else
                ret = x * (c + 0.5D + 0.5D);
        } else
        {
            double p = 4.3435299374085941E-015D;
            p = -1.2494415722763663E-013D + t * p;
            p = 1.5728330277104463E-012D + t * p;
            p = 4.6868433229488481E-011D + t * p;
            p = 6.8201616684961707E-010D + t * p;
            p = 6.8716741130671986E-009D + t * p;
            p = 6.1160951044814161E-009D + t * p;
            double q = 0.00026923694661863613D;
            q = 0.0049568300938258869D + t * q;
            q = 0.054642130860422966D + t * q;
            q = 0.30569610783652212D + t * q;
            q = 1.0D + t * q;
            double c = -2.0563384169776071E-007D + (p / q) * t;
            c = 1.1330272319816959E-006D + t * c;
            c = -1.2504934821426706E-006D + t * c;
            c = -2.0134854780788239E-005D + t * c;
            c = 0.0001280502823881162D + t * c;
            c = -0.00021524167411495098D + t * c;
            c = -0.0011651675918590652D + t * c;
            c = 0.0072189432466630999D + t * c;
            c = -0.009621971527876973D + t * c;
            c = -0.042197734555544333D + t * c;
            c = 0.16653861138229148D + t * c;
            c = -0.042002635034095237D + t * c;
            c = -0.6558780715202539D + t * c;
            c = 0.57721566490153287D + t * c;
            if(x > 0.5D)
                ret = (t / x) * (c - 0.5D - 0.5D);
            else
                ret = x * c;
        }
        return ret;
    }

    public static double logGamma1p(double x)
        throws NumberIsTooSmallException, NumberIsTooLargeException
    {
        if(x < -0.5D)
            throw new NumberIsTooSmallException(Double.valueOf(x), Double.valueOf(-0.5D), true);
        if(x > 1.5D)
            throw new NumberIsTooLargeException(Double.valueOf(x), Double.valueOf(1.5D), true);
        else
            return -FastMath.log1p(invGamma1pm1(x));
    }

    public static double gamma(double x)
    {
        if(x == FastMath.rint(x) && x <= 0.0D)
            return (0.0D / 0.0D);
        double absX = FastMath.abs(x);
        double ret;
        if(absX <= 20D)
        {
            if(x >= 1.0D)
            {
                double prod = 1.0D;
                double t;
                for(t = x; t > 2.5D;)
                {
                    t--;
                    prod *= t;
                }

                ret = prod / (1.0D + invGamma1pm1(t - 1.0D));
            } else
            {
                double prod = x;
                double t;
                for(t = x; t < -0.5D;)
                {
                    t++;
                    prod *= t;
                }

                ret = 1.0D / (prod * (1.0D + invGamma1pm1(t)));
            }
        } else
        {
            double y = absX + 4.7421875D + 0.5D;
            double gammaAbs = (2.5066282746310007D / x) * FastMath.pow(y, absX + 0.5D) * FastMath.exp(-y) * lanczos(absX);
            if(x > 0.0D)
                ret = gammaAbs;
            else
                ret = -3.1415926535897931D / (x * FastMath.sin(3.1415926535897931D * x) * gammaAbs);
        }
        return ret;
    }

    public static final double GAMMA = 0.57721566490153287D;
    public static final double LANCZOS_G = 4.7421875D;
    private static final double DEFAULT_EPSILON = 1E-014D;
    private static final double LANCZOS[] = {
        0.99999999999999711D, 57.156235665862923D, -59.597960355475493D, 14.136097974741746D, -0.49191381609762019D, 3.3994649984811891E-005D, 4.6523628927048578E-005D, -9.8374475304879565E-005D, 0.00015808870322491249D, -0.00021026444172410488D, 
        0.00021743961811521265D, -0.00016431810653676389D, 8.441822398385275E-005D, -2.6190838401581408E-005D, 3.6899182659531625E-006D
    };
    private static final double HALF_LOG_2_PI = 0.5D * FastMath.log(6.2831853071795862D);
    private static final double SQRT_TWO_PI = 2.5066282746310007D;
    private static final double C_LIMIT = 49D;
    private static final double S_LIMIT = 1.0000000000000001E-005D;
    private static final double INV_GAMMA1P_M1_A0 = 6.1160951044814161E-009D;
    private static final double INV_GAMMA1P_M1_A1 = 6.2473083011646549E-009D;
    private static final double INV_GAMMA1P_M1_B1 = 0.20361041406680699D;
    private static final double INV_GAMMA1P_M1_B2 = 0.026620534842894922D;
    private static final double INV_GAMMA1P_M1_B3 = 0.00049394497938244685D;
    private static final double INV_GAMMA1P_M1_B4 = -8.5141943244031486E-006D;
    private static final double INV_GAMMA1P_M1_B5 = -6.4304548177935305E-006D;
    private static final double INV_GAMMA1P_M1_B6 = 9.9264184067277368E-007D;
    private static final double INV_GAMMA1P_M1_B7 = -6.0776189572282523E-008D;
    private static final double INV_GAMMA1P_M1_B8 = 1.9575583661463974E-010D;
    private static final double INV_GAMMA1P_M1_P0 = 6.1160951044814161E-009D;
    private static final double INV_GAMMA1P_M1_P1 = 6.8716741130671986E-009D;
    private static final double INV_GAMMA1P_M1_P2 = 6.8201616684961707E-010D;
    private static final double INV_GAMMA1P_M1_P3 = 4.6868433229488481E-011D;
    private static final double INV_GAMMA1P_M1_P4 = 1.5728330277104463E-012D;
    private static final double INV_GAMMA1P_M1_P5 = -1.2494415722763663E-013D;
    private static final double INV_GAMMA1P_M1_P6 = 4.3435299374085941E-015D;
    private static final double INV_GAMMA1P_M1_Q1 = 0.30569610783652212D;
    private static final double INV_GAMMA1P_M1_Q2 = 0.054642130860422966D;
    private static final double INV_GAMMA1P_M1_Q3 = 0.0049568300938258869D;
    private static final double INV_GAMMA1P_M1_Q4 = 0.00026923694661863613D;
    private static final double INV_GAMMA1P_M1_C = -0.42278433509846713D;
    private static final double INV_GAMMA1P_M1_C0 = 0.57721566490153287D;
    private static final double INV_GAMMA1P_M1_C1 = -0.6558780715202539D;
    private static final double INV_GAMMA1P_M1_C2 = -0.042002635034095237D;
    private static final double INV_GAMMA1P_M1_C3 = 0.16653861138229148D;
    private static final double INV_GAMMA1P_M1_C4 = -0.042197734555544333D;
    private static final double INV_GAMMA1P_M1_C5 = -0.009621971527876973D;
    private static final double INV_GAMMA1P_M1_C6 = 0.0072189432466630999D;
    private static final double INV_GAMMA1P_M1_C7 = -0.0011651675918590652D;
    private static final double INV_GAMMA1P_M1_C8 = -0.00021524167411495098D;
    private static final double INV_GAMMA1P_M1_C9 = 0.0001280502823881162D;
    private static final double INV_GAMMA1P_M1_C10 = -2.0134854780788239E-005D;
    private static final double INV_GAMMA1P_M1_C11 = -1.2504934821426706E-006D;
    private static final double INV_GAMMA1P_M1_C12 = 1.1330272319816959E-006D;
    private static final double INV_GAMMA1P_M1_C13 = -2.0563384169776071E-007D;

}
