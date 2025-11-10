// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class PGPCFBBlockCipher
    implements BlockCipher
{

    public PGPCFBBlockCipher(BlockCipher blockcipher, boolean flag)
    {
        cipher = blockcipher;
        inlineIv = flag;
        blockSize = blockcipher.getBlockSize();
        IV = new byte[blockSize];
        FR = new byte[blockSize];
        FRE = new byte[blockSize];
        tmp = new byte[blockSize];
    }

    public BlockCipher getUnderlyingCipher()
    {
        return cipher;
    }

    public String getAlgorithmName()
    {
        if(inlineIv)
            return cipher.getAlgorithmName() + "/PGPCFBwithIV";
        else
            return cipher.getAlgorithmName() + "/PGPCFB";
    }

    public int getBlockSize()
    {
        return cipher.getBlockSize();
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(inlineIv)
            return forEncryption ? encryptBlockWithIV(abyte0, i, abyte1, j) : decryptBlockWithIV(abyte0, i, abyte1, j);
        else
            return forEncryption ? encryptBlock(abyte0, i, abyte1, j) : decryptBlock(abyte0, i, abyte1, j);
    }

    public void reset()
    {
        count = 0;
        for(int i = 0; i != FR.length; i++)
            if(inlineIv)
                FR[i] = 0;
            else
                FR[i] = IV[i];

        cipher.reset();
    }

    public void init(boolean flag, CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        forEncryption = flag;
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

    private byte encryptByte(byte byte0, int i)
    {
        return (byte)(FRE[i] ^ byte0);
    }

    private int encryptBlockWithIV(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(i + blockSize > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + blockSize > abyte1.length)
            throw new DataLengthException("output buffer too short");
        if(count == 0)
        {
            cipher.processBlock(FR, 0, FRE, 0);
            for(int k = 0; k < blockSize; k++)
                abyte1[j + k] = encryptByte(IV[k], k);

            System.arraycopy(abyte1, j, FR, 0, blockSize);
            cipher.processBlock(FR, 0, FRE, 0);
            abyte1[j + blockSize] = encryptByte(IV[blockSize - 2], 0);
            abyte1[j + blockSize + 1] = encryptByte(IV[blockSize - 1], 1);
            System.arraycopy(abyte1, j + 2, FR, 0, blockSize);
            cipher.processBlock(FR, 0, FRE, 0);
            for(int l = 0; l < blockSize; l++)
                abyte1[j + blockSize + 2 + l] = encryptByte(abyte0[i + l], l);

            System.arraycopy(abyte1, j + blockSize + 2, FR, 0, blockSize);
            count += 2 * blockSize + 2;
            return 2 * blockSize + 2;
        }
        if(count >= blockSize + 2)
        {
            cipher.processBlock(FR, 0, FRE, 0);
            for(int i1 = 0; i1 < blockSize; i1++)
                abyte1[j + i1] = encryptByte(abyte0[i + i1], i1);

            System.arraycopy(abyte1, j, FR, 0, blockSize);
        }
        return blockSize;
    }

    private int decryptBlockWithIV(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(i + blockSize > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + blockSize > abyte1.length)
            throw new DataLengthException("output buffer too short");
        if(count == 0)
        {
            for(int k = 0; k < blockSize; k++)
                FR[k] = abyte0[i + k];

            cipher.processBlock(FR, 0, FRE, 0);
            count += blockSize;
            return 0;
        }
        if(count == blockSize)
        {
            System.arraycopy(abyte0, i, tmp, 0, blockSize);
            System.arraycopy(FR, 2, FR, 0, blockSize - 2);
            FR[blockSize - 2] = tmp[0];
            FR[blockSize - 1] = tmp[1];
            cipher.processBlock(FR, 0, FRE, 0);
            for(int l = 0; l < blockSize - 2; l++)
                abyte1[j + l] = encryptByte(tmp[l + 2], l);

            System.arraycopy(tmp, 2, FR, 0, blockSize - 2);
            count += 2;
            return blockSize - 2;
        }
        if(count >= blockSize + 2)
        {
            System.arraycopy(abyte0, i, tmp, 0, blockSize);
            abyte1[j + 0] = encryptByte(tmp[0], blockSize - 2);
            abyte1[j + 1] = encryptByte(tmp[1], blockSize - 1);
            System.arraycopy(tmp, 0, FR, blockSize - 2, 2);
            cipher.processBlock(FR, 0, FRE, 0);
            for(int i1 = 0; i1 < blockSize - 2; i1++)
                abyte1[j + i1 + 2] = encryptByte(tmp[i1 + 2], i1);

            System.arraycopy(tmp, 2, FR, 0, blockSize - 2);
        }
        return blockSize;
    }

    private int encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(i + blockSize > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + blockSize > abyte1.length)
            throw new DataLengthException("output buffer too short");
        cipher.processBlock(FR, 0, FRE, 0);
        for(int k = 0; k < blockSize; k++)
            abyte1[j + k] = encryptByte(abyte0[i + k], k);

        for(int l = 0; l < blockSize; l++)
            FR[l] = abyte1[j + l];

        return blockSize;
    }

    private int decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(i + blockSize > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + blockSize > abyte1.length)
            throw new DataLengthException("output buffer too short");
        cipher.processBlock(FR, 0, FRE, 0);
        for(int k = 0; k < blockSize; k++)
            abyte1[j + k] = encryptByte(abyte0[i + k], k);

        for(int l = 0; l < blockSize; l++)
            FR[l] = abyte0[i + l];

        return blockSize;
    }

    private byte IV[];
    private byte FR[];
    private byte FRE[];
    private byte tmp[];
    private BlockCipher cipher;
    private int count;
    private int blockSize;
    private boolean forEncryption;
    private boolean inlineIv;
}
