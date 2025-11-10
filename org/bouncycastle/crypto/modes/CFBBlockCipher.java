// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class CFBBlockCipher
    implements BlockCipher
{

    public CFBBlockCipher(BlockCipher blockcipher, int i)
    {
        cipher = null;
        cipher = blockcipher;
        blockSize = i / 8;
        IV = new byte[blockcipher.getBlockSize()];
        cfbV = new byte[blockcipher.getBlockSize()];
        cfbOutV = new byte[blockcipher.getBlockSize()];
    }

    public BlockCipher getUnderlyingCipher()
    {
        return cipher;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        encrypting = flag;
        if(cipherparameters instanceof ParametersWithIV)
        {
            ParametersWithIV parameterswithiv = (ParametersWithIV)cipherparameters;
            byte abyte0[] = parameterswithiv.getIV();
            if(abyte0.length < IV.length)
            {
                System.arraycopy(abyte0, 0, IV, IV.length - abyte0.length, abyte0.length);
                for(int i = 0; i < IV.length - abyte0.length; i++)
                    IV[i] = 0;

            } else
            {
                System.arraycopy(abyte0, 0, IV, 0, IV.length);
            }
            reset();
            cipher.init(true, parameterswithiv.getParameters());
        } else
        {
            reset();
            cipher.init(true, cipherparameters);
        }
    }

    public String getAlgorithmName()
    {
        return cipher.getAlgorithmName() + "/CFB" + blockSize * 8;
    }

    public int getBlockSize()
    {
        return blockSize;
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        return encrypting ? encryptBlock(abyte0, i, abyte1, j) : decryptBlock(abyte0, i, abyte1, j);
    }

    public int encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(i + blockSize > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + blockSize > abyte1.length)
            throw new DataLengthException("output buffer too short");
        cipher.processBlock(cfbV, 0, cfbOutV, 0);
        for(int k = 0; k < blockSize; k++)
            abyte1[j + k] = (byte)(cfbOutV[k] ^ abyte0[i + k]);

        System.arraycopy(cfbV, blockSize, cfbV, 0, cfbV.length - blockSize);
        System.arraycopy(abyte1, j, cfbV, cfbV.length - blockSize, blockSize);
        return blockSize;
    }

    public int decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(i + blockSize > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + blockSize > abyte1.length)
            throw new DataLengthException("output buffer too short");
        cipher.processBlock(cfbV, 0, cfbOutV, 0);
        System.arraycopy(cfbV, blockSize, cfbV, 0, cfbV.length - blockSize);
        System.arraycopy(abyte0, i, cfbV, cfbV.length - blockSize, blockSize);
        for(int k = 0; k < blockSize; k++)
            abyte1[j + k] = (byte)(cfbOutV[k] ^ abyte0[i + k]);

        return blockSize;
    }

    public void reset()
    {
        System.arraycopy(IV, 0, cfbV, 0, IV.length);
        cipher.reset();
    }

    private byte IV[];
    private byte cfbV[];
    private byte cfbOutV[];
    private int blockSize;
    private BlockCipher cipher;
    private boolean encrypting;
}
