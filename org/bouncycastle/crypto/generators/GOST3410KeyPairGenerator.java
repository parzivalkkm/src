// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;

public class GOST3410KeyPairGenerator
    implements AsymmetricCipherKeyPairGenerator
{

    public GOST3410KeyPairGenerator()
    {
    }

    public void init(KeyGenerationParameters keygenerationparameters)
    {
        param = (GOST3410KeyGenerationParameters)keygenerationparameters;
    }

    public AsymmetricCipherKeyPair generateKeyPair()
    {
        GOST3410Parameters gost3410parameters = param.getParameters();
        java.security.SecureRandom securerandom = param.getRandom();
        BigInteger biginteger1 = gost3410parameters.getQ();
        BigInteger biginteger = gost3410parameters.getP();
        BigInteger biginteger2 = gost3410parameters.getA();
        BigInteger biginteger3;
        do
            biginteger3 = new BigInteger(256, securerandom);
        while(biginteger3.equals(ZERO) || biginteger3.compareTo(biginteger1) >= 0);
        BigInteger biginteger4 = biginteger2.modPow(biginteger3, biginteger);
        return new AsymmetricCipherKeyPair(new GOST3410PublicKeyParameters(biginteger4, gost3410parameters), new GOST3410PrivateKeyParameters(biginteger3, gost3410parameters));
    }

    private static final BigInteger ZERO = BigInteger.valueOf(0L);
    private GOST3410KeyGenerationParameters param;

}
