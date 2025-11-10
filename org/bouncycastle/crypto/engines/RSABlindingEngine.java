// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.*;

// Referenced classes of package org.bouncycastle.crypto.engines:
//            RSACoreEngine

public class RSABlindingEngine
    implements AsymmetricBlockCipher
{

    public RSABlindingEngine()
    {
        core = new RSACoreEngine();
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        RSABlindingParameters rsablindingparameters;
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            rsablindingparameters = (RSABlindingParameters)parameterswithrandom.getParameters();
        } else
        {
            rsablindingparameters = (RSABlindingParameters)cipherparameters;
        }
        core.init(flag, rsablindingparameters.getPublicKey());
        forEncryption = flag;
        key = rsablindingparameters.getPublicKey();
        blindingFactor = rsablindingparameters.getBlindingFactor();
    }

    public int getInputBlockSize()
    {
        return core.getInputBlockSize();
    }

    public int getOutputBlockSize()
    {
        return core.getOutputBlockSize();
    }

    public byte[] processBlock(byte abyte0[], int i, int j)
    {
        BigInteger biginteger = core.convertInput(abyte0, i, j);
        if(forEncryption)
            biginteger = blindMessage(biginteger);
        else
            biginteger = unblindMessage(biginteger);
        return core.convertOutput(biginteger);
    }

    private BigInteger blindMessage(BigInteger biginteger)
    {
        BigInteger biginteger1 = blindingFactor;
        biginteger1 = biginteger.multiply(biginteger1.modPow(key.getExponent(), key.getModulus()));
        biginteger1 = biginteger1.mod(key.getModulus());
        return biginteger1;
    }

    private BigInteger unblindMessage(BigInteger biginteger)
    {
        BigInteger biginteger1 = key.getModulus();
        BigInteger biginteger2 = biginteger;
        BigInteger biginteger3 = blindingFactor.modInverse(biginteger1);
        biginteger2 = biginteger2.multiply(biginteger3);
        biginteger2 = biginteger2.mod(biginteger1);
        return biginteger2;
    }

    private RSACoreEngine core;
    private RSAKeyParameters key;
    private BigInteger blindingFactor;
    private boolean forEncryption;
}
