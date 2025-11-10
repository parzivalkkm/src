// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CombinatoricsUtils.java

package org.apache.commons.math3.util;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.util:
//            Combinations, ArithmeticUtils, FastMath

public final class CombinatoricsUtils
{

    private CombinatoricsUtils()
    {
    }

    public static long binomialCoefficient(int n, int k)
        throws NotPositiveException, NumberIsTooLargeException, MathArithmeticException
    {
        checkBinomial(n, k);
        if(n == k || k == 0)
            return 1L;
        if(k == 1 || k == n - 1)
            return (long)n;
        if(k > n / 2)
            return binomialCoefficient(n, n - k);
        long result = 1L;
        if(n <= 61)
        {
            int i = (n - k) + 1;
            for(int j = 1; j <= k; j++)
            {
                result = (result * (long)i) / (long)j;
                i++;
            }

        } else
        if(n <= 66)
        {
            int i = (n - k) + 1;
            for(int j = 1; j <= k; j++)
            {
                long d = ArithmeticUtils.gcd(i, j);
                result = (result / ((long)j / d)) * ((long)i / d);
                i++;
            }

        } else
        {
            int i = (n - k) + 1;
            for(int j = 1; j <= k; j++)
            {
                long d = ArithmeticUtils.gcd(i, j);
                result = ArithmeticUtils.mulAndCheck(result / ((long)j / d), (long)i / d);
                i++;
            }

        }
        return result;
    }

    public static double binomialCoefficientDouble(int n, int k)
        throws NotPositiveException, NumberIsTooLargeException, MathArithmeticException
    {
        checkBinomial(n, k);
        if(n == k || k == 0)
            return 1.0D;
        if(k == 1 || k == n - 1)
            return (double)n;
        if(k > n / 2)
            return binomialCoefficientDouble(n, n - k);
        if(n < 67)
            return (double)binomialCoefficient(n, k);
        double result = 1.0D;
        for(int i = 1; i <= k; i++)
            result *= (double)((n - k) + i) / (double)i;

        return FastMath.floor(result + 0.5D);
    }

    public static double binomialCoefficientLog(int n, int k)
        throws NotPositiveException, NumberIsTooLargeException, MathArithmeticException
    {
        checkBinomial(n, k);
        if(n == k || k == 0)
            return 0.0D;
        if(k == 1 || k == n - 1)
            return FastMath.log(n);
        if(n < 67)
            return FastMath.log(binomialCoefficient(n, k));
        if(n < 1030)
            return FastMath.log(binomialCoefficientDouble(n, k));
        if(k > n / 2)
            return binomialCoefficientLog(n, n - k);
        double logSum = 0.0D;
        for(int i = (n - k) + 1; i <= n; i++)
            logSum += FastMath.log(i);

        for(int i = 2; i <= k; i++)
            logSum -= FastMath.log(i);

        return logSum;
    }

    public static long factorial(int n)
        throws NotPositiveException, MathArithmeticException
    {
        if(n < 0)
            throw new NotPositiveException(LocalizedFormats.FACTORIAL_NEGATIVE_PARAMETER, Integer.valueOf(n));
        if(n > 20)
            throw new MathArithmeticException();
        else
            return FACTORIALS[n];
    }

    public static double factorialDouble(int n)
        throws NotPositiveException
    {
        if(n < 0)
            throw new NotPositiveException(LocalizedFormats.FACTORIAL_NEGATIVE_PARAMETER, Integer.valueOf(n));
        if(n < 21)
            return (double)FACTORIALS[n];
        else
            return FastMath.floor(FastMath.exp(factorialLog(n)) + 0.5D);
    }

    public static double factorialLog(int n)
        throws NotPositiveException
    {
        if(n < 0)
            throw new NotPositiveException(LocalizedFormats.FACTORIAL_NEGATIVE_PARAMETER, Integer.valueOf(n));
        if(n < 21)
            return FastMath.log(FACTORIALS[n]);
        double logSum = 0.0D;
        for(int i = 2; i <= n; i++)
            logSum += FastMath.log(i);

        return logSum;
    }

    public static long stirlingS2(int n, int k)
        throws NotPositiveException, NumberIsTooLargeException, MathArithmeticException
    {
        if(k < 0)
            throw new NotPositiveException(Integer.valueOf(k));
        if(k > n)
            throw new NumberIsTooLargeException(Integer.valueOf(k), Integer.valueOf(n), true);
        long stirlingS2[][] = (long[][])STIRLING_S2.get();
        if(stirlingS2 == null)
        {
            int maxIndex = 26;
            stirlingS2 = new long[26][];
            stirlingS2[0] = (new long[] {
                1L
            });
            for(int i = 1; i < stirlingS2.length; i++)
            {
                stirlingS2[i] = new long[i + 1];
                stirlingS2[i][0] = 0L;
                stirlingS2[i][1] = 1L;
                stirlingS2[i][i] = 1L;
                for(int j = 2; j < i; j++)
                    stirlingS2[i][j] = (long)j * stirlingS2[i - 1][j] + stirlingS2[i - 1][j - 1];

            }

            STIRLING_S2.compareAndSet(null, stirlingS2);
        }
        if(n < stirlingS2.length)
            return stirlingS2[n][k];
        if(k == 0)
            return 0L;
        if(k == 1 || k == n)
            return 1L;
        if(k == 2)
            return (1L << n - 1) - 1L;
        if(k == n - 1)
            return binomialCoefficient(n, 2);
        long sum = 0L;
        long sign = (k & 1) != 0 ? -1L : 1L;
        for(int j = 1; j <= k; j++)
        {
            sign = -sign;
            sum += sign * binomialCoefficient(k, j) * (long)ArithmeticUtils.pow(j, n);
            if(sum < 0L)
                throw new MathArithmeticException(LocalizedFormats.ARGUMENT_OUTSIDE_DOMAIN, new Object[] {
                    Integer.valueOf(n), Integer.valueOf(0), Integer.valueOf(stirlingS2.length - 1)
                });
        }

        return sum / factorial(k);
    }

    public static Iterator combinationsIterator(int n, int k)
    {
        return (new Combinations(n, k)).iterator();
    }

    public static void checkBinomial(int n, int k)
        throws NumberIsTooLargeException, NotPositiveException
    {
        if(n < k)
            throw new NumberIsTooLargeException(LocalizedFormats.BINOMIAL_INVALID_PARAMETERS_ORDER, Integer.valueOf(k), Integer.valueOf(n), true);
        if(n < 0)
            throw new NotPositiveException(LocalizedFormats.BINOMIAL_NEGATIVE_PARAMETER, Integer.valueOf(n));
        else
            return;
    }

    static final long FACTORIALS[] = {
        1L, 1L, 2L, 6L, 24L, 120L, 720L, 5040L, 40320L, 0x58980L, 
        0x375f00L, 0x2611500L, 0x1c8cfc00L, 0x17328cc00L, 0x144c3b2800L, 0x13077775800L, 0x130777758000L, 0x1437eeecd8000L, 0x16beecca730000L, 0x1b02b9306890000L, 
        0x21c3677c82b40000L
    };
    static final AtomicReference STIRLING_S2 = new AtomicReference(null);

}
