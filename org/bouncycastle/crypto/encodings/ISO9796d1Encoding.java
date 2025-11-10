// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.encodings;

import java.math.BigInteger;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class ISO9796d1Encoding
    implements AsymmetricBlockCipher
{

    public ISO9796d1Encoding(AsymmetricBlockCipher asymmetricblockcipher)
    {
        padBits = 0;
        engine = asymmetricblockcipher;
    }

    public AsymmetricBlockCipher getUnderlyingCipher()
    {
        return engine;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        RSAKeyParameters rsakeyparameters = null;
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            rsakeyparameters = (RSAKeyParameters)parameterswithrandom.getParameters();
        } else
        {
            rsakeyparameters = (RSAKeyParameters)cipherparameters;
        }
        engine.init(flag, cipherparameters);
        bitSize = rsakeyparameters.getModulus().bitLength();
        forEncryption = flag;
    }

    public int getInputBlockSize()
    {
        int i = engine.getInputBlockSize();
        if(forEncryption)
            return (i + 1) / 2;
        else
            return i;
    }

    public int getOutputBlockSize()
    {
        int i = engine.getOutputBlockSize();
        if(forEncryption)
            return i;
        else
            return (i + 1) / 2;
    }

    public void setPadBits(int i)
    {
        if(i > 7)
        {
            throw new IllegalArgumentException("padBits > 7");
        } else
        {
            padBits = i;
            return;
        }
    }

    public int getPadBits()
    {
        return padBits;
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
        byte abyte1[] = new byte[(bitSize + 7) / 8];
        int k = padBits + 1;
        int l = j;
        int i1 = (bitSize + 13) / 16;
        for(int j1 = 0; j1 < i1; j1 += l)
            if(j1 > i1 - l)
                System.arraycopy(abyte0, (i + j) - (i1 - j1), abyte1, abyte1.length - i1, i1 - j1);
            else
                System.arraycopy(abyte0, i, abyte1, abyte1.length - (j1 + l), l);

        for(int k1 = abyte1.length - 2 * i1; k1 != abyte1.length; k1 += 2)
        {
            byte byte0 = abyte1[(abyte1.length - i1) + k1 / 2];
            abyte1[k1] = (byte)(shadows[(byte0 & 0xff) >>> 4] << 4 | shadows[byte0 & 0xf]);
            abyte1[k1 + 1] = byte0;
        }

        abyte1[abyte1.length - 2 * l] ^= k;
        abyte1[abyte1.length - 1] = (byte)(abyte1[abyte1.length - 1] << 4 | 6);
        int l1 = 8 - (bitSize - 1) % 8;
        int i2 = 0;
        if(l1 != 8)
        {
            abyte1[0] &= 255 >>> l1;
            abyte1[0] |= 128 >>> l1;
        } else
        {
            abyte1[0] = 0;
            abyte1[1] |= 0x80;
            i2 = 1;
        }
        return engine.processBlock(abyte1, i2, abyte1.length - i2);
    }

    private byte[] decodeBlock(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        byte abyte1[] = engine.processBlock(abyte0, i, j);
        int k = 1;
        int l = (bitSize + 13) / 16;
        if((abyte1[abyte1.length - 1] & 0xf) != 6)
            throw new InvalidCipherTextException("invalid forcing byte in block");
        abyte1[abyte1.length - 1] = (byte)((abyte1[abyte1.length - 1] & 0xff) >>> 4 | inverse[(abyte1[abyte1.length - 2] & 0xff) >> 4] << 4);
        abyte1[0] = (byte)(shadows[(abyte1[1] & 0xff) >>> 4] << 4 | shadows[abyte1[1] & 0xf]);
        boolean flag = false;
        int i1 = 0;
        for(int j1 = abyte1.length - 1; j1 >= abyte1.length - 2 * l; j1 -= 2)
        {
            int k1 = shadows[(abyte1[j1] & 0xff) >>> 4] << 4 | shadows[abyte1[j1] & 0xf];
            if(((abyte1[j1 - 1] ^ k1) & 0xff) == 0)
                continue;
            if(!flag)
            {
                flag = true;
                k = (abyte1[j1 - 1] ^ k1) & 0xff;
                i1 = j1 - 1;
            } else
            {
                throw new InvalidCipherTextException("invalid tsums in block");
            }
        }

        abyte1[i1] = 0;
        byte abyte2[] = new byte[(abyte1.length - i1) / 2];
        for(int l1 = 0; l1 < abyte2.length; l1++)
            abyte2[l1] = abyte1[2 * l1 + i1 + 1];

        padBits = k - 1;
        return abyte2;
    }

    private static byte shadows[] = {
        14, 3, 5, 8, 9, 4, 2, 15, 0, 13, 
        11, 6, 7, 10, 12, 1
    };
    private static byte inverse[] = {
        8, 15, 6, 1, 5, 2, 11, 12, 3, 4, 
        13, 10, 14, 9, 0, 7
    };
    private AsymmetricBlockCipher engine;
    private boolean forEncryption;
    private int bitSize;
    private int padBits;

}
