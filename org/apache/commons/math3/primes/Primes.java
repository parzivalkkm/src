// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Primes.java

package org.apache.commons.math3.primes;

import java.util.List;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.primes:
//            SmallPrimes

public class Primes
{

    private Primes()
    {
    }

    public static boolean isPrime(int n)
    {
        if(n < 2)
            return false;
        int arr$[] = SmallPrimes.PRIMES;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            int p = arr$[i$];
            if(0 == n % p)
                return n == p;
        }

        return SmallPrimes.millerRabinPrimeTest(n);
    }

    public static int nextPrime(int n)
    {
        if(n < 0)
            throw new MathIllegalArgumentException(LocalizedFormats.NUMBER_TOO_SMALL, new Object[] {
                Integer.valueOf(n), Integer.valueOf(0)
            });
        if(n == 2)
            return 2;
        n |= 1;
        if(n == 1)
            return 2;
        if(isPrime(n))
            return n;
        int rem = n % 3;
        if(0 == rem)
            n += 2;
        else
        if(1 == rem)
            n += 4;
        do
        {
            if(isPrime(n))
                return n;
            if(isPrime(n += 2))
                return n;
            n += 4;
        } while(true);
    }

    public static List primeFactors(int n)
    {
        if(n < 2)
            throw new MathIllegalArgumentException(LocalizedFormats.NUMBER_TOO_SMALL, new Object[] {
                Integer.valueOf(n), Integer.valueOf(2)
            });
        else
            return SmallPrimes.trialDivision(n);
    }
}
