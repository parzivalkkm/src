// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.*;

// Referenced classes of package org.bouncycastle.crypto.engines:
//            RSACoreEngine

public class RSABlindedEngine
    implements AsymmetricBlockCipher
{

    public RSABlindedEngine()
    {
        core = new RSACoreEngine();
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        core.init(flag, cipherparameters);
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
        if(key == null)
            throw new IllegalStateException("RSA engine not initialised");
        if(key instanceof RSAPrivateCrtKeyParameters)
        {
            RSAPrivateCrtKeyParameters rsaprivatecrtkeyparameters = (RSAPrivateCrtKeyParameters)key;
            if(rsaprivatecrtkeyparameters.getPublicExponent() != null)
            {
                BigInteger biginteger = core.convertInput(abyte0, i, j);
                BigInteger biginteger1 = rsaprivatecrtkeyparameters.getModulus();
                BigInteger biginteger2 = calculateR(biginteger1);
                BigInteger biginteger3 = core.processBlock(biginteger2.modPow(rsaprivatecrtkeyparameters.getPublicExponent(), biginteger1).multiply(biginteger).mod(biginteger1));
                return core.convertOutput(biginteger3.multiply(biginteger2.modInverse(biginteger1)).mod(biginteger1));
            } else
            {
                return core.convertOutput(core.processBlock(core.convertInput(abyte0, i, j)));
            }
        } else
        {
            return core.convertOutput(core.processBlock(core.convertInput(abyte0, i, j)));
        }
    }

    private BigInteger calculateR(BigInteger biginteger)
    {
        int i = biginteger.bitLength() - 1;
        int j = i / 2;
        int k = (random.nextInt() & 0xff) * ((i - j) / 255) + j;
        BigInteger biginteger1;
        for(biginteger1 = new BigInteger(k, random); biginteger1.equals(ZERO); biginteger1 = new BigInteger(k, random));
        return biginteger1;
    }

    private static BigInteger ZERO = BigInteger.valueOf(0L);
    private RSACoreEngine core;
    private RSAKeyParameters key;
    private SecureRandom random;

}
