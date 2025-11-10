// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;

// Referenced classes of package org.bouncycastle.crypto.generators:
//            DHKeyGeneratorHelper

public class ElGamalKeyPairGenerator
    implements AsymmetricCipherKeyPairGenerator
{

    public ElGamalKeyPairGenerator()
    {
        helper = DHKeyGeneratorHelper.INSTANCE;
    }

    public void init(KeyGenerationParameters keygenerationparameters)
    {
        param = (ElGamalKeyGenerationParameters)keygenerationparameters;
    }

    public AsymmetricCipherKeyPair generateKeyPair()
    {
        ElGamalParameters elgamalparameters = param.getParameters();
        java.math.BigInteger biginteger = elgamalparameters.getP();
        java.math.BigInteger biginteger1 = helper.calculatePrivate(biginteger, param.getRandom(), elgamalparameters.getL());
        java.math.BigInteger biginteger2 = helper.calculatePublic(biginteger, elgamalparameters.getG(), biginteger1);
        return new AsymmetricCipherKeyPair(new ElGamalPublicKeyParameters(biginteger2, elgamalparameters), new ElGamalPrivateKeyParameters(biginteger1, elgamalparameters));
    }

    private DHKeyGeneratorHelper helper;
    private ElGamalKeyGenerationParameters param;
}
