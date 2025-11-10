// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KolmogorovSmirnovTest.java

package org.apache.commons.math3.stat.inference;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import org.apache.commons.math3.distribution.RealDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.fraction.*;
import org.apache.commons.math3.linear.*;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.*;

public class KolmogorovSmirnovTest
{

    public KolmogorovSmirnovTest()
    {
        rng = new Well19937c();
    }

    public KolmogorovSmirnovTest(RandomGenerator rng)
    {
        this.rng = rng;
    }

    public double kolmogorovSmirnovTest(RealDistribution distribution, double data[], boolean exact)
    {
        return 1.0D - cdf(kolmogorovSmirnovStatistic(distribution, data), data.length, exact);
    }

    public double kolmogorovSmirnovStatistic(RealDistribution distribution, double data[])
    {
        checkArray(data);
        int n = data.length;
        double nd = n;
        double dataCopy[] = new double[n];
        System.arraycopy(data, 0, dataCopy, 0, n);
        Arrays.sort(dataCopy);
        double d = 0.0D;
        for(int i = 1; i <= n; i++)
        {
            double yi = distribution.cumulativeProbability(dataCopy[i - 1]);
            double currD = FastMath.max(yi - (double)(i - 1) / nd, (double)i / nd - yi);
            if(currD > d)
                d = currD;
        }

        return d;
    }

    public double kolmogorovSmirnovTest(double x[], double y[], boolean strict)
    {
        long lengthProduct = (long)x.length * (long)y.length;
        if(lengthProduct < 200L)
            return exactP(kolmogorovSmirnovStatistic(x, y), x.length, y.length, strict);
        if(lengthProduct < 10000L)
            return monteCarloP(kolmogorovSmirnovStatistic(x, y), x.length, y.length, strict, 0xf4240);
        else
            return approximateP(kolmogorovSmirnovStatistic(x, y), x.length, y.length);
    }

    public double kolmogorovSmirnovTest(double x[], double y[])
    {
        return kolmogorovSmirnovTest(x, y, true);
    }

    public double kolmogorovSmirnovStatistic(double x[], double y[])
    {
        checkArray(x);
        checkArray(y);
        double sx[] = MathArrays.copyOf(x);
        double sy[] = MathArrays.copyOf(y);
        Arrays.sort(sx);
        Arrays.sort(sy);
        int n = sx.length;
        int m = sy.length;
        double supD = 0.0D;
        for(int i = 0; i < n; i++)
        {
            double cdf_x = ((double)i + 1.0D) / (double)n;
            int yIndex = Arrays.binarySearch(sy, sx[i]);
            double cdf_y = yIndex < 0 ? ((double)(-yIndex) - 1.0D) / (double)m : ((double)yIndex + 1.0D) / (double)m;
            double curD = FastMath.abs(cdf_x - cdf_y);
            if(curD > supD)
                supD = curD;
        }

        for(int i = 0; i < m; i++)
        {
            double cdf_y = ((double)i + 1.0D) / (double)m;
            int xIndex = Arrays.binarySearch(sx, sy[i]);
            double cdf_x = xIndex < 0 ? ((double)(-xIndex) - 1.0D) / (double)n : ((double)xIndex + 1.0D) / (double)n;
            double curD = FastMath.abs(cdf_x - cdf_y);
            if(curD > supD)
                supD = curD;
        }

        return supD;
    }

    public double kolmogorovSmirnovTest(RealDistribution distribution, double data[])
    {
        return kolmogorovSmirnovTest(distribution, data, false);
    }

    public boolean kolmogorovSmirnovTest(RealDistribution distribution, double data[], double alpha)
    {
        if(alpha <= 0.0D || alpha > 0.5D)
            throw new OutOfRangeException(LocalizedFormats.OUT_OF_BOUND_SIGNIFICANCE_LEVEL, Double.valueOf(alpha), Integer.valueOf(0), Double.valueOf(0.5D));
        else
            return kolmogorovSmirnovTest(distribution, data) < alpha;
    }

    public double cdf(double d, int n)
        throws MathArithmeticException
    {
        return cdf(d, n, false);
    }

    public double cdfExact(double d, int n)
        throws MathArithmeticException
    {
        return cdf(d, n, true);
    }

    public double cdf(double d, int n, boolean exact)
        throws MathArithmeticException
    {
        double ninv = 1.0D / (double)n;
        double ninvhalf = 0.5D * ninv;
        if(d <= ninvhalf)
            return 0.0D;
        if(ninvhalf < d && d <= ninv)
        {
            double res = 1.0D;
            double f = 2D * d - ninv;
            for(int i = 1; i <= n; i++)
                res *= (double)i * f;

            return res;
        }
        if(1.0D - ninv <= d && d < 1.0D)
            return 1.0D - 2D * Math.pow(1.0D - d, n);
        if(1.0D <= d)
            return 1.0D;
        if(exact)
            return exactK(d, n);
        if(n <= 140)
            return roundedK(d, n);
        else
            return pelzGood(d, n);
    }

    private double exactK(double d, int n)
        throws MathArithmeticException
    {
        int k = (int)Math.ceil((double)n * d);
        FieldMatrix H = createExactH(d, n);
        FieldMatrix Hpower = H.power(n);
        BigFraction pFrac = (BigFraction)Hpower.getEntry(k - 1, k - 1);
        for(int i = 1; i <= n; i++)
            pFrac = pFrac.multiply(i).divide(n);

        return pFrac.bigDecimalValue(20, 4).doubleValue();
    }

    private double roundedK(double d, int n)
    {
        int k = (int)Math.ceil((double)n * d);
        RealMatrix H = createRoundedH(d, n);
        RealMatrix Hpower = H.power(n);
        double pFrac = Hpower.getEntry(k - 1, k - 1);
        for(int i = 1; i <= n; i++)
            pFrac *= (double)i / (double)n;

        return pFrac;
    }

    public double pelzGood(double d, int n)
    {
        double sqrtN = FastMath.sqrt(n);
        double z = d * sqrtN;
        double z2 = d * d * (double)n;
        double z4 = z2 * z2;
        double z6 = z4 * z2;
        double z8 = z4 * z4;
        double ret = 0.0D;
        double sum = 0.0D;
        double increment = 0.0D;
        double kTerm = 0.0D;
        double z2Term = 9.869604401089358D / (8D * z2);
        int k = 1;
        do
        {
            if(k >= 0x186a0)
                break;
            kTerm = 2 * k - 1;
            increment = FastMath.exp(-z2Term * kTerm * kTerm);
            sum += increment;
            if(increment <= 1E-010D * sum)
                break;
            k++;
        } while(true);
        if(k == 0x186a0)
            throw new TooManyIterationsException(Integer.valueOf(0x186a0));
        ret = (sum * FastMath.sqrt(6.2831853071795862D)) / z;
        double twoZ2 = 2D * z2;
        sum = 0.0D;
        kTerm = 0.0D;
        double kTerm2 = 0.0D;
        k = 0;
        do
        {
            if(k >= 0x186a0)
                break;
            kTerm = (double)k + 0.5D;
            kTerm2 = kTerm * kTerm;
            increment = (9.869604401089358D * kTerm2 - z2) * FastMath.exp((-9.869604401089358D * kTerm2) / twoZ2);
            sum += increment;
            if(FastMath.abs(increment) < 1E-010D * FastMath.abs(sum))
                break;
            k++;
        } while(true);
        if(k == 0x186a0)
            throw new TooManyIterationsException(Integer.valueOf(0x186a0));
        double sqrtHalfPi = FastMath.sqrt(1.5707963267948966D);
        ret += (sum * sqrtHalfPi) / (3D * z4 * sqrtN);
        double z4Term = 2D * z4;
        double z6Term = 6D * z6;
        z2Term = 5D * z2;
        double pi4 = 97.409091034002429D;
        sum = 0.0D;
        kTerm = 0.0D;
        kTerm2 = 0.0D;
        k = 0;
        do
        {
            if(k >= 0x186a0)
                break;
            kTerm = (double)k + 0.5D;
            kTerm2 = kTerm * kTerm;
            increment = (z6Term + z4Term + 9.869604401089358D * (z4Term - z2Term) * kTerm2 + 97.409091034002429D * (1.0D - twoZ2) * kTerm2 * kTerm2) * FastMath.exp((-9.869604401089358D * kTerm2) / twoZ2);
            sum += increment;
            if(FastMath.abs(increment) < 1E-010D * FastMath.abs(sum))
                break;
            k++;
        } while(true);
        if(k == 0x186a0)
            throw new TooManyIterationsException(Integer.valueOf(0x186a0));
        double sum2 = 0.0D;
        kTerm2 = 0.0D;
        k = 1;
        do
        {
            if(k >= 0x186a0)
                break;
            kTerm2 = k * k;
            increment = 9.869604401089358D * kTerm2 * FastMath.exp((-9.869604401089358D * kTerm2) / twoZ2);
            sum2 += increment;
            if(FastMath.abs(increment) < 1E-010D * FastMath.abs(sum2))
                break;
            k++;
        } while(true);
        if(k == 0x186a0)
            throw new TooManyIterationsException(Integer.valueOf(0x186a0));
        ret += (sqrtHalfPi / (double)n) * (sum / (36D * z2 * z2 * z2 * z) - sum2 / (18D * z2 * z));
        double pi6 = 961.38919357530426D;
        sum = 0.0D;
        double kTerm4 = 0.0D;
        double kTerm6 = 0.0D;
        k = 0;
        do
        {
            if(k >= 0x186a0)
                break;
            kTerm = (double)k + 0.5D;
            kTerm2 = kTerm * kTerm;
            kTerm4 = kTerm2 * kTerm2;
            kTerm6 = kTerm4 * kTerm2;
            increment = ((961.38919357530426D * kTerm6 * (5D - 30D * z2) + 97.409091034002429D * kTerm4 * (-60D * z2 + 212D * z4) + 9.869604401089358D * kTerm2 * (135D * z4 - 96D * z6)) - 30D * z6 - 90D * z8) * FastMath.exp((-9.869604401089358D * kTerm2) / twoZ2);
            sum += increment;
            if(FastMath.abs(increment) < 1E-010D * FastMath.abs(sum))
                break;
            k++;
        } while(true);
        if(k == 0x186a0)
            throw new TooManyIterationsException(Integer.valueOf(0x186a0));
        sum2 = 0.0D;
        k = 1;
        do
        {
            if(k >= 0x186a0)
                break;
            kTerm2 = k * k;
            kTerm4 = kTerm2 * kTerm2;
            increment = (-97.409091034002429D * kTerm4 + 29.608813203268074D * kTerm2 * z2) * FastMath.exp((-9.869604401089358D * kTerm2) / twoZ2);
            sum2 += increment;
            if(FastMath.abs(increment) < 1E-010D * FastMath.abs(sum2))
                break;
            k++;
        } while(true);
        if(k == 0x186a0)
            throw new TooManyIterationsException(Integer.valueOf(0x186a0));
        else
            return ret + (sqrtHalfPi / (sqrtN * (double)n)) * (sum / (3240D * z6 * z4) + sum2 / (108D * z6));
    }

    private FieldMatrix createExactH(double d, int n)
        throws NumberIsTooLargeException, FractionConversionException
    {
        int k = (int)Math.ceil((double)n * d);
        int m = 2 * k - 1;
        double hDouble = (double)k - (double)n * d;
        if(hDouble >= 1.0D)
            throw new NumberIsTooLargeException(Double.valueOf(hDouble), Double.valueOf(1.0D), false);
        BigFraction h = null;
        try
        {
            h = new BigFraction(hDouble, 9.9999999999999995E-021D, 10000);
        }
        catch(FractionConversionException e1)
        {
            try
            {
                h = new BigFraction(hDouble, 1E-010D, 10000);
            }
            catch(FractionConversionException e2)
            {
                h = new BigFraction(hDouble, 1.0000000000000001E-005D, 10000);
            }
        }
        BigFraction Hdata[][] = new BigFraction[m][m];
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < m; j++)
                if((i - j) + 1 < 0)
                    Hdata[i][j] = BigFraction.ZERO;
                else
                    Hdata[i][j] = BigFraction.ONE;

        }

        BigFraction hPowers[] = new BigFraction[m];
        hPowers[0] = h;
        for(int i = 1; i < m; i++)
            hPowers[i] = h.multiply(hPowers[i - 1]);

        for(int i = 0; i < m; i++)
        {
            Hdata[i][0] = Hdata[i][0].subtract(hPowers[i]);
            Hdata[m - 1][i] = Hdata[m - 1][i].subtract(hPowers[m - i - 1]);
        }

        if(h.compareTo(BigFraction.ONE_HALF) == 1)
            Hdata[m - 1][0] = Hdata[m - 1][0].add(h.multiply(2).subtract(1).pow(m));
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < i + 1; j++)
            {
                if((i - j) + 1 <= 0)
                    continue;
                for(int g = 2; g <= (i - j) + 1; g++)
                    Hdata[i][j] = Hdata[i][j].divide(g);

            }

        }

        return new Array2DRowFieldMatrix(BigFractionField.getInstance(), Hdata);
    }

    private RealMatrix createRoundedH(double d, int n)
        throws NumberIsTooLargeException
    {
        int k = (int)Math.ceil((double)n * d);
        int m = 2 * k - 1;
        double h = (double)k - (double)n * d;
        if(h >= 1.0D)
            throw new NumberIsTooLargeException(Double.valueOf(h), Double.valueOf(1.0D), false);
        double Hdata[][] = new double[m][m];
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < m; j++)
                if((i - j) + 1 < 0)
                    Hdata[i][j] = 0.0D;
                else
                    Hdata[i][j] = 1.0D;

        }

        double hPowers[] = new double[m];
        hPowers[0] = h;
        for(int i = 1; i < m; i++)
            hPowers[i] = h * hPowers[i - 1];

        for(int i = 0; i < m; i++)
        {
            Hdata[i][0] = Hdata[i][0] - hPowers[i];
            Hdata[m - 1][i] -= hPowers[m - i - 1];
        }

        if(Double.compare(h, 0.5D) > 0)
            Hdata[m - 1][0] += FastMath.pow(2D * h - 1.0D, m);
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < i + 1; j++)
            {
                if((i - j) + 1 <= 0)
                    continue;
                for(int g = 2; g <= (i - j) + 1; g++)
                    Hdata[i][j] /= g;

            }

        }

        return MatrixUtils.createRealMatrix(Hdata);
    }

    private void checkArray(double array[])
    {
        if(array == null)
            throw new NullArgumentException(LocalizedFormats.NULL_NOT_ALLOWED, new Object[0]);
        if(array.length < 2)
            throw new InsufficientDataException(LocalizedFormats.INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE, new Object[] {
                Integer.valueOf(array.length), Integer.valueOf(2)
            });
        else
            return;
    }

    public double ksSum(double t, double tolerance, int maxIterations)
    {
        double x = -2D * t * t;
        int sign = -1;
        long i = 1L;
        double partialSum = 0.5D;
        for(double delta = 1.0D; delta > tolerance && i < (long)maxIterations; i++)
        {
            delta = FastMath.exp(x * (double)i * (double)i);
            partialSum += (double)sign * delta;
            sign *= -1;
        }

        if(i == (long)maxIterations)
            throw new TooManyIterationsException(Integer.valueOf(maxIterations));
        else
            return partialSum * 2D;
    }

    public double exactP(double d, int n, int m, boolean strict)
    {
        Iterator combinationsIterator = CombinatoricsUtils.combinationsIterator(n + m, n);
        long tail = 0L;
        double nSet[] = new double[n];
        double mSet[] = new double[m];
        do
        {
            if(!combinationsIterator.hasNext())
                break;
            int nSetI[] = (int[])combinationsIterator.next();
            int j = 0;
            int k = 0;
            for(int i = 0; i < n + m; i++)
                if(j < n && nSetI[j] == i)
                    nSet[j++] = i;
                else
                    mSet[k++] = i;

            double curD = kolmogorovSmirnovStatistic(nSet, mSet);
            if(curD > d)
                tail++;
            else
            if(curD == d && !strict)
                tail++;
        } while(true);
        return (double)tail / (double)CombinatoricsUtils.binomialCoefficient(n + m, n);
    }

    public double approximateP(double d, int n, int m)
    {
        double dm = m;
        double dn = n;
        return 1.0D - ksSum(d * FastMath.sqrt((dm * dn) / (dm + dn)), 9.9999999999999995E-021D, 0x186a0);
    }

    public double monteCarloP(double d, int n, int m, boolean strict, int iterations)
    {
        int nPlusMSet[] = MathArrays.natural(m + n);
        double nSet[] = new double[n];
        double mSet[] = new double[m];
        int tail = 0;
        for(int i = 0; i < iterations; i++)
        {
            copyPartition(nSet, mSet, nPlusMSet, n, m);
            double curD = kolmogorovSmirnovStatistic(nSet, mSet);
            if(curD > d)
                tail++;
            else
            if(curD == d && !strict)
                tail++;
            MathArrays.shuffle(nPlusMSet, rng);
            Arrays.sort(nPlusMSet, 0, n);
        }

        return (double)tail / (double)iterations;
    }

    private void copyPartition(double nSet[], double mSet[], int nSetI[], int n, int m)
    {
        int j = 0;
        int k = 0;
        for(int i = 0; i < n + m; i++)
            if(j < n && nSetI[j] == i)
                nSet[j++] = i;
            else
                mSet[k++] = i;

    }

    protected static final int MAXIMUM_PARTIAL_SUM_COUNT = 0x186a0;
    protected static final double KS_SUM_CAUCHY_CRITERION = 9.9999999999999995E-021D;
    protected static final double PG_SUM_RELATIVE_ERROR = 1E-010D;
    protected static final int SMALL_SAMPLE_PRODUCT = 200;
    protected static final int LARGE_SAMPLE_PRODUCT = 10000;
    protected static final int MONTE_CARLO_ITERATIONS = 0xf4240;
    private final RandomGenerator rng;
}
