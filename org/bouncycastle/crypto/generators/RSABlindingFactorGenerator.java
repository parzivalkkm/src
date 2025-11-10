// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.*;

public class RSABlindingFactorGenerator
{

    public RSABlindingFactorGenerator()
    {
    }

    public void init(CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            key = (RSAKeyParameters)parameterswithrandom.getParameters();
            random = parameterswithrandom.getRandom();
        } else
        {
            key = (RSAKeyParameters)cipherparameters;
            random = new SecureRandom();
        }
        if(key instanceof RSAPrivateCrtKeyParameters)
            throw new IllegalArgumentException("generator requires RSA public key");
        else
            return;
    }

    public BigInteger generateBlindingFactor()
    {
        if(key == null)
            throw new IllegalStateException("generator not initialised");
        BigInteger biginteger = key.getModulus();
        int i = biginteger.bitLength() - 1;
        BigInteger biginteger1;
        BigInteger biginteger2;
        do
        {
            biginteger1 = new BigInteger(i, random);
            biginteger2 = biginteger1.gcd(biginteger);
        } while(biginteger1.equals(ZERO) || biginteger1.equals(ONE) || !biginteger2.equals(ONE));
        return biginteger1;
    }

    private static BigInteger ZERO = BigInteger.valueOf(0L);
    private static BigInteger ONE = BigInteger.valueOf(1L);
    private RSAKeyParameters key;
    private SecureRandom random;

}
