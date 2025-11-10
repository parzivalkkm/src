// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BesselJ.java

package org.apache.commons.math3.special;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.special:
//            Gamma

public class BesselJ
    implements UnivariateFunction
{
    public static class BesselJResult
    {

        public double[] getVals()
        {
            return MathArrays.copyOf(vals, vals.length);
        }

        public int getnVals()
        {
            return nVals;
        }

        private final double vals[];
        private final int nVals;



        public BesselJResult(double b[], int n)
        {
            vals = MathArrays.copyOf(b, b.length);
            nVals = n;
        }
    }


    public BesselJ(double order)
    {
        this.order = order;
    }

    public double value(double x)
        throws MathIllegalArgumentException, ConvergenceException
    {
        return value(order, x);
    }

    public static double value(double order, double x)
        throws MathIllegalArgumentException, ConvergenceException
    {
        int n = (int)order;
        double alpha = order - (double)n;
        int nb = n + 1;
        BesselJResult res = rjBesl(x, alpha, nb);
        if(res.nVals >= nb)
            return res.vals[n];
        if(res.nVals < 0)
            throw new MathIllegalArgumentException(LocalizedFormats.BESSEL_FUNCTION_BAD_ARGUMENT, new Object[] {
                Double.valueOf(order), Double.valueOf(x)
            });
        if(FastMath.abs(res.vals[res.nVals - 1]) < 1E-100D)
            return res.vals[n];
        else
            throw new ConvergenceException(LocalizedFormats.BESSEL_FUNCTION_FAILED_CONVERGENCE, new Object[] {
                Double.valueOf(order), Double.valueOf(x)
            });
    }

    public static BesselJResult rjBesl(double x, double alpha, int nb)
    {
        double b[] = new double[nb];
        int ncalc = 0;
        double alpem = 0.0D;
        double alp2em = 0.0D;
        int magx = (int)x;
        if(nb > 0 && x >= 0.0D && x <= 10000D && alpha >= 0.0D && alpha < 1.0D)
        {
            ncalc = nb;
            for(int i = 0; i < nb; i++)
                b[i] = 0.0D;

            if(x < 0.0001D)
            {
                double tempa = 1.0D;
                alpem = 1.0D + alpha;
                double halfx = 0.0D;
                if(x > 8.9000000000000005E-308D)
                    halfx = 0.5D * x;
                if(alpha != 0.0D)
                    tempa = FastMath.pow(halfx, alpha) / (alpha * Gamma.gamma(alpha));
                double tempb = 0.0D;
                if(x + 1.0D > 1.0D)
                    tempb = -halfx * halfx;
                b[0] = tempa + (tempa * tempb) / alpem;
                if(x != 0.0D && b[0] == 0.0D)
                    ncalc = 0;
                if(nb != 1)
                    if(x <= 0.0D)
                    {
                        for(int n = 1; n < nb; n++)
                            b[n] = 0.0D;

                    } else
                    {
                        double tempc = halfx;
                        double tover = tempb == 0.0D ? 1.7800000000000001E-307D / x : 8.9000000000000005E-308D / tempb;
                        for(int n = 1; n < nb; n++)
                        {
                            tempa /= alpem;
                            alpem++;
                            tempa *= tempc;
                            if(tempa <= tover * alpem)
                                tempa = 0.0D;
                            b[n] = tempa + (tempa * tempb) / alpem;
                            if(b[n] == 0.0D && ncalc > n)
                                ncalc = n;
                        }

                    }
            } else
            if(x > 25D && nb <= magx + 1)
            {
                double xc = FastMath.sqrt(0.63661977236758138D / x);
                double mul = 0.125D / x;
                double xin = mul * mul;
                int m = 0;
                if(x >= 130D)
                    m = 4;
                else
                if(x >= 35D)
                    m = 8;
                else
                    m = 11;
                double xm = 4D * (double)m;
                double t = (int)(x / 6.2831853071795862D + 0.5D);
                double z = x - t * 6.28125D - t * 0.001935307179586477D - (alpha + 0.5D) / 0.63661977236758138D;
                double vsin = FastMath.sin(z);
                double vcos = FastMath.cos(z);
                double gnu = 2D * alpha;
                for(int i = 1; i <= 2; i++)
                {
                    double s = (xm - 1.0D - gnu) * ((xm - 1.0D) + gnu) * xin * 0.5D;
                    t = (gnu - (xm - 3D)) * (gnu + (xm - 3D));
                    double capp = (s * t) / FACT[2 * m];
                    double t1 = (gnu - (xm + 1.0D)) * (gnu + (xm + 1.0D));
                    double capq = (s * t1) / FACT[2 * m + 1];
                    double xk = xm;
                    int k = 2 * m;
                    t1 = t;
                    for(int j = 2; j <= m; j++)
                    {
                        xk -= 4D;
                        s = (xk - 1.0D - gnu) * ((xk - 1.0D) + gnu);
                        t = (gnu - (xk - 3D)) * (gnu + (xk - 3D));
                        capp = (capp + 1.0D / FACT[k - 2]) * s * t * xin;
                        capq = (capq + 1.0D / FACT[k - 1]) * s * t1 * xin;
                        k -= 2;
                        t1 = t;
                    }

                    capp++;
                    capq = (capq + 1.0D) * (gnu * gnu - 1.0D) * (0.125D / x);
                    b[i - 1] = xc * (capp * vcos - capq * vsin);
                    if(nb == 1)
                        return new BesselJResult(MathArrays.copyOf(b, b.length), ncalc);
                    t = vsin;
                    vsin = -vcos;
                    vcos = t;
                    gnu += 2D;
                }

                if(nb > 2)
                {
                    gnu = 2D * alpha + 2D;
                    for(int j = 2; j < nb; j++)
                    {
                        b[j] = (gnu * b[j - 1]) / x - b[j - 2];
                        gnu += 2D;
                    }

                }
            } else
            {
                int nbmx = nb - magx;
                int n = magx + 1;
                int nstart = 0;
                int nend = 0;
                double en = 2D * ((double)n + alpha);
                double plast = 1.0D;
                double p = en / x;
                double test = 20000000000000000D;
                boolean readyToInitialize = false;
                double tempb;
                if(nbmx >= 3)
                {
                    double tover = 1E+292D;
                    nstart = magx + 2;
                    nend = nb - 1;
                    en = 2D * ((double)(nstart - 1) + alpha);
                    int k = nstart;
                    do
                    {
                        if(k > nend)
                            break;
                        n = k;
                        en += 2D;
                        double pold = plast;
                        plast = p;
                        p = (en * plast) / x - pold;
                        if(p > tover)
                        {
                            tover = 1E+308D;
                            p /= tover;
                            plast /= tover;
                            double psave = p;
                            double psavel = plast;
                            nstart = n + 1;
                            do
                            {
                                n++;
                                en += 2D;
                                pold = plast;
                                plast = p;
                                p = (en * plast) / x - pold;
                            } while(p <= 1.0D);
                            tempb = en / x;
                            test = pold * plast * (0.5D - 0.5D / (tempb * tempb));
                            test /= 10000000000000000D;
                            p = plast * tover;
                            n--;
                            en -= 2D;
                            nend = FastMath.min(nb, n);
                            int l = nstart;
                            do
                            {
                                if(l > nend)
                                    break;
                                pold = psavel;
                                psavel = psave;
                                psave = (en * psavel) / x - pold;
                                if(psave * psavel > test)
                                {
                                    ncalc = l - 1;
                                    readyToInitialize = true;
                                    break;
                                }
                                l++;
                            } while(true);
                            ncalc = nend;
                            readyToInitialize = true;
                            break;
                        }
                        k++;
                    } while(true);
                    if(!readyToInitialize)
                    {
                        n = nend;
                        en = 2D * ((double)n + alpha);
                        test = FastMath.max(test, FastMath.sqrt(plast * 10000000000000000D) * FastMath.sqrt(2D * p));
                    }
                }
                if(!readyToInitialize)
                    do
                    {
                        n++;
                        en += 2D;
                        double pold = plast;
                        plast = p;
                        p = (en * plast) / x - pold;
                    } while(p < test);
                n++;
                en += 2D;
                tempb = 0.0D;
                double tempa = 1.0D / p;
                int m = 2 * n - 4 * (n / 2);
                double sum = 0.0D;
                double em = n / 2;
                alpem = (em - 1.0D) + alpha;
                alp2em = 2D * em + alpha;
                if(m != 0)
                    sum = (tempa * alpem * alp2em) / em;
                nend = n - nb;
                boolean readyToNormalize = false;
                boolean calculatedB0 = false;
                for(int l = 1; l <= nend; l++)
                {
                    n--;
                    en -= 2D;
                    double tempc = tempb;
                    tempb = tempa;
                    tempa = (en * tempb) / x - tempc;
                    m = 2 - m;
                    if(m == 0)
                        continue;
                    em--;
                    alp2em = 2D * em + alpha;
                    if(n == 1)
                        break;
                    alpem = (em - 1.0D) + alpha;
                    if(alpem == 0.0D)
                        alpem = 1.0D;
                    sum = ((sum + tempa * alp2em) * alpem) / em;
                }

                b[n - 1] = tempa;
                if(nend >= 0)
                    if(nb <= 1)
                    {
                        alp2em = alpha;
                        if(alpha + 1.0D == 1.0D)
                            alp2em = 1.0D;
                        sum += b[0] * alp2em;
                        readyToNormalize = true;
                    } else
                    {
                        n--;
                        en -= 2D;
                        b[n - 1] = (en * tempa) / x - tempb;
                        if(n == 1)
                        {
                            calculatedB0 = true;
                        } else
                        {
                            m = 2 - m;
                            if(m != 0)
                            {
                                em--;
                                alp2em = 2D * em + alpha;
                                alpem = (em - 1.0D) + alpha;
                                if(alpem == 0.0D)
                                    alpem = 1.0D;
                                sum = ((sum + b[n - 1] * alp2em) * alpem) / em;
                            }
                        }
                    }
                if(!readyToNormalize && !calculatedB0)
                {
                    nend = n - 2;
                    if(nend != 0)
                    {
                        for(int l = 1; l <= nend; l++)
                        {
                            n--;
                            en -= 2D;
                            b[n - 1] = (en * b[n]) / x - b[n + 1];
                            m = 2 - m;
                            if(m == 0)
                                continue;
                            em--;
                            alp2em = 2D * em + alpha;
                            alpem = (em - 1.0D) + alpha;
                            if(alpem == 0.0D)
                                alpem = 1.0D;
                            sum = ((sum + b[n - 1] * alp2em) * alpem) / em;
                        }

                    }
                }
                if(!readyToNormalize)
                {
                    if(!calculatedB0)
                        b[0] = (2D * (alpha + 1.0D) * b[1]) / x - b[2];
                    em--;
                    alp2em = 2D * em + alpha;
                    if(alp2em == 0.0D)
                        alp2em = 1.0D;
                    sum += b[0] * alp2em;
                }
                if(FastMath.abs(alpha) > 9.9999999999999998E-017D)
                    sum *= Gamma.gamma(alpha) * FastMath.pow(x * 0.5D, -alpha);
                tempa = 8.9000000000000005E-308D;
                if(sum > 1.0D)
                    tempa *= sum;
                for(n = 0; n < nb; n++)
                {
                    if(FastMath.abs(b[n]) < tempa)
                        b[n] = 0.0D;
                    b[n] /= sum;
                }

            }
        } else
        {
            if(b.length > 0)
                b[0] = 0.0D;
            ncalc = FastMath.min(nb, 0) - 1;
        }
        return new BesselJResult(MathArrays.copyOf(b, b.length), ncalc);
    }

    private static final double PI2 = 0.63661977236758138D;
    private static final double TOWPI1 = 6.28125D;
    private static final double TWOPI2 = 0.001935307179586477D;
    private static final double TWOPI = 6.2831853071795862D;
    private static final double ENTEN = 1E+308D;
    private static final double ENSIG = 10000000000000000D;
    private static final double RTNSIG = 0.0001D;
    private static final double ENMTEN = 8.9000000000000005E-308D;
    private static final double X_MIN = 0D;
    private static final double X_MAX = 10000D;
    private static final double FACT[] = {
        1.0D, 1.0D, 2D, 6D, 24D, 120D, 720D, 5040D, 40320D, 362880D, 
        3628800D, 39916800D, 479001600D, 6227020800D, 87178291200D, 1307674368000D, 20922789888000D, 355687428096000D, 6402373705728000D, 1.21645100408832E+017D, 
        2.43290200817664E+018D, 5.109094217170944E+019D, 1.1240007277776077E+021D, 2.5852016738884978E+022D, 6.2044840173323941E+023D
    };
    private final double order;

}
