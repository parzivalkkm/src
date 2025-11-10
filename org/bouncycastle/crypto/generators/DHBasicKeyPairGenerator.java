// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;

// Referenced classes of package org.bouncycastle.crypto.generators:
//            DHKeyGeneratorHelper

public class DHBasicKeyPairGenerator
    implements AsymmetricCipherKeyPairGenerator
{

    public DHBasicKeyPairGenerator()
    {
        helper = DHKeyGeneratorHelper.INSTANCE;
    }

    public void init(KeyGenerationParameters keygenerationparameters)
    {
        param = (DHKeyGenerationParameters)keygenerationparameters;
    }

    public AsymmetricCipherKeyPair generateKeyPair()
    {
        DHParameters dhparameters = param.getParameters();
        java.math.BigInteger biginteger = dhparameters.getP();
        java.math.BigInteger biginteger1 = helper.calculatePrivate(biginteger, param.getRandom(), dhparameters.getL());
        java.math.BigInteger biginteger2 = helper.calculatePublic(biginteger, dhparameters.getG(), biginteger1);
        return new AsymmetricCipherKeyPair(new DHPublicKeyParameters(biginteger2, dhparameters), new DHPrivateKeyParameters(biginteger1, dhparameters));
    }

    private DHKeyGeneratorHelper helper;
    private DHKeyGenerationParameters param;
}
