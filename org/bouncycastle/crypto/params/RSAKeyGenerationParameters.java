// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.KeyGenerationParameters;

public class RSAKeyGenerationParameters extends KeyGenerationParameters
{

    public RSAKeyGenerationParameters(BigInteger biginteger, SecureRandom securerandom, int i, int j)
    {
        super(securerandom, i);
        if(i < 12)
            throw new IllegalArgumentException("key strength too small");
        if(!biginteger.testBit(0))
        {
            throw new IllegalArgumentException("public exponent cannot be even");
        } else
        {
            publicExponent = biginteger;
            certainty = j;
            return;
        }
    }

    public BigInteger getPublicExponent()
    {
        return publicExponent;
    }

    public int getCertainty()
    {
        return certainty;
    }

    private BigInteger publicExponent;
    private int certainty;
}
