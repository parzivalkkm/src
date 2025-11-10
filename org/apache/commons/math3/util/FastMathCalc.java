// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FastMathCalc.java

package org.apache.commons.math3.util;

import java.io.PrintStream;
import org.apache.commons.math3.exception.DimensionMismatchException;

class FastMathCalc
{

    private FastMathCalc()
    {
    }

    private static void buildSinCosTables(double SINE_TABLE_A[], double SINE_TABLE_B[], double COSINE_TABLE_A[], double COSINE_TABLE_B[], int SINE_TABLE_LEN, double TANGENT_TABLE_A[], double TANGENT_TABLE_B[])
    {
        double result[] = new double[2];
        for(int i = 0; i < 7; i++)
        {
            double x = (double)i / 8D;
            slowSin(x, result);
            SINE_TABLE_A[i] = result[0];
            SINE_TABLE_B[i] = result[1];
            slowCos(x, result);
            COSINE_TABLE_A[i] = result[0];
            COSINE_TABLE_B[i] = result[1];
        }

        for(int i = 7; i < SINE_TABLE_LEN; i++)
        {
            double xs[] = new double[2];
            double ys[] = new double[2];
            double as[] = new double[2];
            double bs[] = new double[2];
            double temps[] = new double[2];
            if((i & 1) == 0)
            {
                xs[0] = SINE_TABLE_A[i / 2];
                xs[1] = SINE_TABLE_B[i / 2];
                ys[0] = COSINE_TABLE_A[i / 2];
                ys[1] = COSINE_TABLE_B[i / 2];
                splitMult(xs, ys, result);
                SINE_TABLE_A[i] = result[0] * 2D;
                SINE_TABLE_B[i] = result[1] * 2D;
                splitMult(ys, ys, as);
                splitMult(xs, xs, temps);
                temps[0] = -temps[0];
                temps[1] = -temps[1];
                splitAdd(as, temps, result);
                COSINE_TABLE_A[i] = result[0];
                COSINE_TABLE_B[i] = result[1];
            } else
            {
                xs[0] = SINE_TABLE_A[i / 2];
                xs[1] = SINE_TABLE_B[i / 2];
                ys[0] = COSINE_TABLE_A[i / 2];
                ys[1] = COSINE_TABLE_B[i / 2];
                as[0] = SINE_TABLE_A[i / 2 + 1];
                as[1] = SINE_TABLE_B[i / 2 + 1];
                bs[0] = COSINE_TABLE_A[i / 2 + 1];
                bs[1] = COSINE_TABLE_B[i / 2 + 1];
                splitMult(xs, bs, temps);
                splitMult(ys, as, result);
                splitAdd(result, temps, result);
                SINE_TABLE_A[i] = result[0];
                SINE_TABLE_B[i] = result[1];
                splitMult(ys, bs, result);
                splitMult(xs, as, temps);
                temps[0] = -temps[0];
                temps[1] = -temps[1];
                splitAdd(result, temps, result);
                COSINE_TABLE_A[i] = result[0];
                COSINE_TABLE_B[i] = result[1];
            }
        }

        for(int i = 0; i < SINE_TABLE_LEN; i++)
        {
            double xs[] = new double[2];
            double ys[] = new double[2];
            double as[] = new double[2];
            as[0] = COSINE_TABLE_A[i];
            as[1] = COSINE_TABLE_B[i];
            splitReciprocal(as, ys);
            xs[0] = SINE_TABLE_A[i];
            xs[1] = SINE_TABLE_B[i];
            splitMult(xs, ys, as);
            TANGENT_TABLE_A[i] = as[0];
            TANGENT_TABLE_B[i] = as[1];
        }

    }

    static double slowCos(double x, double result[])
    {
        double xs[] = new double[2];
        double ys[] = new double[2];
        double facts[] = new double[2];
        double as[] = new double[2];
        split(x, xs);
        ys[0] = ys[1] = 0.0D;
        for(int i = FACT.length - 1; i >= 0; i--)
        {
            splitMult(xs, ys, as);
            ys[0] = as[0];
            ys[1] = as[1];
            if((i & 1) != 0)
                continue;
            split(FACT[i], as);
            splitReciprocal(as, facts);
            if((i & 2) != 0)
            {
                facts[0] = -facts[0];
                facts[1] = -facts[1];
            }
            splitAdd(ys, facts, as);
            ys[0] = as[0];
            ys[1] = as[1];
        }

        if(result != null)
        {
            result[0] = ys[0];
            result[1] = ys[1];
        }
        return ys[0] + ys[1];
    }

    static double slowSin(double x, double result[])
    {
        double xs[] = new double[2];
        double ys[] = new double[2];
        double facts[] = new double[2];
        double as[] = new double[2];
        split(x, xs);
        ys[0] = ys[1] = 0.0D;
        for(int i = FACT.length - 1; i >= 0; i--)
        {
            splitMult(xs, ys, as);
            ys[0] = as[0];
            ys[1] = as[1];
            if((i & 1) == 0)
                continue;
            split(FACT[i], as);
            splitReciprocal(as, facts);
            if((i & 2) != 0)
            {
                facts[0] = -facts[0];
                facts[1] = -facts[1];
            }
            splitAdd(ys, facts, as);
            ys[0] = as[0];
            ys[1] = as[1];
        }

        if(result != null)
        {
            result[0] = ys[0];
            result[1] = ys[1];
        }
        return ys[0] + ys[1];
    }

    static double slowexp(double x, double result[])
    {
        double xs[] = new double[2];
        double ys[] = new double[2];
        double facts[] = new double[2];
        double as[] = new double[2];
        split(x, xs);
        ys[0] = ys[1] = 0.0D;
        for(int i = FACT.length - 1; i >= 0; i--)
        {
            splitMult(xs, ys, as);
            ys[0] = as[0];
            ys[1] = as[1];
            split(FACT[i], as);
            splitReciprocal(as, facts);
            splitAdd(ys, facts, as);
            ys[0] = as[0];
            ys[1] = as[1];
        }

        if(result != null)
        {
            result[0] = ys[0];
            result[1] = ys[1];
        }
        return ys[0] + ys[1];
    }

    private static void split(double d, double split[])
    {
        if(d < 7.9999999999999997E+298D && d > -7.9999999999999997E+298D)
        {
            double a = d * 1073741824D;
            split[0] = (d + a) - a;
            split[1] = d - split[0];
        } else
        {
            double a = d * 9.3132257461547852E-010D;
            split[0] = ((d + a) - d) * 1073741824D;
            split[1] = d - split[0];
        }
    }

    private static void resplit(double a[])
    {
        double c = a[0] + a[1];
        double d = -(c - a[0] - a[1]);
        if(c < 7.9999999999999997E+298D && c > -7.9999999999999997E+298D)
        {
            double z = c * 1073741824D;
            a[0] = (c + z) - z;
            a[1] = (c - a[0]) + d;
        } else
        {
            double z = c * 9.3132257461547852E-010D;
            a[0] = ((c + z) - c) * 1073741824D;
            a[1] = (c - a[0]) + d;
        }
    }

    private static void splitMult(double a[], double b[], double ans[])
    {
        ans[0] = a[0] * b[0];
        ans[1] = a[0] * b[1] + a[1] * b[0] + a[1] * b[1];
        resplit(ans);
    }

    private static void splitAdd(double a[], double b[], double ans[])
    {
        ans[0] = a[0] + b[0];
        ans[1] = a[1] + b[1];
        resplit(ans);
    }

    static void splitReciprocal(double in[], double result[])
    {
        double b = 2.384185791015625E-007D;
        double a = 0.9999997615814209D;
        if(in[0] == 0.0D)
        {
            in[0] = in[1];
            in[1] = 0.0D;
        }
        result[0] = 0.9999997615814209D / in[0];
        result[1] = (2.384185791015625E-007D * in[0] - 0.9999997615814209D * in[1]) / (in[0] * in[0] + in[0] * in[1]);
        if(result[1] != result[1])
            result[1] = 0.0D;
        resplit(result);
        for(int i = 0; i < 2; i++)
        {
            double err = 1.0D - result[0] * in[0] - result[0] * in[1] - result[1] * in[0] - result[1] * in[1];
            err *= result[0] + result[1];
            result[1] += err;
        }

    }

    private static void quadMult(double a[], double b[], double result[])
    {
        double xs[] = new double[2];
        double ys[] = new double[2];
        double zs[] = new double[2];
        split(a[0], xs);
        split(b[0], ys);
        splitMult(xs, ys, zs);
        result[0] = zs[0];
        result[1] = zs[1];
        split(b[1], ys);
        splitMult(xs, ys, zs);
        double tmp = result[0] + zs[0];
        result[1] -= tmp - result[0] - zs[0];
        result[0] = tmp;
        tmp = result[0] + zs[1];
        result[1] -= tmp - result[0] - zs[1];
        result[0] = tmp;
        split(a[1], xs);
        split(b[0], ys);
        splitMult(xs, ys, zs);
        tmp = result[0] + zs[0];
        result[1] -= tmp - result[0] - zs[0];
        result[0] = tmp;
        tmp = result[0] + zs[1];
        result[1] -= tmp - result[0] - zs[1];
        result[0] = tmp;
        split(a[1], xs);
        split(b[1], ys);
        splitMult(xs, ys, zs);
        tmp = result[0] + zs[0];
        result[1] -= tmp - result[0] - zs[0];
        result[0] = tmp;
        tmp = result[0] + zs[1];
        result[1] -= tmp - result[0] - zs[1];
        result[0] = tmp;
    }

    static double expint(int p, double result[])
    {
        double xs[] = new double[2];
        double as[] = new double[2];
        double ys[] = new double[2];
        xs[0] = 2.7182818284590451D;
        xs[1] = 1.4456468917292502E-016D;
        split(1.0D, ys);
        for(; p > 0; p >>= 1)
        {
            if((p & 1) != 0)
            {
                quadMult(ys, xs, as);
                ys[0] = as[0];
                ys[1] = as[1];
            }
            quadMult(xs, xs, as);
            xs[0] = as[0];
            xs[1] = as[1];
        }

        if(result != null)
        {
            result[0] = ys[0];
            result[1] = ys[1];
            resplit(result);
        }
        return ys[0] + ys[1];
    }

    static double[] slowLog(double xi)
    {
        double x[] = new double[2];
        double x2[] = new double[2];
        double y[] = new double[2];
        double a[] = new double[2];
        split(xi, x);
        x[0]++;
        resplit(x);
        splitReciprocal(x, a);
        x[0] -= 2D;
        resplit(x);
        splitMult(x, a, y);
        x[0] = y[0];
        x[1] = y[1];
        splitMult(x, x, x2);
        y[0] = LN_SPLIT_COEF[LN_SPLIT_COEF.length - 1][0];
        y[1] = LN_SPLIT_COEF[LN_SPLIT_COEF.length - 1][1];
        for(int i = LN_SPLIT_COEF.length - 2; i >= 0; i--)
        {
            splitMult(y, x2, a);
            y[0] = a[0];
            y[1] = a[1];
            splitAdd(y, LN_SPLIT_COEF[i], a);
            y[0] = a[0];
            y[1] = a[1];
        }

        splitMult(y, x, a);
        y[0] = a[0];
        y[1] = a[1];
        return y;
    }

    static void printarray(PrintStream out, String name, int expectedLen, double array2d[][])
    {
        out.println(name);
        checkLen(expectedLen, array2d.length);
        out.println("    { ");
        int i = 0;
        double arr$[][] = array2d;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double array[] = arr$[i$];
            out.print("        {");
            double arr$[] = array;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                double d = arr$[i$];
                out.printf("%-25.25s", new Object[] {
                    format(d)
                });
            }

            out.println((new StringBuilder()).append("}, // ").append(i++).toString());
        }

        out.println("    };");
    }

    static void printarray(PrintStream out, String name, int expectedLen, double array[])
    {
        out.println((new StringBuilder()).append(name).append("=").toString());
        checkLen(expectedLen, array.length);
        out.println("    {");
        double arr$[] = array;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double d = arr$[i$];
            out.printf("        %s%n", new Object[] {
                format(d)
            });
        }

        out.println("    };");
    }

    static String format(double d)
    {
        if(d != d)
            return "Double.NaN,";
        else
            return (new StringBuilder()).append(d < 0.0D ? "" : "+").append(Double.toString(d)).append("d,").toString();
    }

    private static void checkLen(int expectedLen, int actual)
        throws DimensionMismatchException
    {
        if(expectedLen != actual)
            throw new DimensionMismatchException(actual, expectedLen);
        else
            return;
    }

    private static final long HEX_40000000 = 0x40000000L;
    private static final double FACT[] = {
        1.0D, 1.0D, 2D, 6D, 24D, 120D, 720D, 5040D, 40320D, 362880D, 
        3628800D, 39916800D, 479001600D, 6227020800D, 87178291200D, 1307674368000D, 20922789888000D, 355687428096000D, 6402373705728000D, 1.21645100408832E+017D
    };
    private static final double LN_SPLIT_COEF[][] = {
        {
            2D, 0.0D
        }, {
            0.66666662693023682D, 3.9736429850260626E-008D
        }, {
            0.39999997615814209D, 2.3841857910019882E-008D
        }, {
            0.28571426868438721D, 1.7029898543501842E-008D
        }, {
            0.22222220897674561D, 1.3245471311735498E-008D
        }, {
            0.1818181574344635D, 2.4384203044354907E-008D
        }, {
            0.1538461446762085D, 9.1402600832625045E-009D
        }, {
            0.13333332538604736D, 9.2205902708576648E-009D
        }, {
            0.11764700710773468D, 1.2393345855018391E-008D
        }, {
            0.10526403784751892D, 8.2515450297144077E-009D
        }, {
            0.095223322510719299D, 1.2675934823758863E-008D
        }, {
            0.087136223912239075D, 1.1430250008909141E-008D
        }, {
            0.078422591090202332D, 2.4043079840522991E-009D
        }, {
            0.083718493580818176D, 1.176342548272881E-008D
        }, {
            0.030589580535888672D, 1.2958646899018938E-009D
        }, {
            0.14982303977012634D, 1.225743062930824E-008D
        }
    };
    private static final String TABLE_START_DECL = "    {";
    private static final String TABLE_END_DECL = "    };";

}
