// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;

class DHParametersHelper
{

    DHParametersHelper()
    {
    }

    static BigInteger[] generateSafePrimes(int i, int j, SecureRandom securerandom)
    {
        int k = i - 1;
        BigInteger biginteger;
        BigInteger biginteger1;
        do
        {
            biginteger1 = new BigInteger(k, 2, securerandom);
            biginteger = biginteger1.shiftLeft(1).add(ONE);
        } while(!biginteger.isProbablePrime(j) || j > 2 && !biginteger1.isProbablePrime(j));
        return (new BigInteger[] {
            biginteger, biginteger1
        });
    }

    static BigInteger selectGenerator(BigInteger biginteger, BigInteger biginteger1, SecureRandom securerandom)
    {
        BigInteger biginteger2 = biginteger.subtract(TWO);
        BigInteger biginteger3;
        do
            biginteger3 = createInRange(TWO, biginteger2, securerandom);
        while(biginteger3.modPow(TWO, biginteger).equals(ONE) || biginteger3.modPow(biginteger1, biginteger).equals(ONE));
        return biginteger3;
    }

    private static BigInteger createInRange(BigInteger biginteger, BigInteger biginteger1, SecureRandom securerandom)
    {
        BigInteger biginteger2;
        do
            biginteger2 = new BigInteger(biginteger1.bitLength(), securerandom);
        while(biginteger2.compareTo(biginteger) < 0 || biginteger2.compareTo(biginteger1) > 0);
        return biginteger2;
    }

    private static final BigInteger ONE = BigInteger.valueOf(1L);
    private static final BigInteger TWO = BigInteger.valueOf(2L);

}
