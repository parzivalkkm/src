// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastMath.java

package org.apache.commons.math3.util;

import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.util:
//            Precision, FastMathCalc, FastMathLiteralArrays

public class FastMath
{
    private static class CodyWaite
    {

        int getK()
        {
            return finalK;
        }

        double getRemA()
        {
            return finalRemA;
        }

        double getRemB()
        {
            return finalRemB;
        }

        private final int finalK;
        private final double finalRemA;
        private final double finalRemB;

        CodyWaite(double xa)
        {
            int k = (int)(xa * 0.63661977236758138D);
            do
            {
                double a = (double)(-k) * 1.5707962512969971D;
                double remA = xa + a;
                double remB = -(remA - xa - a);
                a = (double)(-k) * 7.5497899487686482E-008D;
                double b = remA;
                remA = a + b;
                remB += -(remA - b - a);
                a = (double)(-k) * 6.123233995736766E-017D;
                b = remA;
                remA = a + b;
                remB += -(remA - b - a);
                if(remA <= 0.0D)
                {
                    k--;
                } else
                {
                    finalK = k;
                    finalRemA = remA;
                    finalRemB = remB;
                    return;
                }
            } while(true);
        }
    }

    private static class lnMant
    {

        private static final double LN_MANT[][] = FastMathLiteralArrays.loadLnMant();



        private lnMant()
        {
        }
    }

    private static class ExpFracTable
    {

        private static final double EXP_FRAC_TABLE_A[] = FastMathLiteralArrays.loadExpFracA();
        private static final double EXP_FRAC_TABLE_B[] = FastMathLiteralArrays.loadExpFracB();




        private ExpFracTable()
        {
        }
    }

    private static class ExpIntTable
    {

        private static final double EXP_INT_TABLE_A[] = FastMathLiteralArrays.loadExpIntA();
        private static final double EXP_INT_TABLE_B[] = FastMathLiteralArrays.loadExpIntB();




        private ExpIntTable()
        {
        }
    }


    private FastMath()
    {
    }

    private static double doubleHighPart(double d)
    {
        if(d > -Precision.SAFE_MIN && d < Precision.SAFE_MIN)
        {
            return d;
        } else
        {
            long xl = Double.doubleToRawLongBits(d);
            xl &= 0xffffffffc0000000L;
            return Double.longBitsToDouble(xl);
        }
    }

    public static double sqrt(double a)
    {
        return Math.sqrt(a);
    }

    public static double cosh(double x)
    {
        if(x != x)
            return x;
        if(x > 20D)
            if(x >= LOG_MAX_VALUE)
            {
                double t = exp(0.5D * x);
                return 0.5D * t * t;
            } else
            {
                return 0.5D * exp(x);
            }
        if(x < -20D)
            if(x <= -LOG_MAX_VALUE)
            {
                double t = exp(-0.5D * x);
                return 0.5D * t * t;
            } else
            {
                return 0.5D * exp(-x);
            }
        double hiPrec[] = new double[2];
        if(x < 0.0D)
            x = -x;
        exp(x, 0.0D, hiPrec);
        double ya = hiPrec[0] + hiPrec[1];
        double yb = -(ya - hiPrec[0] - hiPrec[1]);
        double temp = ya * 1073741824D;
        double yaa = (ya + temp) - temp;
        double yab = ya - yaa;
        double recip = 1.0D / ya;
        temp = recip * 1073741824D;
        double recipa = (recip + temp) - temp;
        double recipb = recip - recipa;
        recipb += (1.0D - yaa * recipa - yaa * recipb - yab * recipa - yab * recipb) * recip;
        recipb += -yb * recip * recip;
        temp = ya + recipa;
        yb += -(temp - ya - recipa);
        ya = temp;
        temp = ya + recipb;
        yb += -(temp - ya - recipb);
        ya = temp;
        double result = ya + yb;
        result *= 0.5D;
        return result;
    }

    public static double sinh(double x)
    {
        boolean negate = false;
        if(x != x)
            return x;
        if(x > 20D)
            if(x >= LOG_MAX_VALUE)
            {
                double t = exp(0.5D * x);
                return 0.5D * t * t;
            } else
            {
                return 0.5D * exp(x);
            }
        if(x < -20D)
            if(x <= -LOG_MAX_VALUE)
            {
                double t = exp(-0.5D * x);
                return -0.5D * t * t;
            } else
            {
                return -0.5D * exp(-x);
            }
        if(x == 0.0D)
            return x;
        if(x < 0.0D)
        {
            x = -x;
            negate = true;
        }
        double result;
        if(x > 0.25D)
        {
            double hiPrec[] = new double[2];
            exp(x, 0.0D, hiPrec);
            double ya = hiPrec[0] + hiPrec[1];
            double yb = -(ya - hiPrec[0] - hiPrec[1]);
            double temp = ya * 1073741824D;
            double yaa = (ya + temp) - temp;
            double yab = ya - yaa;
            double recip = 1.0D / ya;
            temp = recip * 1073741824D;
            double recipa = (recip + temp) - temp;
            double recipb = recip - recipa;
            recipb += (1.0D - yaa * recipa - yaa * recipb - yab * recipa - yab * recipb) * recip;
            recipb += -yb * recip * recip;
            recipa = -recipa;
            recipb = -recipb;
            temp = ya + recipa;
            yb += -(temp - ya - recipa);
            ya = temp;
            temp = ya + recipb;
            yb += -(temp - ya - recipb);
            ya = temp;
            result = ya + yb;
            result *= 0.5D;
        } else
        {
            double hiPrec[] = new double[2];
            expm1(x, hiPrec);
            double ya = hiPrec[0] + hiPrec[1];
            double yb = -(ya - hiPrec[0] - hiPrec[1]);
            double denom = 1.0D + ya;
            double denomr = 1.0D / denom;
            double denomb = -(denom - 1.0D - ya) + yb;
            double ratio = ya * denomr;
            double temp = ratio * 1073741824D;
            double ra = (ratio + temp) - temp;
            double rb = ratio - ra;
            temp = denom * 1073741824D;
            double za = (denom + temp) - temp;
            double zb = denom - za;
            rb += (ya - za * ra - za * rb - zb * ra - zb * rb) * denomr;
            rb += yb * denomr;
            rb += -ya * denomb * denomr * denomr;
            temp = ya + ra;
            yb += -(temp - ya - ra);
            ya = temp;
            temp = ya + rb;
            yb += -(temp - ya - rb);
            ya = temp;
            result = ya + yb;
            result *= 0.5D;
        }
        if(negate)
            result = -result;
        return result;
    }

    public static double tanh(double x)
    {
        boolean negate = false;
        if(x != x)
            return x;
        if(x > 20D)
            return 1.0D;
        if(x < -20D)
            return -1D;
        if(x == 0.0D)
            return x;
        if(x < 0.0D)
        {
            x = -x;
            negate = true;
        }
        double result;
        if(x >= 0.5D)
        {
            double hiPrec[] = new double[2];
            exp(x * 2D, 0.0D, hiPrec);
            double ya = hiPrec[0] + hiPrec[1];
            double yb = -(ya - hiPrec[0] - hiPrec[1]);
            double na = -1D + ya;
            double nb = -((na + 1.0D) - ya);
            double temp = na + yb;
            nb += -(temp - na - yb);
            na = temp;
            double da = 1.0D + ya;
            double db = -(da - 1.0D - ya);
            temp = da + yb;
            db += -(temp - da - yb);
            da = temp;
            temp = da * 1073741824D;
            double daa = (da + temp) - temp;
            double dab = da - daa;
            double ratio = na / da;
            temp = ratio * 1073741824D;
            double ratioa = (ratio + temp) - temp;
            double ratiob = ratio - ratioa;
            ratiob += (na - daa * ratioa - daa * ratiob - dab * ratioa - dab * ratiob) / da;
            ratiob += nb / da;
            ratiob += (-db * na) / da / da;
            result = ratioa + ratiob;
        } else
        {
            double hiPrec[] = new double[2];
            expm1(x * 2D, hiPrec);
            double ya = hiPrec[0] + hiPrec[1];
            double yb = -(ya - hiPrec[0] - hiPrec[1]);
            double na = ya;
            double nb = yb;
            double da = 2D + ya;
            double db = -(da - 2D - ya);
            double temp = da + yb;
            db += -(temp - da - yb);
            da = temp;
            temp = da * 1073741824D;
            double daa = (da + temp) - temp;
            double dab = da - daa;
            double ratio = na / da;
            temp = ratio * 1073741824D;
            double ratioa = (ratio + temp) - temp;
            double ratiob = ratio - ratioa;
            ratiob += (na - daa * ratioa - daa * ratiob - dab * ratioa - dab * ratiob) / da;
            ratiob += nb / da;
            ratiob += (-db * na) / da / da;
            result = ratioa + ratiob;
        }
        if(negate)
            result = -result;
        return result;
    }

    public static double acosh(double a)
    {
        return log(a + sqrt(a * a - 1.0D));
    }

    public static double asinh(double a)
    {
        boolean negative = false;
        if(a < 0.0D)
        {
            negative = true;
            a = -a;
        }
        double absAsinh;
        if(a > 0.16700000000000001D)
        {
            absAsinh = log(sqrt(a * a + 1.0D) + a);
        } else
        {
            double a2 = a * a;
            if(a > 0.097000000000000003D)
                absAsinh = a * (1.0D - a2 * (0.33333333333333331D - a2 * (0.20000000000000001D - a2 * (0.14285714285714285D - a2 * (0.1111111111111111D - a2 * (0.090909090909090912D - a2 * (0.076923076923076927D - a2 * (0.066666666666666666D - a2 * 0.058823529411764705D * 0.9375D) * 0.9285714285714286D) * 0.91666666666666663D) * 0.90000000000000002D) * 0.875D) * 0.83333333333333337D) * 0.75D) * 0.5D);
            else
            if(a > 0.035999999999999997D)
                absAsinh = a * (1.0D - a2 * (0.33333333333333331D - a2 * (0.20000000000000001D - a2 * (0.14285714285714285D - a2 * (0.1111111111111111D - a2 * (0.090909090909090912D - a2 * 0.076923076923076927D * 0.91666666666666663D) * 0.90000000000000002D) * 0.875D) * 0.83333333333333337D) * 0.75D) * 0.5D);
            else
            if(a > 0.0035999999999999999D)
                absAsinh = a * (1.0D - a2 * (0.33333333333333331D - a2 * (0.20000000000000001D - a2 * (0.14285714285714285D - a2 * 0.1111111111111111D * 0.875D) * 0.83333333333333337D) * 0.75D) * 0.5D);
            else
                absAsinh = a * (1.0D - a2 * (0.33333333333333331D - a2 * 0.20000000000000001D * 0.75D) * 0.5D);
        }
        return negative ? -absAsinh : absAsinh;
    }

    public static double atanh(double a)
    {
        boolean negative = false;
        if(a < 0.0D)
        {
            negative = true;
            a = -a;
        }
        double absAtanh;
        if(a > 0.14999999999999999D)
        {
            absAtanh = 0.5D * log((1.0D + a) / (1.0D - a));
        } else
        {
            double a2 = a * a;
            if(a > 0.086999999999999994D)
                absAtanh = a * (1.0D + a2 * (0.33333333333333331D + a2 * (0.20000000000000001D + a2 * (0.14285714285714285D + a2 * (0.1111111111111111D + a2 * (0.090909090909090912D + a2 * (0.076923076923076927D + a2 * (0.066666666666666666D + a2 * 0.058823529411764705D))))))));
            else
            if(a > 0.031D)
                absAtanh = a * (1.0D + a2 * (0.33333333333333331D + a2 * (0.20000000000000001D + a2 * (0.14285714285714285D + a2 * (0.1111111111111111D + a2 * (0.090909090909090912D + a2 * 0.076923076923076927D))))));
            else
            if(a > 0.0030000000000000001D)
                absAtanh = a * (1.0D + a2 * (0.33333333333333331D + a2 * (0.20000000000000001D + a2 * (0.14285714285714285D + a2 * 0.1111111111111111D))));
            else
                absAtanh = a * (1.0D + a2 * (0.33333333333333331D + a2 * 0.20000000000000001D));
        }
        return negative ? -absAtanh : absAtanh;
    }

    public static double signum(double a)
    {
        return a >= 0.0D ? a <= 0.0D ? a : 1.0D : -1D;
    }

    public static float signum(float a)
    {
        return a >= 0.0F ? a <= 0.0F ? a : 1.0F : -1F;
    }

    public static double nextUp(double a)
    {
        return nextAfter(a, (1.0D / 0.0D));
    }

    public static float nextUp(float a)
    {
        return nextAfter(a, (1.0D / 0.0D));
    }

    public static double nextDown(double a)
    {
        return nextAfter(a, (-1.0D / 0.0D));
    }

    public static float nextDown(float a)
    {
        return nextAfter(a, (-1.0D / 0.0D));
    }

    public static double random()
    {
        return Math.random();
    }

    public static double exp(double x)
    {
        return exp(x, 0.0D, null);
    }

    private static double exp(double x, double extra, double hiPrec[])
    {
        double intPartA;
        double intPartB;
        int intVal;
        if(x < 0.0D)
        {
            intVal = (int)(-x);
            if(intVal > 746)
            {
                if(hiPrec != null)
                {
                    hiPrec[0] = 0.0D;
                    hiPrec[1] = 0.0D;
                }
                return 0.0D;
            }
            if(intVal > 709)
            {
                double result = exp(x + 40.19140625D, extra, hiPrec) / 2.8504009514401178E+017D;
                if(hiPrec != null)
                {
                    hiPrec[0] /= 2.8504009514401178E+017D;
                    hiPrec[1] /= 2.8504009514401178E+017D;
                }
                return result;
            }
            if(intVal == 709)
            {
                double result = exp(x + 1.494140625D, extra, hiPrec) / 4.4555059566927566D;
                if(hiPrec != null)
                {
                    hiPrec[0] /= 4.4555059566927566D;
                    hiPrec[1] /= 4.4555059566927566D;
                }
                return result;
            }
            intVal++;
            intPartA = ExpIntTable.EXP_INT_TABLE_A[750 - intVal];
            intPartB = ExpIntTable.EXP_INT_TABLE_B[750 - intVal];
            intVal = -intVal;
        } else
        {
            intVal = (int)x;
            if(intVal > 709)
            {
                if(hiPrec != null)
                {
                    hiPrec[0] = (1.0D / 0.0D);
                    hiPrec[1] = 0.0D;
                }
                return (1.0D / 0.0D);
            }
            intPartA = ExpIntTable.EXP_INT_TABLE_A[750 + intVal];
            intPartB = ExpIntTable.EXP_INT_TABLE_B[750 + intVal];
        }
        int intFrac = (int)((x - (double)intVal) * 1024D);
        double fracPartA = ExpFracTable.EXP_FRAC_TABLE_A[intFrac];
        double fracPartB = ExpFracTable.EXP_FRAC_TABLE_B[intFrac];
        double epsilon = x - ((double)intVal + (double)intFrac / 1024D);
        double z = 0.041687017387645069D;
        z = z * epsilon + 0.16666665050230831D;
        z = z * epsilon + 0.5000000000042687D;
        z = z * epsilon + 1.0D;
        z = z * epsilon + -3.9405104245279189E-020D;
        double tempA = intPartA * fracPartA;
        double tempB = intPartA * fracPartB + intPartB * fracPartA + intPartB * fracPartB;
        double tempC = tempB + tempA;
        double result;
        if(extra != 0.0D)
            result = tempC * extra * z + tempC * extra + tempC * z + tempB + tempA;
        else
            result = tempC * z + tempB + tempA;
        if(hiPrec != null)
        {
            hiPrec[0] = tempA;
            hiPrec[1] = tempC * extra * z + tempC * extra + tempC * z + tempB;
        }
        return result;
    }

    public static double expm1(double x)
    {
        return expm1(x, null);
    }

    private static double expm1(double x, double hiPrecOut[])
    {
        if(x != x || x == 0.0D)
            return x;
        if(x <= -1D || x >= 1.0D)
        {
            double hiPrec[] = new double[2];
            exp(x, 0.0D, hiPrec);
            if(x > 0.0D)
            {
                return -1D + hiPrec[0] + hiPrec[1];
            } else
            {
                double ra = -1D + hiPrec[0];
                double rb = -((ra + 1.0D) - hiPrec[0]);
                rb += hiPrec[1];
                return ra + rb;
            }
        }
        boolean negative = false;
        if(x < 0.0D)
        {
            x = -x;
            negative = true;
        }
        int intFrac = (int)(x * 1024D);
        double tempA = ExpFracTable.EXP_FRAC_TABLE_A[intFrac] - 1.0D;
        double tempB = ExpFracTable.EXP_FRAC_TABLE_B[intFrac];
        double temp = tempA + tempB;
        tempB = -(temp - tempA - tempB);
        tempA = temp;
        temp = tempA * 1073741824D;
        double baseA = (tempA + temp) - temp;
        double baseB = tempB + (tempA - baseA);
        double epsilon = x - (double)intFrac / 1024D;
        double zb = 0.0083367500134655711D;
        zb = zb * epsilon + 0.041666663879186654D;
        zb = zb * epsilon + 0.16666666666745392D;
        zb = zb * epsilon + 0.49999999999999994D;
        zb *= epsilon;
        zb *= epsilon;
        double za = epsilon;
        double temp = za + zb;
        zb = -(temp - za - zb);
        za = temp;
        temp = za * 1073741824D;
        temp = (za + temp) - temp;
        zb += za - temp;
        za = temp;
        double ya = za * baseA;
        temp = ya + za * baseB;
        double yb = -(temp - ya - za * baseB);
        ya = temp;
        temp = ya + zb * baseA;
        yb += -(temp - ya - zb * baseA);
        ya = temp;
        temp = ya + zb * baseB;
        yb += -(temp - ya - zb * baseB);
        ya = temp;
        temp = ya + baseA;
        yb += -(temp - baseA - ya);
        ya = temp;
        temp = ya + za;
        yb += -(temp - ya - za);
        ya = temp;
        temp = ya + baseB;
        yb += -(temp - ya - baseB);
        ya = temp;
        temp = ya + zb;
        yb += -(temp - ya - zb);
        ya = temp;
        if(negative)
        {
            double denom = 1.0D + ya;
            double denomr = 1.0D / denom;
            double denomb = -(denom - 1.0D - ya) + yb;
            double ratio = ya * denomr;
            temp = ratio * 1073741824D;
            double ra = (ratio + temp) - temp;
            double rb = ratio - ra;
            temp = denom * 1073741824D;
            za = (denom + temp) - temp;
            zb = denom - za;
            rb += (ya - za * ra - za * rb - zb * ra - zb * rb) * denomr;
            rb += yb * denomr;
            rb += -ya * denomb * denomr * denomr;
            ya = -ra;
            yb = -rb;
        }
        if(hiPrecOut != null)
        {
            hiPrecOut[0] = ya;
            hiPrecOut[1] = yb;
        }
        return ya + yb;
    }

    public static double log(double x)
    {
        return log(x, ((double []) (null)));
    }

    private static double log(double x, double hiPrec[])
    {
        if(x == 0.0D)
            return (-1.0D / 0.0D);
        long bits = Double.doubleToRawLongBits(x);
        if(((bits & 0x8000000000000000L) != 0L || x != x) && x != 0.0D)
        {
            if(hiPrec != null)
                hiPrec[0] = (0.0D / 0.0D);
            return (0.0D / 0.0D);
        }
        if(x == (1.0D / 0.0D))
        {
            if(hiPrec != null)
                hiPrec[0] = (1.0D / 0.0D);
            return (1.0D / 0.0D);
        }
        int exp = (int)(bits >> 52) - 1023;
        if((bits & 0x7ff0000000000000L) == 0L)
        {
            if(x == 0.0D)
            {
                if(hiPrec != null)
                    hiPrec[0] = (-1.0D / 0.0D);
                return (-1.0D / 0.0D);
            }
            for(bits <<= 1; (bits & 0x10000000000000L) == 0L; bits <<= 1)
                exp--;

        }
        if((exp == -1 || exp == 0) && x < 1.01D && x > 0.98999999999999999D && hiPrec == null)
        {
            double xa = x - 1.0D;
            double xb = (xa - x) + 1.0D;
            double tmp = xa * 1073741824D;
            double aa = (xa + tmp) - tmp;
            double ab = xa - aa;
            xa = aa;
            xb = ab;
            double lnCoef_last[] = LN_QUICK_COEF[LN_QUICK_COEF.length - 1];
            double ya = lnCoef_last[0];
            double yb = lnCoef_last[1];
            for(int i = LN_QUICK_COEF.length - 2; i >= 0; i--)
            {
                aa = ya * xa;
                ab = ya * xb + yb * xa + yb * xb;
                tmp = aa * 1073741824D;
                ya = (aa + tmp) - tmp;
                yb = (aa - ya) + ab;
                double lnCoef_i[] = LN_QUICK_COEF[i];
                aa = ya + lnCoef_i[0];
                ab = yb + lnCoef_i[1];
                tmp = aa * 1073741824D;
                ya = (aa + tmp) - tmp;
                yb = (aa - ya) + ab;
            }

            aa = ya * xa;
            ab = ya * xb + yb * xa + yb * xb;
            tmp = aa * 1073741824D;
            ya = (aa + tmp) - tmp;
            yb = (aa - ya) + ab;
            return ya + yb;
        }
        double lnm[] = lnMant.LN_MANT[(int)((bits & 0xffc0000000000L) >> 42)];
        double epsilon = (double)(bits & 0x3ffffffffffL) / (4503599627370496D + (double)(bits & 0xffc0000000000L));
        double lnza = 0.0D;
        double lnzb = 0.0D;
        if(hiPrec != null)
        {
            double tmp = epsilon * 1073741824D;
            double aa = (epsilon + tmp) - tmp;
            double ab = epsilon - aa;
            double xa = aa;
            double xb = ab;
            double numer = bits & 0x3ffffffffffL;
            double denom = 4503599627370496D + (double)(bits & 0xffc0000000000L);
            aa = numer - xa * denom - xb * denom;
            xb += aa / denom;
            double lnCoef_last[] = LN_HI_PREC_COEF[LN_HI_PREC_COEF.length - 1];
            double ya = lnCoef_last[0];
            double yb = lnCoef_last[1];
            for(int i = LN_HI_PREC_COEF.length - 2; i >= 0; i--)
            {
                aa = ya * xa;
                ab = ya * xb + yb * xa + yb * xb;
                tmp = aa * 1073741824D;
                ya = (aa + tmp) - tmp;
                yb = (aa - ya) + ab;
                double lnCoef_i[] = LN_HI_PREC_COEF[i];
                aa = ya + lnCoef_i[0];
                ab = yb + lnCoef_i[1];
                tmp = aa * 1073741824D;
                ya = (aa + tmp) - tmp;
                yb = (aa - ya) + ab;
            }

            aa = ya * xa;
            ab = ya * xb + yb * xa + yb * xb;
            lnza = aa + ab;
            lnzb = -(lnza - aa - ab);
        } else
        {
            lnza = -0.16624882440418567D;
            lnza = lnza * epsilon + 0.19999954120254515D;
            lnza = lnza * epsilon + -0.2499999997677497D;
            lnza = lnza * epsilon + 0.33333333333328019D;
            lnza = lnza * epsilon + -0.5D;
            lnza = lnza * epsilon + 1.0D;
            lnza *= epsilon;
        }
        double a = 0.69314706325531006D * (double)exp;
        double b = 0.0D;
        double c = a + lnm[0];
        double d = -(c - a - lnm[0]);
        a = c;
        b += d;
        c = a + lnza;
        d = -(c - a - lnza);
        a = c;
        b += d;
        c = a + 1.1730463525082348E-007D * (double)exp;
        d = -(c - a - 1.1730463525082348E-007D * (double)exp);
        a = c;
        b += d;
        c = a + lnm[1];
        d = -(c - a - lnm[1]);
        a = c;
        b += d;
        c = a + lnzb;
        d = -(c - a - lnzb);
        a = c;
        b += d;
        if(hiPrec != null)
        {
            hiPrec[0] = a;
            hiPrec[1] = b;
        }
        return a + b;
    }

    public static double log1p(double x)
    {
        if(x == -1D)
            return (-1.0D / 0.0D);
        if(x == (1.0D / 0.0D))
            return (1.0D / 0.0D);
        if(x > 9.9999999999999995E-007D || x < -9.9999999999999995E-007D)
        {
            double xpa = 1.0D + x;
            double xpb = -(xpa - 1.0D - x);
            double hiPrec[] = new double[2];
            double lores = log(xpa, hiPrec);
            if(Double.isInfinite(lores))
            {
                return lores;
            } else
            {
                double fx1 = xpb / xpa;
                double epsilon = 0.5D * fx1 + 1.0D;
                return epsilon * fx1 + hiPrec[1] + hiPrec[0];
            }
        } else
        {
            double y = (x * 0.33333333333333331D - 0.5D) * x + 1.0D;
            return y * x;
        }
    }

    public static double log10(double x)
    {
        double hiPrec[] = new double[2];
        double lores = log(x, hiPrec);
        if(Double.isInfinite(lores))
        {
            return lores;
        } else
        {
            double tmp = hiPrec[0] * 1073741824D;
            double lna = (hiPrec[0] + tmp) - tmp;
            double lnb = (hiPrec[0] - lna) + hiPrec[1];
            double rln10a = 0.43429446220397949D;
            double rln10b = 1.9699272335463627E-008D;
            return 1.9699272335463627E-008D * lnb + 1.9699272335463627E-008D * lna + 0.43429446220397949D * lnb + 0.43429446220397949D * lna;
        }
    }

    public static double log(double base, double x)
    {
        return log(x) / log(base);
    }

    public static double pow(double x, double y)
    {
        double lns[] = new double[2];
        if(y == 0.0D)
            return 1.0D;
        if(x != x)
            return x;
        if(x == 0.0D)
        {
            long bits = Double.doubleToRawLongBits(x);
            if((bits & 0x8000000000000000L) != 0L)
            {
                long yi = (long)y;
                if(y < 0.0D && y == (double)yi && (yi & 1L) == 1L)
                    return (-1.0D / 0.0D);
                if(y > 0.0D && y == (double)yi && (yi & 1L) == 1L)
                    return -0D;
            }
            if(y < 0.0D)
                return (1.0D / 0.0D);
            return y <= 0.0D ? (0.0D / 0.0D) : 0.0D;
        }
        if(x == (1.0D / 0.0D))
        {
            if(y != y)
                return y;
            return y >= 0.0D ? (1.0D / 0.0D) : 0.0D;
        }
        if(y == (1.0D / 0.0D))
        {
            if(x * x == 1.0D)
                return (0.0D / 0.0D);
            return x * x <= 1.0D ? 0.0D : (1.0D / 0.0D);
        }
        if(x == (-1.0D / 0.0D))
        {
            if(y != y)
                return y;
            if(y < 0.0D)
            {
                long yi = (long)y;
                return y != (double)yi || (yi & 1L) != 1L ? 0.0D : -0D;
            }
            if(y > 0.0D)
            {
                long yi = (long)y;
                return y != (double)yi || (yi & 1L) != 1L ? (1.0D / 0.0D) : (-1.0D / 0.0D);
            }
        }
        if(y == (-1.0D / 0.0D))
        {
            if(x * x == 1.0D)
                return (0.0D / 0.0D);
            return x * x >= 1.0D ? 0.0D : (1.0D / 0.0D);
        }
        if(x < 0.0D)
        {
            if(y >= 9007199254740992D || y <= -9007199254740992D)
                return pow(-x, y);
            if(y == (double)(long)y)
                return ((long)y & 1L) != 0L ? -pow(-x, y) : pow(-x, y);
            else
                return (0.0D / 0.0D);
        }
        double ya;
        double yb;
        if(y < 7.9999999999999997E+298D && y > -7.9999999999999997E+298D)
        {
            double tmp1 = y * 1073741824D;
            ya = (y + tmp1) - tmp1;
            yb = y - ya;
        } else
        {
            double tmp1 = y * 9.3132257461547852E-010D;
            double tmp2 = tmp1 * 9.3132257461547852E-010D;
            ya = ((tmp1 + tmp2) - tmp1) * 1073741824D * 1073741824D;
            yb = y - ya;
        }
        double lores = log(x, lns);
        if(Double.isInfinite(lores))
        {
            return lores;
        } else
        {
            double lna = lns[0];
            double lnb = lns[1];
            double tmp1 = lna * 1073741824D;
            double tmp2 = (lna + tmp1) - tmp1;
            lnb += lna - tmp2;
            lna = tmp2;
            double aa = lna * ya;
            double ab = lna * yb + lnb * ya + lnb * yb;
            lna = aa + ab;
            lnb = -(lna - aa - ab);
            double z = 0.0083333333333333332D;
            z = z * lnb + 0.041666666666666664D;
            z = z * lnb + 0.16666666666666666D;
            z = z * lnb + 0.5D;
            z = z * lnb + 1.0D;
            z *= lnb;
            double result = exp(lna, z, null);
            return result;
        }
    }

    public static double pow(double d, int e)
    {
        if(e == 0)
            return 1.0D;
        if(e < 0)
        {
            e = -e;
            d = 1.0D / d;
        }
        int splitFactor = 0x8000001;
        double cd = 134217729D * d;
        double d1High = cd - (cd - d);
        double d1Low = d - d1High;
        double resultHigh = 1.0D;
        double resultLow = 0.0D;
        double d2p = d;
        double d2pHigh = d1High;
        double d2pLow = d1Low;
        for(; e != 0; e >>= 1)
        {
            double tmpHigh;
            double tmpLow;
            if((e & 1) != 0)
            {
                tmpHigh = resultHigh * d2p;
                double cRH = 134217729D * resultHigh;
                double rHH = cRH - (cRH - resultHigh);
                double rHL = resultHigh - rHH;
                tmpLow = rHL * d2pLow - (tmpHigh - rHH * d2pHigh - rHL * d2pHigh - rHH * d2pLow);
                resultHigh = tmpHigh;
                resultLow = resultLow * d2p + tmpLow;
            }
            tmpHigh = d2pHigh * d2p;
            double cD2pH = 134217729D * d2pHigh;
            double d2pHH = cD2pH - (cD2pH - d2pHigh);
            double d2pHL = d2pHigh - d2pHH;
            tmpLow = d2pHL * d2pLow - (tmpHigh - d2pHH * d2pHigh - d2pHL * d2pHigh - d2pHH * d2pLow);
            double cTmpH = 134217729D * tmpHigh;
            d2pHigh = cTmpH - (cTmpH - tmpHigh);
            d2pLow = d2pLow * d2p + tmpLow + (tmpHigh - d2pHigh);
            d2p = d2pHigh + d2pLow;
        }

        return resultHigh + resultLow;
    }

    private static double polySine(double x)
    {
        double x2 = x * x;
        double p = 2.7553817452272217E-006D;
        p = p * x2 + -0.00019841269659586505D;
        p = p * x2 + 0.0083333333333291959D;
        p = p * x2 + -0.16666666666666666D;
        p = p * x2 * x;
        return p;
    }

    private static double polyCosine(double x)
    {
        double x2 = x * x;
        double p = 2.4797735391537189E-005D;
        p = p * x2 + -0.0013888888689039883D;
        p = p * x2 + 0.041666666666621166D;
        p = p * x2 + -0.49999999999999994D;
        p *= x2;
        return p;
    }

    private static double sinQ(double xa, double xb)
    {
        int idx = (int)(xa * 8D + 0.5D);
        double epsilon = xa - EIGHTHS[idx];
        double sintA = SINE_TABLE_A[idx];
        double sintB = SINE_TABLE_B[idx];
        double costA = COSINE_TABLE_A[idx];
        double costB = COSINE_TABLE_B[idx];
        double sinEpsA = epsilon;
        double sinEpsB = polySine(epsilon);
        double cosEpsA = 1.0D;
        double cosEpsB = polyCosine(epsilon);
        double temp = sinEpsA * 1073741824D;
        double temp2 = (sinEpsA + temp) - temp;
        sinEpsB += sinEpsA - temp2;
        sinEpsA = temp2;
        double a = 0.0D;
        double b = 0.0D;
        double t = sintA;
        double c = a + t;
        double d = -(c - a - t);
        a = c;
        b += d;
        t = costA * sinEpsA;
        c = a + t;
        d = -(c - a - t);
        a = c;
        b += d;
        b = b + sintA * cosEpsB + costA * sinEpsB;
        b = b + sintB + costB * sinEpsA + sintB * cosEpsB + costB * sinEpsB;
        if(xb != 0.0D)
        {
            t = ((costA + costB) * (1.0D + cosEpsB) - (sintA + sintB) * (sinEpsA + sinEpsB)) * xb;
            c = a + t;
            d = -(c - a - t);
            a = c;
            b += d;
        }
        double result = a + b;
        return result;
    }

    private static double cosQ(double xa, double xb)
    {
        double pi2a = 1.5707963267948966D;
        double pi2b = 6.123233995736766E-017D;
        double a = 1.5707963267948966D - xa;
        double b = -((a - 1.5707963267948966D) + xa);
        b += 6.123233995736766E-017D - xb;
        return sinQ(a, b);
    }

    private static double tanQ(double xa, double xb, boolean cotanFlag)
    {
        int idx = (int)(xa * 8D + 0.5D);
        double epsilon = xa - EIGHTHS[idx];
        double sintA = SINE_TABLE_A[idx];
        double sintB = SINE_TABLE_B[idx];
        double costA = COSINE_TABLE_A[idx];
        double costB = COSINE_TABLE_B[idx];
        double sinEpsA = epsilon;
        double sinEpsB = polySine(epsilon);
        double cosEpsA = 1.0D;
        double cosEpsB = polyCosine(epsilon);
        double temp = sinEpsA * 1073741824D;
        double temp2 = (sinEpsA + temp) - temp;
        sinEpsB += sinEpsA - temp2;
        sinEpsA = temp2;
        double a = 0.0D;
        double b = 0.0D;
        double t = sintA;
        double c = a + t;
        double d = -(c - a - t);
        a = c;
        b += d;
        t = costA * sinEpsA;
        c = a + t;
        d = -(c - a - t);
        a = c;
        b += d;
        b += sintA * cosEpsB + costA * sinEpsB;
        b += sintB + costB * sinEpsA + sintB * cosEpsB + costB * sinEpsB;
        double sina = a + b;
        double sinb = -(sina - a - b);
        a = b = c = d = 0.0D;
        t = costA * 1.0D;
        c = a + t;
        d = -(c - a - t);
        a = c;
        b += d;
        t = -sintA * sinEpsA;
        c = a + t;
        d = -(c - a - t);
        a = c;
        b += d;
        b += costB * 1.0D + costA * cosEpsB + costB * cosEpsB;
        b -= sintB * sinEpsA + sintA * sinEpsB + sintB * sinEpsB;
        double cosa = a + b;
        double cosb = -(cosa - a - b);
        if(cotanFlag)
        {
            double tmp = cosa;
            cosa = sina;
            sina = tmp;
            tmp = cosb;
            cosb = sinb;
            sinb = tmp;
        }
        double est = sina / cosa;
        temp = est * 1073741824D;
        double esta = (est + temp) - temp;
        double estb = est - esta;
        temp = cosa * 1073741824D;
        double cosaa = (cosa + temp) - temp;
        double cosab = cosa - cosaa;
        double err = (sina - esta * cosaa - esta * cosab - estb * cosaa - estb * cosab) / cosa;
        err += sinb / cosa;
        err += (-sina * cosb) / cosa / cosa;
        if(xb != 0.0D)
        {
            double xbadj = xb + est * est * xb;
            if(cotanFlag)
                xbadj = -xbadj;
            err += xbadj;
        }
        return est + err;
    }

    private static void reducePayneHanek(double x, double result[])
    {
        long inbits = Double.doubleToRawLongBits(x);
        int exponent = (int)(inbits >> 52 & 2047L) - 1023;
        inbits &= 0xfffffffffffffL;
        inbits |= 0x10000000000000L;
        exponent++;
        inbits <<= 11;
        int idx = exponent >> 6;
        int shift = exponent - (idx << 6);
        long shpi0;
        long shpiA;
        long shpiB;
        if(shift != 0)
        {
            shpi0 = idx != 0 ? RECIP_2PI[idx - 1] << shift : 0L;
            shpi0 |= RECIP_2PI[idx] >>> 64 - shift;
            shpiA = RECIP_2PI[idx] << shift | RECIP_2PI[idx + 1] >>> 64 - shift;
            shpiB = RECIP_2PI[idx + 1] << shift | RECIP_2PI[idx + 2] >>> 64 - shift;
        } else
        {
            shpi0 = idx != 0 ? RECIP_2PI[idx - 1] : 0L;
            shpiA = RECIP_2PI[idx];
            shpiB = RECIP_2PI[idx + 1];
        }
        long a = inbits >>> 32;
        long b = inbits & 0xffffffffL;
        long c = shpiA >>> 32;
        long d = shpiA & 0xffffffffL;
        long ac = a * c;
        long bd = b * d;
        long bc = b * c;
        long ad = a * d;
        long prodB = bd + (ad << 32);
        long prodA = ac + (ad >>> 32);
        boolean bita = (bd & 0x8000000000000000L) != 0L;
        boolean bitb = (ad & 0x80000000L) != 0L;
        boolean bitsum = (prodB & 0x8000000000000000L) != 0L;
        if(bita && bitb || (bita || bitb) && !bitsum)
            prodA++;
        bita = (prodB & 0x8000000000000000L) != 0L;
        bitb = (bc & 0x80000000L) != 0L;
        prodB += bc << 32;
        prodA += bc >>> 32;
        bitsum = (prodB & 0x8000000000000000L) != 0L;
        if(bita && bitb || (bita || bitb) && !bitsum)
            prodA++;
        c = shpiB >>> 32;
        d = shpiB & 0xffffffffL;
        ac = a * c;
        bc = b * c;
        ad = a * d;
        ac += bc + ad >>> 32;
        bita = (prodB & 0x8000000000000000L) != 0L;
        bitb = (ac & 0x8000000000000000L) != 0L;
        prodB += ac;
        bitsum = (prodB & 0x8000000000000000L) != 0L;
        if(bita && bitb || (bita || bitb) && !bitsum)
            prodA++;
        c = shpi0 >>> 32;
        d = shpi0 & 0xffffffffL;
        bd = b * d;
        bc = b * c;
        ad = a * d;
        prodA += bd + (bc + ad << 32);
        int intPart = (int)(prodA >>> 62);
        prodA <<= 2;
        prodA |= prodB >>> 62;
        prodB <<= 2;
        a = prodA >>> 32;
        b = prodA & 0xffffffffL;
        c = PI_O_4_BITS[0] >>> 32;
        d = PI_O_4_BITS[0] & 0xffffffffL;
        ac = a * c;
        bd = b * d;
        bc = b * c;
        ad = a * d;
        long prod2B = bd + (ad << 32);
        long prod2A = ac + (ad >>> 32);
        bita = (bd & 0x8000000000000000L) != 0L;
        bitb = (ad & 0x80000000L) != 0L;
        bitsum = (prod2B & 0x8000000000000000L) != 0L;
        if(bita && bitb || (bita || bitb) && !bitsum)
            prod2A++;
        bita = (prod2B & 0x8000000000000000L) != 0L;
        bitb = (bc & 0x80000000L) != 0L;
        prod2B += bc << 32;
        prod2A += bc >>> 32;
        bitsum = (prod2B & 0x8000000000000000L) != 0L;
        if(bita && bitb || (bita || bitb) && !bitsum)
            prod2A++;
        c = PI_O_4_BITS[1] >>> 32;
        d = PI_O_4_BITS[1] & 0xffffffffL;
        ac = a * c;
        bc = b * c;
        ad = a * d;
        ac += bc + ad >>> 32;
        bita = (prod2B & 0x8000000000000000L) != 0L;
        bitb = (ac & 0x8000000000000000L) != 0L;
        prod2B += ac;
        bitsum = (prod2B & 0x8000000000000000L) != 0L;
        if(bita && bitb || (bita || bitb) && !bitsum)
            prod2A++;
        a = prodB >>> 32;
        b = prodB & 0xffffffffL;
        c = PI_O_4_BITS[0] >>> 32;
        d = PI_O_4_BITS[0] & 0xffffffffL;
        ac = a * c;
        bc = b * c;
        ad = a * d;
        ac += bc + ad >>> 32;
        bita = (prod2B & 0x8000000000000000L) != 0L;
        bitb = (ac & 0x8000000000000000L) != 0L;
        prod2B += ac;
        bitsum = (prod2B & 0x8000000000000000L) != 0L;
        if(bita && bitb || (bita || bitb) && !bitsum)
            prod2A++;
        double tmpA = (double)(prod2A >>> 12) / 4503599627370496D;
        double tmpB = (double)(((prod2A & 4095L) << 40) + (prod2B >>> 24)) / 4503599627370496D / 4503599627370496D;
        double sumA = tmpA + tmpB;
        double sumB = -(sumA - tmpA - tmpB);
        result[0] = intPart;
        result[1] = sumA * 2D;
        result[2] = sumB * 2D;
    }

    public static double sin(double x)
    {
        boolean negative = false;
        int quadrant = 0;
        double xb = 0.0D;
        double xa = x;
        if(x < 0.0D)
        {
            negative = true;
            xa = -xa;
        }
        if(xa == 0.0D)
        {
            long bits = Double.doubleToRawLongBits(x);
            return bits >= 0L ? 0.0D : -0D;
        }
        if(xa != xa || xa == (1.0D / 0.0D))
            return (0.0D / 0.0D);
        if(xa > 3294198D)
        {
            double reduceResults[] = new double[3];
            reducePayneHanek(xa, reduceResults);
            quadrant = (int)reduceResults[0] & 3;
            xa = reduceResults[1];
            xb = reduceResults[2];
        } else
        if(xa > 1.5707963267948966D)
        {
            CodyWaite cw = new CodyWaite(xa);
            quadrant = cw.getK() & 3;
            xa = cw.getRemA();
            xb = cw.getRemB();
        }
        if(negative)
            quadrant ^= 2;
        switch(quadrant)
        {
        case 0: // '\0'
            return sinQ(xa, xb);

        case 1: // '\001'
            return cosQ(xa, xb);

        case 2: // '\002'
            return -sinQ(xa, xb);

        case 3: // '\003'
            return -cosQ(xa, xb);
        }
        return (0.0D / 0.0D);
    }

    public static double cos(double x)
    {
        int quadrant = 0;
        double xa = x;
        if(x < 0.0D)
            xa = -xa;
        if(xa != xa || xa == (1.0D / 0.0D))
            return (0.0D / 0.0D);
        double xb = 0.0D;
        if(xa > 3294198D)
        {
            double reduceResults[] = new double[3];
            reducePayneHanek(xa, reduceResults);
            quadrant = (int)reduceResults[0] & 3;
            xa = reduceResults[1];
            xb = reduceResults[2];
        } else
        if(xa > 1.5707963267948966D)
        {
            CodyWaite cw = new CodyWaite(xa);
            quadrant = cw.getK() & 3;
            xa = cw.getRemA();
            xb = cw.getRemB();
        }
        switch(quadrant)
        {
        case 0: // '\0'
            return cosQ(xa, xb);

        case 1: // '\001'
            return -sinQ(xa, xb);

        case 2: // '\002'
            return -cosQ(xa, xb);

        case 3: // '\003'
            return sinQ(xa, xb);
        }
        return (0.0D / 0.0D);
    }

    public static double tan(double x)
    {
        boolean negative = false;
        int quadrant = 0;
        double xa = x;
        if(x < 0.0D)
        {
            negative = true;
            xa = -xa;
        }
        if(xa == 0.0D)
        {
            long bits = Double.doubleToRawLongBits(x);
            return bits >= 0L ? 0.0D : -0D;
        }
        if(xa != xa || xa == (1.0D / 0.0D))
            return (0.0D / 0.0D);
        double xb = 0.0D;
        if(xa > 3294198D)
        {
            double reduceResults[] = new double[3];
            reducePayneHanek(xa, reduceResults);
            quadrant = (int)reduceResults[0] & 3;
            xa = reduceResults[1];
            xb = reduceResults[2];
        } else
        if(xa > 1.5707963267948966D)
        {
            CodyWaite cw = new CodyWaite(xa);
            quadrant = cw.getK() & 3;
            xa = cw.getRemA();
            xb = cw.getRemB();
        }
        if(xa > 1.5D)
        {
            double pi2a = 1.5707963267948966D;
            double pi2b = 6.123233995736766E-017D;
            double a = 1.5707963267948966D - xa;
            double b = -((a - 1.5707963267948966D) + xa);
            b += 6.123233995736766E-017D - xb;
            xa = a + b;
            xb = -(xa - a - b);
            quadrant ^= 1;
            negative ^= true;
        }
        double result;
        if((quadrant & 1) == 0)
            result = tanQ(xa, xb, false);
        else
            result = -tanQ(xa, xb, true);
        if(negative)
            result = -result;
        return result;
    }

    public static double atan(double x)
    {
        return atan(x, 0.0D, false);
    }

    private static double atan(double xa, double xb, boolean leftPlane)
    {
        if(xa == 0.0D)
            return leftPlane ? copySign(3.1415926535897931D, xa) : xa;
        boolean negate;
        if(xa < 0.0D)
        {
            xa = -xa;
            xb = -xb;
            negate = true;
        } else
        {
            negate = false;
        }
        if(xa > 16331239353195370D)
            return negate ^ leftPlane ? -1.5707963267948966D : 1.5707963267948966D;
        int idx;
        if(xa < 1.0D)
        {
            idx = (int)((-1.7168146928204135D * xa * xa + 8D) * xa + 0.5D);
        } else
        {
            double oneOverXa = 1.0D / xa;
            idx = (int)(-((-1.7168146928204135D * oneOverXa * oneOverXa + 8D) * oneOverXa) + 13.07D);
        }
        double ttA = TANGENT_TABLE_A[idx];
        double ttB = TANGENT_TABLE_B[idx];
        double epsA = xa - ttA;
        double epsB = -((epsA - xa) + ttA);
        epsB += xb - ttB;
        double temp = epsA + epsB;
        epsB = -(temp - epsA - epsB);
        epsA = temp;
        temp = xa * 1073741824D;
        double ya = (xa + temp) - temp;
        double yb = (xb + xa) - ya;
        xa = ya;
        xb += yb;
        if(idx == 0)
        {
            double denom = 1.0D / (1.0D + (xa + xb) * (ttA + ttB));
            ya = epsA * denom;
            yb = epsB * denom;
        } else
        {
            double temp2 = xa * ttA;
            double za = 1.0D + temp2;
            double zb = -(za - 1.0D - temp2);
            temp2 = xb * ttA + xa * ttB;
            temp = za + temp2;
            zb += -(temp - za - temp2);
            za = temp;
            zb += xb * ttB;
            ya = epsA / za;
            temp = ya * 1073741824D;
            double yaa = (ya + temp) - temp;
            double yab = ya - yaa;
            temp = za * 1073741824D;
            double zaa = (za + temp) - temp;
            double zab = za - zaa;
            yb = (epsA - yaa * zaa - yaa * zab - yab * zaa - yab * zab) / za;
            yb += (-epsA * zb) / za / za;
            yb += epsB / za;
        }
        epsA = ya;
        epsB = yb;
        double epsA2 = epsA * epsA;
        yb = 0.074908222888644724D;
        yb = yb * epsA2 - 0.090884508661851923D;
        yb = yb * epsA2 + 0.11111095942313305D;
        yb = yb * epsA2 - 0.14285714236791819D;
        yb = yb * epsA2 + 0.19999999999923582D;
        yb = yb * epsA2 - 0.33333333333333287D;
        yb = yb * epsA2 * epsA;
        ya = epsA;
        temp = ya + yb;
        yb = -(temp - ya - yb);
        ya = temp;
        yb += epsB / (1.0D + epsA * epsA);
        double eighths = EIGHTHS[idx];
        double za = eighths + ya;
        double zb = -(za - eighths - ya);
        temp = za + yb;
        zb += -(temp - za - yb);
        za = temp;
        double result = za + zb;
        if(leftPlane)
        {
            double resultb = -(result - za - zb);
            double pia = 3.1415926535897931D;
            double pib = 1.2246467991473532E-016D;
            za = 3.1415926535897931D - result;
            zb = -((za - 3.1415926535897931D) + result);
            zb += 1.2246467991473532E-016D - resultb;
            result = za + zb;
        }
        if(negate ^ leftPlane)
            result = -result;
        return result;
    }

    public static double atan2(double y, double x)
    {
        if(x != x || y != y)
            return (0.0D / 0.0D);
        if(y == 0.0D)
        {
            double result = x * y;
            double invx = 1.0D / x;
            double invy = 1.0D / y;
            if(invx == 0.0D)
                if(x > 0.0D)
                    return y;
                else
                    return copySign(3.1415926535897931D, y);
            if(x < 0.0D || invx < 0.0D)
                return y >= 0.0D && invy >= 0.0D ? 3.1415926535897931D : -3.1415926535897931D;
            else
                return result;
        }
        if(y == (1.0D / 0.0D))
        {
            if(x == (1.0D / 0.0D))
                return 0.78539816339744828D;
            return x != (-1.0D / 0.0D) ? 1.5707963267948966D : 2.3561944901923448D;
        }
        if(y == (-1.0D / 0.0D))
        {
            if(x == (1.0D / 0.0D))
                return -0.78539816339744828D;
            return x != (-1.0D / 0.0D) ? -1.5707963267948966D : -2.3561944901923448D;
        }
        if(x == (1.0D / 0.0D))
        {
            if(y > 0.0D || 1.0D / y > 0.0D)
                return 0.0D;
            if(y < 0.0D || 1.0D / y < 0.0D)
                return -0D;
        }
        if(x == (-1.0D / 0.0D))
        {
            if(y > 0.0D || 1.0D / y > 0.0D)
                return 3.1415926535897931D;
            if(y < 0.0D || 1.0D / y < 0.0D)
                return -3.1415926535897931D;
        }
        if(x == 0.0D)
        {
            if(y > 0.0D || 1.0D / y > 0.0D)
                return 1.5707963267948966D;
            if(y < 0.0D || 1.0D / y < 0.0D)
                return -1.5707963267948966D;
        }
        double r = y / x;
        if(Double.isInfinite(r))
            return atan(r, 0.0D, x < 0.0D);
        double ra = doubleHighPart(r);
        double rb = r - ra;
        double xa = doubleHighPart(x);
        double xb = x - xa;
        rb += (y - ra * xa - ra * xb - rb * xa - rb * xb) / x;
        double temp = ra + rb;
        rb = -(temp - ra - rb);
        ra = temp;
        if(ra == 0.0D)
            ra = copySign(0.0D, y);
        double result = atan(ra, rb, x < 0.0D);
        return result;
    }

    public static double asin(double x)
    {
        if(x != x)
            return (0.0D / 0.0D);
        if(x > 1.0D || x < -1D)
            return (0.0D / 0.0D);
        if(x == 1.0D)
            return 1.5707963267948966D;
        if(x == -1D)
            return -1.5707963267948966D;
        if(x == 0.0D)
        {
            return x;
        } else
        {
            double temp = x * 1073741824D;
            double xa = (x + temp) - temp;
            double xb = x - xa;
            double ya = xa * xa;
            double yb = xa * xb * 2D + xb * xb;
            ya = -ya;
            yb = -yb;
            double za = 1.0D + ya;
            double zb = -(za - 1.0D - ya);
            temp = za + yb;
            zb += -(temp - za - yb);
            za = temp;
            double y = sqrt(za);
            temp = y * 1073741824D;
            ya = (y + temp) - temp;
            yb = y - ya;
            yb += (za - ya * ya - 2D * ya * yb - yb * yb) / (2D * y);
            double dx = zb / (2D * y);
            double r = x / y;
            temp = r * 1073741824D;
            double ra = (r + temp) - temp;
            double rb = r - ra;
            rb += (x - ra * ya - ra * yb - rb * ya - rb * yb) / y;
            rb += (-x * dx) / y / y;
            temp = ra + rb;
            rb = -(temp - ra - rb);
            ra = temp;
            return atan(ra, rb, false);
        }
    }

    public static double acos(double x)
    {
        if(x != x)
            return (0.0D / 0.0D);
        if(x > 1.0D || x < -1D)
            return (0.0D / 0.0D);
        if(x == -1D)
            return 3.1415926535897931D;
        if(x == 1.0D)
            return 0.0D;
        if(x == 0.0D)
            return 1.5707963267948966D;
        double temp = x * 1073741824D;
        double xa = (x + temp) - temp;
        double xb = x - xa;
        double ya = xa * xa;
        double yb = xa * xb * 2D + xb * xb;
        ya = -ya;
        yb = -yb;
        double za = 1.0D + ya;
        double zb = -(za - 1.0D - ya);
        temp = za + yb;
        zb += -(temp - za - yb);
        za = temp;
        double y = sqrt(za);
        temp = y * 1073741824D;
        ya = (y + temp) - temp;
        yb = y - ya;
        yb += (za - ya * ya - 2D * ya * yb - yb * yb) / (2D * y);
        yb += zb / (2D * y);
        y = ya + yb;
        yb = -(y - ya - yb);
        double r = y / x;
        if(Double.isInfinite(r))
        {
            return 1.5707963267948966D;
        } else
        {
            double ra = doubleHighPart(r);
            double rb = r - ra;
            rb += (y - ra * xa - ra * xb - rb * xa - rb * xb) / x;
            rb += yb / x;
            temp = ra + rb;
            rb = -(temp - ra - rb);
            ra = temp;
            return atan(ra, rb, x < 0.0D);
        }
    }

    public static double cbrt(double x)
    {
        long inbits = Double.doubleToRawLongBits(x);
        int exponent = (int)(inbits >> 52 & 2047L) - 1023;
        boolean subnormal = false;
        if(exponent == -1023)
        {
            if(x == 0.0D)
                return x;
            subnormal = true;
            x *= 18014398509481984D;
            inbits = Double.doubleToRawLongBits(x);
            exponent = (int)(inbits >> 52 & 2047L) - 1023;
        }
        if(exponent == 1024)
            return x;
        int exp3 = exponent / 3;
        double p2 = Double.longBitsToDouble(inbits & 0x8000000000000000L | (long)(exp3 + 1023 & 0x7ff) << 52);
        double mant = Double.longBitsToDouble(inbits & 0xfffffffffffffL | 0x3ff0000000000000L);
        double est = -0.010714690733195933D;
        est = est * mant + 0.087586270010807502D;
        est = est * mant + -0.30580157578572709D;
        est = est * mant + 0.72499951999697509D;
        est = est * mant + 0.50390184059982335D;
        est *= CBRTTWO[exponent % 3 + 2];
        double xs = x / (p2 * p2 * p2);
        est += (xs - est * est * est) / (3D * est * est);
        est += (xs - est * est * est) / (3D * est * est);
        double temp = est * 1073741824D;
        double ya = (est + temp) - temp;
        double yb = est - ya;
        double za = ya * ya;
        double zb = ya * yb * 2D + yb * yb;
        temp = za * 1073741824D;
        double temp2 = (za + temp) - temp;
        zb += za - temp2;
        za = temp2;
        zb = za * yb + ya * zb + zb * yb;
        za *= ya;
        double na = xs - za;
        double nb = -((na - xs) + za);
        nb -= zb;
        est += (na + nb) / (3D * est * est);
        est *= p2;
        if(subnormal)
            est *= 3.814697265625E-006D;
        return est;
    }

    public static double toRadians(double x)
    {
        if(Double.isInfinite(x) || x == 0.0D)
            return x;
        double facta = 0.017453290522098541D;
        double factb = 1.9978447545094711E-009D;
        double xa = doubleHighPart(x);
        double xb = x - xa;
        double result = xb * 1.9978447545094711E-009D + xb * 0.017453290522098541D + xa * 1.9978447545094711E-009D + xa * 0.017453290522098541D;
        if(result == 0.0D)
            result *= x;
        return result;
    }

    public static double toDegrees(double x)
    {
        if(Double.isInfinite(x) || x == 0.0D)
        {
            return x;
        } else
        {
            double facta = 57.2957763671875D;
            double factb = 3.1458948208767982E-006D;
            double xa = doubleHighPart(x);
            double xb = x - xa;
            return xb * 3.1458948208767982E-006D + xb * 57.2957763671875D + xa * 3.1458948208767982E-006D + xa * 57.2957763671875D;
        }
    }

    public static int abs(int x)
    {
        int i = x >>> 31;
        return (x ^ ~i + 1) + i;
    }

    public static long abs(long x)
    {
        long l = x >>> 63;
        return (x ^ ~l + 1L) + l;
    }

    public static float abs(float x)
    {
        return Float.intBitsToFloat(0x7fffffff & Float.floatToRawIntBits(x));
    }

    public static double abs(double x)
    {
        return Double.longBitsToDouble(0x7fffffffffffffffL & Double.doubleToRawLongBits(x));
    }

    public static double ulp(double x)
    {
        if(Double.isInfinite(x))
            return (1.0D / 0.0D);
        else
            return abs(x - Double.longBitsToDouble(Double.doubleToRawLongBits(x) ^ 1L));
    }

    public static float ulp(float x)
    {
        if(Float.isInfinite(x))
            return (1.0F / 0.0F);
        else
            return abs(x - Float.intBitsToFloat(Float.floatToIntBits(x) ^ 1));
    }

    public static double scalb(double d, int n)
    {
        if(n > -1023 && n < 1024)
            return d * Double.longBitsToDouble((long)(n + 1023) << 52);
        if(Double.isNaN(d) || Double.isInfinite(d) || d == 0.0D)
            return d;
        if(n < -2098)
            return d <= 0.0D ? -0D : 0.0D;
        if(n > 2097)
            return d <= 0.0D ? (-1.0D / 0.0D) : (1.0D / 0.0D);
        long bits = Double.doubleToRawLongBits(d);
        long sign = bits & 0x8000000000000000L;
        int exponent = (int)(bits >>> 52) & 0x7ff;
        long mantissa = bits & 0xfffffffffffffL;
        int scaledExponent = exponent + n;
        if(n < 0)
        {
            if(scaledExponent > 0)
                return Double.longBitsToDouble(sign | (long)scaledExponent << 52 | mantissa);
            if(scaledExponent > -53)
            {
                mantissa |= 0x10000000000000L;
                long mostSignificantLostBit = mantissa & 1L << -scaledExponent;
                mantissa >>>= 1 - scaledExponent;
                if(mostSignificantLostBit != 0L)
                    mantissa++;
                return Double.longBitsToDouble(sign | mantissa);
            } else
            {
                return sign != 0L ? -0D : 0.0D;
            }
        }
        if(exponent == 0)
        {
            while(mantissa >>> 52 != 1L) 
            {
                mantissa <<= 1;
                scaledExponent--;
            }
            scaledExponent++;
            mantissa &= 0xfffffffffffffL;
            if(scaledExponent < 2047)
                return Double.longBitsToDouble(sign | (long)scaledExponent << 52 | mantissa);
            else
                return sign != 0L ? (-1.0D / 0.0D) : (1.0D / 0.0D);
        }
        if(scaledExponent < 2047)
            return Double.longBitsToDouble(sign | (long)scaledExponent << 52 | mantissa);
        else
            return sign != 0L ? (-1.0D / 0.0D) : (1.0D / 0.0D);
    }

    public static float scalb(float f, int n)
    {
        if(n > -127 && n < 128)
            return f * Float.intBitsToFloat(n + 127 << 23);
        if(Float.isNaN(f) || Float.isInfinite(f) || f == 0.0F)
            return f;
        if(n < -277)
            return f <= 0.0F ? -0F : 0.0F;
        if(n > 276)
            return f <= 0.0F ? (-1.0F / 0.0F) : (1.0F / 0.0F);
        int bits = Float.floatToIntBits(f);
        int sign = bits & 0x80000000;
        int exponent = bits >>> 23 & 0xff;
        int mantissa = bits & 0x7fffff;
        int scaledExponent = exponent + n;
        if(n < 0)
        {
            if(scaledExponent > 0)
                return Float.intBitsToFloat(sign | scaledExponent << 23 | mantissa);
            if(scaledExponent > -24)
            {
                mantissa |= 0x800000;
                int mostSignificantLostBit = mantissa & 1 << -scaledExponent;
                mantissa >>>= 1 - scaledExponent;
                if(mostSignificantLostBit != 0)
                    mantissa++;
                return Float.intBitsToFloat(sign | mantissa);
            } else
            {
                return sign != 0 ? -0F : 0.0F;
            }
        }
        if(exponent == 0)
        {
            while(mantissa >>> 23 != 1) 
            {
                mantissa <<= 1;
                scaledExponent--;
            }
            scaledExponent++;
            mantissa &= 0x7fffff;
            if(scaledExponent < 255)
                return Float.intBitsToFloat(sign | scaledExponent << 23 | mantissa);
            else
                return sign != 0 ? (-1.0F / 0.0F) : (1.0F / 0.0F);
        }
        if(scaledExponent < 255)
            return Float.intBitsToFloat(sign | scaledExponent << 23 | mantissa);
        else
            return sign != 0 ? (-1.0F / 0.0F) : (1.0F / 0.0F);
    }

    public static double nextAfter(double d, double direction)
    {
        if(Double.isNaN(d) || Double.isNaN(direction))
            return (0.0D / 0.0D);
        if(d == direction)
            return direction;
        if(Double.isInfinite(d))
            return d >= 0.0D ? 1.7976931348623157E+308D : -1.7976931348623157E+308D;
        if(d == 0.0D)
            return direction >= 0.0D ? 4.9406564584124654E-324D : -4.9406564584124654E-324D;
        long bits = Double.doubleToRawLongBits(d);
        long sign = bits & 0x8000000000000000L;
        if((direction < d) ^ (sign == 0L))
            return Double.longBitsToDouble(sign | (bits & 0x7fffffffffffffffL) + 1L);
        else
            return Double.longBitsToDouble(sign | (bits & 0x7fffffffffffffffL) - 1L);
    }

    public static float nextAfter(float f, double direction)
    {
        if(Double.isNaN(f) || Double.isNaN(direction))
            return (0.0F / 0.0F);
        if((double)f == direction)
            return (float)direction;
        if(Float.isInfinite(f))
            return f >= 0.0F ? 3.402823E+038F : -3.402823E+038F;
        if(f == 0.0F)
            return direction >= 0.0D ? 1.401298E-045F : -1.401298E-045F;
        int bits = Float.floatToIntBits(f);
        int sign = bits & 0x80000000;
        if((direction < (double)f) ^ (sign == 0))
            return Float.intBitsToFloat(sign | (bits & 0x7fffffff) + 1);
        else
            return Float.intBitsToFloat(sign | (bits & 0x7fffffff) - 1);
    }

    public static double floor(double x)
    {
        if(x != x)
            return x;
        if(x >= 4503599627370496D || x <= -4503599627370496D)
            return x;
        long y = (long)x;
        if(x < 0.0D && (double)y != x)
            y--;
        if(y == 0L)
            return x * (double)y;
        else
            return (double)y;
    }

    public static double ceil(double x)
    {
        if(x != x)
            return x;
        double y = floor(x);
        if(y == x)
            return y;
        y++;
        if(y == 0.0D)
            return x * y;
        else
            return y;
    }

    public static double rint(double x)
    {
        double y = floor(x);
        double d = x - y;
        if(d > 0.5D)
            if(y == -1D)
                return -0D;
            else
                return y + 1.0D;
        if(d < 0.5D)
        {
            return y;
        } else
        {
            long z = (long)y;
            return (z & 1L) != 0L ? y + 1.0D : y;
        }
    }

    public static long round(double x)
    {
        return (long)floor(x + 0.5D);
    }

    public static int round(float x)
    {
        return (int)floor(x + 0.5F);
    }

    public static int min(int a, int b)
    {
        return a > b ? b : a;
    }

    public static long min(long a, long b)
    {
        return a > b ? b : a;
    }

    public static float min(float a, float b)
    {
        if(a > b)
            return b;
        if(a < b)
            return a;
        if(a != b)
            return (0.0F / 0.0F);
        int bits = Float.floatToRawIntBits(a);
        if(bits == 0x80000000)
            return a;
        else
            return b;
    }

    public static double min(double a, double b)
    {
        if(a > b)
            return b;
        if(a < b)
            return a;
        if(a != b)
            return (0.0D / 0.0D);
        long bits = Double.doubleToRawLongBits(a);
        if(bits == 0x8000000000000000L)
            return a;
        else
            return b;
    }

    public static int max(int a, int b)
    {
        return a > b ? a : b;
    }

    public static long max(long a, long b)
    {
        return a > b ? a : b;
    }

    public static float max(float a, float b)
    {
        if(a > b)
            return a;
        if(a < b)
            return b;
        if(a != b)
            return (0.0F / 0.0F);
        int bits = Float.floatToRawIntBits(a);
        if(bits == 0x80000000)
            return b;
        else
            return a;
    }

    public static double max(double a, double b)
    {
        if(a > b)
            return a;
        if(a < b)
            return b;
        if(a != b)
            return (0.0D / 0.0D);
        long bits = Double.doubleToRawLongBits(a);
        if(bits == 0x8000000000000000L)
            return b;
        else
            return a;
    }

    public static double hypot(double x, double y)
    {
        if(Double.isInfinite(x) || Double.isInfinite(y))
            return (1.0D / 0.0D);
        if(Double.isNaN(x) || Double.isNaN(y))
            return (0.0D / 0.0D);
        int expX = getExponent(x);
        int expY = getExponent(y);
        if(expX > expY + 27)
            return abs(x);
        if(expY > expX + 27)
        {
            return abs(y);
        } else
        {
            int middleExp = (expX + expY) / 2;
            double scaledX = scalb(x, -middleExp);
            double scaledY = scalb(y, -middleExp);
            double scaledH = sqrt(scaledX * scaledX + scaledY * scaledY);
            return scalb(scaledH, middleExp);
        }
    }

    public static double IEEEremainder(double dividend, double divisor)
    {
        return StrictMath.IEEEremainder(dividend, divisor);
    }

    public static int toIntExact(long n)
        throws MathArithmeticException
    {
        if(n < 0xffffffff80000000L || n > 0x7fffffffL)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        else
            return (int)n;
    }

    public static int incrementExact(int n)
        throws MathArithmeticException
    {
        if(n == 0x7fffffff)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] {
                Integer.valueOf(n), Integer.valueOf(1)
            });
        else
            return n + 1;
    }

    public static long incrementExact(long n)
        throws MathArithmeticException
    {
        if(n == 0x7fffffffffffffffL)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] {
                Long.valueOf(n), Integer.valueOf(1)
            });
        else
            return n + 1L;
    }

    public static int decrementExact(int n)
        throws MathArithmeticException
    {
        if(n == 0x80000000)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] {
                Integer.valueOf(n), Integer.valueOf(1)
            });
        else
            return n - 1;
    }

    public static long decrementExact(long n)
        throws MathArithmeticException
    {
        if(n == 0x8000000000000000L)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] {
                Long.valueOf(n), Integer.valueOf(1)
            });
        else
            return n - 1L;
    }

    public static int addExact(int a, int b)
        throws MathArithmeticException
    {
        int sum = a + b;
        if((a ^ b) >= 0 && (sum ^ b) < 0)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] {
                Integer.valueOf(a), Integer.valueOf(b)
            });
        else
            return sum;
    }

    public static long addExact(long a, long b)
        throws MathArithmeticException
    {
        long sum = a + b;
        if((a ^ b) >= 0L && (sum ^ b) < 0L)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] {
                Long.valueOf(a), Long.valueOf(b)
            });
        else
            return sum;
    }

    public static int subtractExact(int a, int b)
    {
        int sub = a - b;
        if((a ^ b) < 0 && (sub ^ b) >= 0)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] {
                Integer.valueOf(a), Integer.valueOf(b)
            });
        else
            return sub;
    }

    public static long subtractExact(long a, long b)
    {
        long sub = a - b;
        if((a ^ b) < 0L && (sub ^ b) >= 0L)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] {
                Long.valueOf(a), Long.valueOf(b)
            });
        else
            return sub;
    }

    public static int multiplyExact(int a, int b)
    {
        if(b > 0 && (a > 0x7fffffff / b || a < 0x80000000 / b) || b < -1 && (a > 0x80000000 / b || a < 0x7fffffff / b) || b == -1 && a == 0x80000000)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_MULTIPLICATION, new Object[] {
                Integer.valueOf(a), Integer.valueOf(b)
            });
        else
            return a * b;
    }

    public static long multiplyExact(long a, long b)
    {
        if(b > 0L && (a > 0x7fffffffffffffffL / b || a < 0x8000000000000000L / b) || b < -1L && (a > 0x8000000000000000L / b || a < 0x7fffffffffffffffL / b) || b == -1L && a == 0x8000000000000000L)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_MULTIPLICATION, new Object[] {
                Long.valueOf(a), Long.valueOf(b)
            });
        else
            return a * b;
    }

    public static int floorDiv(int a, int b)
        throws MathArithmeticException
    {
        if(b == 0)
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        int m = a % b;
        if((a ^ b) >= 0 || m == 0)
            return a / b;
        else
            return a / b - 1;
    }

    public static long floorDiv(long a, long b)
        throws MathArithmeticException
    {
        if(b == 0L)
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        long m = a % b;
        if((a ^ b) >= 0L || m == 0L)
            return a / b;
        else
            return a / b - 1L;
    }

    public static int floorMod(int a, int b)
        throws MathArithmeticException
    {
        if(b == 0)
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        int m = a % b;
        if((a ^ b) >= 0 || m == 0)
            return m;
        else
            return b + m;
    }

    public static long floorMod(long a, long b)
    {
        if(b == 0L)
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        long m = a % b;
        if((a ^ b) >= 0L || m == 0L)
            return m;
        else
            return b + m;
    }

    public static double copySign(double magnitude, double sign)
    {
        long m = Double.doubleToRawLongBits(magnitude);
        long s = Double.doubleToRawLongBits(sign);
        if((m ^ s) >= 0L)
            return magnitude;
        else
            return -magnitude;
    }

    public static float copySign(float magnitude, float sign)
    {
        int m = Float.floatToRawIntBits(magnitude);
        int s = Float.floatToRawIntBits(sign);
        if((m ^ s) >= 0)
            return magnitude;
        else
            return -magnitude;
    }

    public static int getExponent(double d)
    {
        return (int)(Double.doubleToRawLongBits(d) >>> 52 & 2047L) - 1023;
    }

    public static int getExponent(float f)
    {
        return (Float.floatToRawIntBits(f) >>> 23 & 0xff) - 127;
    }

    public static void main(String a[])
    {
        java.io.PrintStream out = System.out;
        FastMathCalc.printarray(out, "EXP_INT_TABLE_A", 1500, ExpIntTable.EXP_INT_TABLE_A);
        FastMathCalc.printarray(out, "EXP_INT_TABLE_B", 1500, ExpIntTable.EXP_INT_TABLE_B);
        FastMathCalc.printarray(out, "EXP_FRAC_TABLE_A", 1025, ExpFracTable.EXP_FRAC_TABLE_A);
        FastMathCalc.printarray(out, "EXP_FRAC_TABLE_B", 1025, ExpFracTable.EXP_FRAC_TABLE_B);
        FastMathCalc.printarray(out, "LN_MANT", 1024, lnMant.LN_MANT);
        FastMathCalc.printarray(out, "SINE_TABLE_A", 14, SINE_TABLE_A);
        FastMathCalc.printarray(out, "SINE_TABLE_B", 14, SINE_TABLE_B);
        FastMathCalc.printarray(out, "COSINE_TABLE_A", 14, COSINE_TABLE_A);
        FastMathCalc.printarray(out, "COSINE_TABLE_B", 14, COSINE_TABLE_B);
        FastMathCalc.printarray(out, "TANGENT_TABLE_A", 14, TANGENT_TABLE_A);
        FastMathCalc.printarray(out, "TANGENT_TABLE_B", 14, TANGENT_TABLE_B);
    }

    public static final double PI = 3.1415926535897931D;
    public static final double E = 2.7182818284590451D;
    static final int EXP_INT_TABLE_MAX_INDEX = 750;
    static final int EXP_INT_TABLE_LEN = 1500;
    static final int LN_MANT_LEN = 1024;
    static final int EXP_FRAC_TABLE_LEN = 1025;
    private static final double LOG_MAX_VALUE = StrictMath.log(1.7976931348623157E+308D);
    private static final boolean RECOMPUTE_TABLES_AT_RUNTIME = false;
    private static final double LN_2_A = 0.69314706325531006D;
    private static final double LN_2_B = 1.1730463525082348E-007D;
    private static final double LN_QUICK_COEF[][] = {
        {
            1.0D, 5.6691840795249998E-024D
        }, {
            -0.25D, -0.25D
        }, {
            0.33333331346511841D, 1.986821492305628E-008D
        }, {
            -0.25D, -6.6635428936240213E-014D
        }, {
            0.19999998807907104D, 1.1921056801463227E-008D
        }, {
            -0.1666666567325592D, -7.8004145929733987E-009D
        }, {
            0.1428571343421936D, 5.6500070869200874E-009D
        }, {
            -0.12502530217170715D, -7.4432134560186601E-011D
        }, {
            0.11113807559013367D, 9.2195446137626918E-009D
        }
    };
    private static final double LN_HI_PREC_COEF[][] = {
        {
            1.0D, -6.0321746445090638E-023D
        }, {
            -0.25D, -0.25D
        }, {
            0.33333331346511841D, 1.9868161777724352E-008D
        }, {
            -0.24999997019767761D, -2.9570072097501049E-008D
        }, {
            0.19999954104423523D, 1.5830993332061267E-010D
        }, {
            -0.16624879837036133D, -2.6033824355191673E-008D
        }
    };
    private static final int SINE_TABLE_LEN = 14;
    private static final double SINE_TABLE_A[] = {
        0.0D, 0.12467473745346069D, 0.24740394949913025D, 0.36627250909805298D, 0.47942554950714111D, 0.58509731292724609D, 0.68163871765136719D, 0.76754355430603027D, 0.84147095680236816D, 0.90226757526397705D, 
        0.94898462295532227D, 0.98089301586151123D, 0.99749493598937988D, 0.99853134155273438D
    };
    private static final double SINE_TABLE_B[] = {
        0.0D, -4.0682330034019319E-009D, 9.7553926805734116E-009D, 1.9987994582857286E-008D, -1.0902938113007961E-008D, -3.9986783938944604E-008D, 4.2371966979233197E-008D, -5.2070003233802918E-008D, 2.8005528342590001E-008D, 1.8835118112137151E-008D, 
        -3.5997360512765566E-009D, 4.1161644465619623E-008D, 5.0614674548127384E-008D, -1.0129027912496858E-009D
    };
    private static final double COSINE_TABLE_A[] = {
        1.0D, 0.99219763278961182D, 0.96891236305236816D, 0.93050765991210938D, 0.87758255004882813D, 0.81096315383911133D, 0.73168885707855225D, 0.64099681377410889D, 0.54030227661132813D, 0.43117654323577881D, 
        0.31532233953475952D, 0.19454771280288696D, 0.070737197995185852D, -0.054177135229110718D
    };
    private static final double COSINE_TABLE_B[] = {
        0.0D, 3.4439717236742845E-008D, 5.8658276620082093E-008D, -3.7999795083850525E-008D, 1.184154459111628E-008D, -3.4333893425935498E-008D, 1.1795268640216787E-008D, 4.4389216243637808E-008D, 2.9256811592400931E-008D, -2.6437112632041807E-008D, 
        2.2860509143963117E-008D, -4.813899778443457E-009D, 3.6725170580355583E-009D, 2.0217439756338078E-010D
    };
    private static final double TANGENT_TABLE_A[] = {
        0.0D, 0.12565514445304871D, 0.25534194707870483D, 0.39362657070159912D, 0.5463024377822876D, 0.72148442268371582D, 0.93159651756286621D, 1.1974215507507324D, 1.5574076175689697D, 2.0925712585449219D, 
        3.0095696449279785D, 5.0419149398803711D, 14.101419448852539D, -18.430862426757813D
    };
    private static final double TANGENT_TABLE_B[] = {
        0.0D, -7.8779177382620066E-009D, -2.5857668567479893E-008D, 5.2240336371356666E-009D, 5.2061502915598928E-008D, 1.8307188599677033E-008D, -5.7618793749770706E-008D, 7.8483615550464236E-008D, 1.0708593250394448E-007D, 1.7827257129423813E-008D, 
        2.8934852772532859E-008D, 3.1660099222737955E-007D, 4.983191803254889E-007D, -3.3561181008405709E-007D
    };
    private static final long RECIP_2PI[] = {
        0x28be60db9391054aL, 0x7f09d5f47d4d3770L, 0x36d8a5664f10e410L, 0x7f9458eaf7aef158L, 0x6dc91b8e909374b8L, 0x1924bba82746487L, 0x3f877ac72c4a69cfL, 0xba208d7d4baed121L, 0x3a671c09ad17df90L, 0x4e64758e60d4ce7dL, 
        0x272117e2ef7e4a0eL, 0xc7fe25fff7816603L, 0xfbcbc462d6829b47L, 0xdb4d9fb3c9f2c26dL, 0xd3d18fd9a797fa8bL, 0x5d49eeb1faf97c5eL, 0xcf41ce7de294a4baL, 0x9afed7ec00000000L
    };
    private static final long PI_O_4_BITS[] = {
        0xc90fdaa22168c234L, 0xc4c6628b80dc1cd1L
    };
    private static final double EIGHTHS[] = {
        0.0D, 0.125D, 0.25D, 0.375D, 0.5D, 0.625D, 0.75D, 0.875D, 1.0D, 1.125D, 
        1.25D, 1.375D, 1.5D, 1.625D
    };
    private static final double CBRTTWO[] = {
        0.6299605249474366D, 0.79370052598409979D, 1.0D, 1.2599210498948732D, 1.5874010519681994D
    };
    private static final long HEX_40000000 = 0x40000000L;
    private static final long MASK_30BITS = 0xffffffffc0000000L;
    private static final int MASK_NON_SIGN_INT = 0x7fffffff;
    private static final long MASK_NON_SIGN_LONG = 0x7fffffffffffffffL;
    private static final double TWO_POWER_52 = 4503599627370496D;
    private static final double TWO_POWER_53 = 9007199254740992D;
    private static final double F_1_3 = 0.33333333333333331D;
    private static final double F_1_5 = 0.20000000000000001D;
    private static final double F_1_7 = 0.14285714285714285D;
    private static final double F_1_9 = 0.1111111111111111D;
    private static final double F_1_11 = 0.090909090909090912D;
    private static final double F_1_13 = 0.076923076923076927D;
    private static final double F_1_15 = 0.066666666666666666D;
    private static final double F_1_17 = 0.058823529411764705D;
    private static final double F_3_4 = 0.75D;
    private static final double F_15_16 = 0.9375D;
    private static final double F_13_14 = 0.9285714285714286D;
    private static final double F_11_12 = 0.91666666666666663D;
    private static final double F_9_10 = 0.90000000000000002D;
    private static final double F_7_8 = 0.875D;
    private static final double F_5_6 = 0.83333333333333337D;
    private static final double F_1_2 = 0.5D;
    private static final double F_1_4 = 0.25D;

}
