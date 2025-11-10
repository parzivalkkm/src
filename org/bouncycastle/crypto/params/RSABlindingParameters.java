// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

// Referenced classes of package org.bouncycastle.crypto.params:
//            RSAPrivateCrtKeyParameters, RSAKeyParameters

public class RSABlindingParameters
    implements CipherParameters
{

    public RSABlindingParameters(RSAKeyParameters rsakeyparameters, BigInteger biginteger)
    {
        if(rsakeyparameters instanceof RSAPrivateCrtKeyParameters)
        {
            throw new IllegalArgumentException("RSA parameters should be for a public key");
        } else
        {
            publicKey = rsakeyparameters;
            blindingFactor = biginteger;
            return;
        }
    }

    public RSAKeyParameters getPublicKey()
    {
        return publicKey;
    }

    public BigInteger getBlindingFactor()
    {
        return blindingFactor;
    }

    private RSAKeyParameters publicKey;
    private BigInteger blindingFactor;
}
