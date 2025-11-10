// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;

public class DSAKeyPairGenerator
    implements AsymmetricCipherKeyPairGenerator
{

    public DSAKeyPairGenerator()
    {
    }

    public void init(KeyGenerationParameters keygenerationparameters)
    {
        param = (DSAKeyGenerationParameters)keygenerationparameters;
    }

    public AsymmetricCipherKeyPair generateKeyPair()
    {
        DSAParameters dsaparameters = param.getParameters();
        java.security.SecureRandom securerandom = param.getRandom();
        BigInteger biginteger1 = dsaparameters.getQ();
        BigInteger biginteger = dsaparameters.getP();
        BigInteger biginteger2 = dsaparameters.getG();
        BigInteger biginteger3;
        do
            biginteger3 = new BigInteger(160, securerandom);
        while(biginteger3.equals(ZERO) || biginteger3.compareTo(biginteger1) >= 0);
        BigInteger biginteger4 = biginteger2.modPow(biginteger3, biginteger);
        return new AsymmetricCipherKeyPair(new DSAPublicKeyParameters(biginteger4, dsaparameters), new DSAPrivateKeyParameters(biginteger3, dsaparameters));
    }

    private static final BigInteger ZERO = BigInteger.valueOf(0L);
    private DSAKeyGenerationParameters param;

}
