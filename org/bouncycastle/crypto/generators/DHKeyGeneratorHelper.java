// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;

class DHKeyGeneratorHelper
{

    private DHKeyGeneratorHelper()
    {
    }

    BigInteger calculatePrivate(BigInteger biginteger, SecureRandom securerandom, int i)
    {
        BigInteger biginteger1 = biginteger.subtract(TWO);
        BigInteger biginteger2;
        if(i == 0)
            biginteger2 = createInRange(biginteger1, securerandom);
        else
            do
                biginteger2 = new BigInteger(i, 0, securerandom);
            while(biginteger2.equals(ZERO));
        return biginteger2;
    }

    private BigInteger createInRange(BigInteger biginteger, SecureRandom securerandom)
    {
        int i = biginteger.bitLength();
        int j = 0;
        BigInteger biginteger1;
        do
        {
            biginteger1 = new BigInteger(i, securerandom);
            j++;
        } while((biginteger1.equals(ZERO) || biginteger1.compareTo(biginteger) > 0) && j != 1000);
        if(j == 1000)
            return (new BigInteger(i - 1, securerandom)).setBit(0);
        else
            return biginteger1;
    }

    BigInteger calculatePublic(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2)
    {
        return biginteger1.modPow(biginteger2, biginteger);
    }

    private static final int MAX_ITERATIONS = 1000;
    static final DHKeyGeneratorHelper INSTANCE = new DHKeyGeneratorHelper();
    private static final BigInteger ZERO = BigInteger.valueOf(0L);
    private static final BigInteger TWO = BigInteger.valueOf(2L);

}
