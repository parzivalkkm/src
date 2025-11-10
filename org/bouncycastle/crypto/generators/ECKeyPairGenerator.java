// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECPoint;

public class ECKeyPairGenerator
    implements AsymmetricCipherKeyPairGenerator, ECConstants
{

    public ECKeyPairGenerator()
    {
    }

    public void init(KeyGenerationParameters keygenerationparameters)
    {
        ECKeyGenerationParameters eckeygenerationparameters = (ECKeyGenerationParameters)keygenerationparameters;
        random = eckeygenerationparameters.getRandom();
        params = eckeygenerationparameters.getDomainParameters();
    }

    public AsymmetricCipherKeyPair generateKeyPair()
    {
        BigInteger biginteger = params.getN();
        int i = biginteger.bitLength();
        BigInteger biginteger1;
        do
            biginteger1 = new BigInteger(i, random);
        while(biginteger1.equals(ECConstants.ZERO) || biginteger1.compareTo(biginteger) >= 0);
        ECPoint ecpoint = params.getG().multiply(biginteger1);
        return new AsymmetricCipherKeyPair(new ECPublicKeyParameters(ecpoint, params), new ECPrivateKeyParameters(biginteger1, params));
    }

    ECDomainParameters params;
    SecureRandom random;
}
