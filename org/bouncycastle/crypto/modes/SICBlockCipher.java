// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class SICBlockCipher
    implements BlockCipher
{

    public SICBlockCipher(BlockCipher blockcipher)
    {
        cipher = blockcipher;
        blockSize = cipher.getBlockSize();
        IV = new byte[blockSize];
        counter = new byte[blockSize];
        counterOut = new byte[blockSize];
    }

    public BlockCipher getUnderlyingCipher()
    {
        return cipher;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        if(cipherparameters instanceof ParametersWithIV)
        {
            ParametersWithIV parameterswithiv = (ParametersWithIV)cipherparameters;
            byte abyte0[] = parameterswithiv.getIV();
            System.arraycopy(abyte0, 0, IV, 0, IV.length);
            reset();
            cipher.init(true, parameterswithiv.getParameters());
        }
    }

    public String getAlgorithmName()
    {
        return cipher.getAlgorithmName() + "/SIC";
    }

    public int getBlockSize()
    {
        return cipher.getBlockSize();
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        cipher.processBlock(counter, 0, counterOut, 0);
        for(int k = 0; k < counterOut.length; k++)
            abyte1[j + k] = (byte)(counterOut[k] ^ abyte0[i + k]);

        int l = 1;
        for(int i1 = counter.length - 1; i1 >= 0; i1--)
        {
            int j1 = (counter[i1] & 0xff) + l;
            if(j1 > 255)
                l = 1;
            else
                l = 0;
            counter[i1] = (byte)j1;
        }

        return counter.length;
    }

    public void reset()
    {
        System.arraycopy(IV, 0, counter, 0, counter.length);
        cipher.reset();
    }

    private final BlockCipher cipher;
    private final int blockSize;
    private byte IV[];
    private byte counter[];
    private byte counterOut[];
}
