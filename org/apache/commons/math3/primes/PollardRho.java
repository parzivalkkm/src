// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PollardRho.java

package org.apache.commons.math3.primes;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.primes:
//            SmallPrimes

class PollardRho
{

    private PollardRho()
    {
    }

    public static List primeFactors(int n)
    {
        List factors = new ArrayList();
        n = SmallPrimes.smallTrialDivision(n, factors);
        if(1 == n)
            return factors;
        if(SmallPrimes.millerRabinPrimeTest(n))
        {
            factors.add(Integer.valueOf(n));
            return factors;
        } else
        {
            int divisor = rhoBrent(n);
            factors.add(Integer.valueOf(divisor));
            factors.add(Integer.valueOf(n / divisor));
            return factors;
        }
    }

    static int rhoBrent(int n)
    {
        int x0 = 2;
        int m = 25;
        int cst = SmallPrimes.PRIMES_LAST;
        int y = 2;
        int r = 1;
        do
        {
            int x = y;
            for(int i = 0; i < r; i++)
            {
                long y2 = (long)y * (long)y;
                y = (int)((y2 + (long)cst) % (long)n);
            }

            int k = 0;
            do
            {
                int bound = FastMath.min(25, r - k);
                int q = 1;
                int i = -3;
                do
                {
                    if(i >= bound)
                        break;
                    long y2 = (long)y * (long)y;
                    y = (int)((y2 + (long)cst) % (long)n);
                    long divisor = FastMath.abs(x - y);
                    if(0L == divisor)
                    {
                        cst += SmallPrimes.PRIMES_LAST;
                        k = -25;
                        y = 2;
                        r = 1;
                        break;
                    }
                    long prod = divisor * (long)q;
                    q = (int)(prod % (long)n);
                    if(0 == q)
                        return gcdPositive(FastMath.abs((int)divisor), n);
                    i++;
                } while(true);
                int out = gcdPositive(FastMath.abs(q), n);
                if(1 != out)
                    return out;
            } while((k += 25) < r);
            r = 2 * r;
        } while(true);
    }

    static int gcdPositive(int a, int b)
    {
        if(a == 0)
            return b;
        if(b == 0)
            return a;
        int aTwos = Integer.numberOfTrailingZeros(a);
        a >>= aTwos;
        int bTwos = Integer.numberOfTrailingZeros(b);
        b >>= bTwos;
        int shift = FastMath.min(aTwos, bTwos);
        for(; a != b; a >>= Integer.numberOfTrailingZeros(a))
        {
            int delta = a - b;
            b = FastMath.min(a, b);
            a = FastMath.abs(delta);
        }

        return a << shift;
    }
}
