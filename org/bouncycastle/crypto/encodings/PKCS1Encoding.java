// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.encodings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;

public class PKCS1Encoding
    implements AsymmetricBlockCipher
{

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricblockcipher)
    {
        engine = asymmetricblockcipher;
        useStrictLength = useStrict();
    }

    private boolean useStrict()
    {
        String s = System.getProperty("org.bouncycastle.pkcs1.strict");
        return s == null || s.equals("true");
    }

    public AsymmetricBlockCipher getUnderlyingCipher()
    {
        return engine;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        AsymmetricKeyParameter asymmetrickeyparameter;
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            random = parameterswithrandom.getRandom();
            asymmetrickeyparameter = (AsymmetricKeyParameter)parameterswithrandom.getParameters();
        } else
        {
            random = new SecureRandom();
            asymmetrickeyparameter = (AsymmetricKeyParameter)cipherparameters;
        }
        engine.init(flag, cipherparameters);
        forPrivateKey = asymmetrickeyparameter.isPrivate();
        forEncryption = flag;
    }

    public int getInputBlockSize()
    {
        int i = engine.getInputBlockSize();
        if(forEncryption)
            return i - 10;
        else
            return i;
    }

    public int getOutputBlockSize()
    {
        int i = engine.getOutputBlockSize();
        if(forEncryption)
            return i;
        else
            return i - 10;
    }

    public byte[] processBlock(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        if(forEncryption)
            return encodeBlock(abyte0, i, j);
        else
            return decodeBlock(abyte0, i, j);
    }

    private byte[] encodeBlock(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        byte abyte1[] = new byte[engine.getInputBlockSize()];
        if(forPrivateKey)
        {
            abyte1[0] = 1;
            for(int k = 1; k != abyte1.length - j - 1; k++)
                abyte1[k] = -1;

        } else
        {
            random.nextBytes(abyte1);
            abyte1[0] = 2;
            for(int l = 1; l != abyte1.length - j - 1; l++)
                for(; abyte1[l] == 0; abyte1[l] = (byte)random.nextInt());

        }
        abyte1[abyte1.length - j - 1] = 0;
        System.arraycopy(abyte0, i, abyte1, abyte1.length - j, j);
        return engine.processBlock(abyte1, 0, abyte1.length);
    }

    private byte[] decodeBlock(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        byte abyte1[] = engine.processBlock(abyte0, i, j);
        if(abyte1.length < getOutputBlockSize())
            throw new InvalidCipherTextException("block truncated");
        byte byte0 = abyte1[0];
        if(byte0 != 1 && byte0 != 2)
            throw new InvalidCipherTextException("unknown block type");
        if(useStrictLength && abyte1.length != engine.getOutputBlockSize())
            throw new InvalidCipherTextException("block incorrect size");
        int k = 1;
        do
        {
            if(k == abyte1.length)
                break;
            byte byte1 = abyte1[k];
            if(byte1 == 0)
                break;
            if(byte0 == 1 && byte1 != -1)
                throw new InvalidCipherTextException("block padding incorrect");
            k++;
        } while(true);
        if(++k >= abyte1.length || k < 10)
        {
            throw new InvalidCipherTextException("no data in block");
        } else
        {
            byte abyte2[] = new byte[abyte1.length - k];
            System.arraycopy(abyte1, k, abyte2, 0, abyte2.length);
            return abyte2;
        }
    }

    public static final String STRICT_LENGTH_ENABLED_PROPERTY = "org.bouncycastle.pkcs1.strict";
    private static final int HEADER_LENGTH = 10;
    private SecureRandom random;
    private AsymmetricBlockCipher engine;
    private boolean forEncryption;
    private boolean forPrivateKey;
    private boolean useStrictLength;
}
