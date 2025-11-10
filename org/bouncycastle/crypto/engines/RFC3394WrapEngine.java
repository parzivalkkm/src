// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class RFC3394WrapEngine
    implements Wrapper
{

    public RFC3394WrapEngine(BlockCipher blockcipher)
    {
        engine = blockcipher;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        forWrapping = flag;
        if(cipherparameters instanceof KeyParameter)
            param = (KeyParameter)cipherparameters;
        else
        if(cipherparameters instanceof ParametersWithIV)
        {
            iv = ((ParametersWithIV)cipherparameters).getIV();
            param = (KeyParameter)((ParametersWithIV)cipherparameters).getParameters();
            if(iv.length != 8)
                throw new IllegalArgumentException("IV not equal to 8");
        }
    }

    public String getAlgorithmName()
    {
        return engine.getAlgorithmName();
    }

    public byte[] wrap(byte abyte0[], int i, int j)
    {
        if(!forWrapping)
            throw new IllegalStateException("not set for wrapping");
        int k = j / 8;
        if(k * 8 != j)
            throw new DataLengthException("wrap data must be a multiple of 8 bytes");
        byte abyte1[] = new byte[j + iv.length];
        byte abyte2[] = new byte[8 + iv.length];
        System.arraycopy(iv, 0, abyte1, 0, iv.length);
        System.arraycopy(abyte0, 0, abyte1, iv.length, j);
        engine.init(true, param);
        for(int l = 0; l != 6; l++)
        {
            for(int i1 = 1; i1 <= k; i1++)
            {
                System.arraycopy(abyte1, 0, abyte2, 0, iv.length);
                System.arraycopy(abyte1, 8 * i1, abyte2, iv.length, 8);
                engine.processBlock(abyte2, 0, abyte2, 0);
                int j1 = k * l + i1;
                for(int k1 = 1; j1 != 0; k1++)
                {
                    byte byte0 = (byte)j1;
                    abyte2[iv.length - k1] ^= byte0;
                    j1 >>>= 8;
                }

                System.arraycopy(abyte2, 0, abyte1, 0, 8);
                System.arraycopy(abyte2, 8, abyte1, 8 * i1, 8);
            }

        }

        return abyte1;
    }

    public byte[] unwrap(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        if(forWrapping)
            throw new IllegalStateException("not set for unwrapping");
        int k = j / 8;
        if(k * 8 != j)
            throw new InvalidCipherTextException("unwrap data must be a multiple of 8 bytes");
        byte abyte1[] = new byte[j - iv.length];
        byte abyte2[] = new byte[iv.length];
        byte abyte3[] = new byte[8 + iv.length];
        System.arraycopy(abyte0, 0, abyte2, 0, iv.length);
        System.arraycopy(abyte0, iv.length, abyte1, 0, j - iv.length);
        engine.init(false, param);
        k--;
        for(int l = 5; l >= 0; l--)
        {
            for(int j1 = k; j1 >= 1; j1--)
            {
                System.arraycopy(abyte2, 0, abyte3, 0, iv.length);
                System.arraycopy(abyte1, 8 * (j1 - 1), abyte3, iv.length, 8);
                int k1 = k * l + j1;
                for(int l1 = 1; k1 != 0; l1++)
                {
                    byte byte0 = (byte)k1;
                    abyte3[iv.length - l1] ^= byte0;
                    k1 >>>= 8;
                }

                engine.processBlock(abyte3, 0, abyte3, 0);
                System.arraycopy(abyte3, 0, abyte2, 0, 8);
                System.arraycopy(abyte3, 8, abyte1, 8 * (j1 - 1), 8);
            }

        }

        for(int i1 = 0; i1 != iv.length; i1++)
            if(abyte2[i1] != iv[i1])
                throw new InvalidCipherTextException("checksum failed");

        return abyte1;
    }

    private BlockCipher engine;
    private KeyParameter param;
    private boolean forWrapping;
    private byte iv[] = {
        -90, -90, -90, -90, -90, -90, -90, -90
    };
}
