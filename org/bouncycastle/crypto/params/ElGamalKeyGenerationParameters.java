// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.KeyGenerationParameters;

// Referenced classes of package org.bouncycastle.crypto.params:
//            ElGamalParameters

public class ElGamalKeyGenerationParameters extends KeyGenerationParameters
{

    public ElGamalKeyGenerationParameters(SecureRandom securerandom, ElGamalParameters elgamalparameters)
    {
        super(securerandom, elgamalparameters.getP().bitLength());
        params = elgamalparameters;
    }

    public ElGamalParameters getParameters()
    {
        return params;
    }

    private ElGamalParameters params;
}
