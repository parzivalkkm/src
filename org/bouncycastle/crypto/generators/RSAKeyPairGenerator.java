// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;

public class RSAKeyPairGenerator
    implements AsymmetricCipherKeyPairGenerator
{

    public RSAKeyPairGenerator()
    {
    }

    public void init(KeyGenerationParameters keygenerationparameters)
    {
        param = (RSAKeyGenerationParameters)keygenerationparameters;
    }

    public AsymmetricCipherKeyPair generateKeyPair()
    {
        int i = param.getStrength();
        int j = (i + 1) / 2;
        int k = i - j;
        int l = i / 3;
        BigInteger biginteger4 = param.getPublicExponent();
        BigInteger biginteger;
        do
            biginteger = new BigInteger(j, 1, param.getRandom());
        while(biginteger.mod(biginteger4).equals(ONE) || !biginteger.isProbablePrime(param.getCertainty()) || !biginteger4.gcd(biginteger.subtract(ONE)).equals(ONE));
        BigInteger biginteger1;
        BigInteger biginteger2;
        do
        {
            do
                biginteger1 = new BigInteger(k, 1, param.getRandom());
            while(biginteger1.subtract(biginteger).abs().bitLength() < l || biginteger1.mod(biginteger4).equals(ONE) || !biginteger1.isProbablePrime(param.getCertainty()) || !biginteger4.gcd(biginteger1.subtract(ONE)).equals(ONE));
            biginteger2 = biginteger.multiply(biginteger1);
            if(biginteger2.bitLength() == param.getStrength())
                break;
            biginteger = biginteger.max(biginteger1);
        } while(true);
        if(biginteger.compareTo(biginteger1) < 0)
        {
            BigInteger biginteger7 = biginteger;
            biginteger = biginteger1;
            biginteger1 = biginteger7;
        }
        BigInteger biginteger5 = biginteger.subtract(ONE);
        BigInteger biginteger6 = biginteger1.subtract(ONE);
        BigInteger biginteger8 = biginteger5.multiply(biginteger6);
        BigInteger biginteger3 = biginteger4.modInverse(biginteger8);
        BigInteger biginteger9 = biginteger3.remainder(biginteger5);
        BigInteger biginteger10 = biginteger3.remainder(biginteger6);
        BigInteger biginteger11 = biginteger1.modInverse(biginteger);
        return new AsymmetricCipherKeyPair(new RSAKeyParameters(false, biginteger2, biginteger4), new RSAPrivateCrtKeyParameters(biginteger2, biginteger4, biginteger3, biginteger, biginteger1, biginteger9, biginteger10, biginteger11));
    }

    private static final BigInteger ONE = BigInteger.valueOf(1L);
    private RSAKeyGenerationParameters param;

}
