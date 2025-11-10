// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.*;

public class OpenPGPCFBBlockCipher
    implements BlockCipher
{

    public OpenPGPCFBBlockCipher(BlockCipher blockcipher)
    {
        cipher = blockcipher;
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
        return cipher.getAlgorithmName() + "/OpenPGPCFB";
    }

    public int getBlockSize()
    {
        return cipher.getBlockSize();
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        return forEncryption ? encryptBlock(abyte0, i, abyte1, j) : decryptBlock(abyte0, i, abyte1, j);
    }

    public void reset()
    {
        count = 0;
        System.arraycopy(IV, 0, FR, 0, FR.length);
        cipher.reset();
    }

    public void init(boolean flag, CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        forEncryption = flag;
        reset();
        cipher.init(true, cipherparameters);
    }

    private byte encryptByte(byte byte0, int i)
    {
        return (byte)(FRE[i] ^ byte0);
    }

    private int encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(i + blockSize > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + blockSize > abyte1.length)
            throw new DataLengthException("output buffer too short");
        if(count > blockSize)
        {
            FR[blockSize - 2] = abyte1[j] = encryptByte(abyte0[i], blockSize - 2);
            FR[blockSize - 1] = abyte1[j + 1] = encryptByte(abyte0[i + 1], blockSize - 1);
            cipher.processBlock(FR, 0, FRE, 0);
            for(int k = 2; k < blockSize; k++)
                abyte1[j + k] = encryptByte(abyte0[i + k], k - 2);

            System.arraycopy(abyte1, j + 2, FR, 0, blockSize - 2);
        } else
        if(count == 0)
        {
            cipher.processBlock(FR, 0, FRE, 0);
            for(int l = 0; l < blockSize; l++)
                abyte1[j + l] = encryptByte(abyte0[i + l], l);

            System.arraycopy(abyte1, j, FR, 0, blockSize);
            count += blockSize;
        } else
        if(count == blockSize)
        {
            cipher.processBlock(FR, 0, FRE, 0);
            abyte1[j] = encryptByte(abyte0[i], 0);
            abyte1[j + 1] = encryptByte(abyte0[i + 1], 1);
            System.arraycopy(FR, 2, FR, 0, blockSize - 2);
            System.arraycopy(abyte1, j, FR, blockSize - 2, 2);
            cipher.processBlock(FR, 0, FRE, 0);
            for(int i1 = 2; i1 < blockSize; i1++)
                abyte1[j + i1] = encryptByte(abyte0[i + i1], i1 - 2);

            System.arraycopy(abyte1, j + 2, FR, 0, blockSize - 2);
            count += blockSize;
        }
        return blockSize;
    }

    private int decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
        throws DataLengthException, IllegalStateException
    {
        if(i + blockSize > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + blockSize > abyte1.length)
            throw new DataLengthException("output buffer too short");
        if(count > blockSize)
        {
            System.arraycopy(abyte0, i, tmp, 0, blockSize);
            abyte1[j] = encryptByte(tmp[0], blockSize - 2);
            abyte1[j + 1] = encryptByte(tmp[1], blockSize - 1);
            System.arraycopy(tmp, 0, FR, blockSize - 2, 2);
            cipher.processBlock(FR, 0, FRE, 0);
            for(int k = 2; k < blockSize; k++)
                abyte1[j + k] = encryptByte(tmp[k], k - 2);

            System.arraycopy(tmp, 2, FR, 0, blockSize - 2);
        } else
        if(count == 0)
        {
            cipher.processBlock(FR, 0, FRE, 0);
            for(int l = 0; l < blockSize; l++)
            {
                FR[l] = abyte0[i + l];
                abyte1[l] = encryptByte(abyte0[i + l], l);
            }

            count += blockSize;
        } else
        if(count == blockSize)
        {
            System.arraycopy(abyte0, i, tmp, 0, blockSize);
            cipher.processBlock(FR, 0, FRE, 0);
            abyte1[j] = encryptByte(tmp[0], 0);
            abyte1[j + 1] = encryptByte(tmp[1], 1);
            System.arraycopy(FR, 2, FR, 0, blockSize - 2);
            FR[blockSize - 2] = tmp[0];
            FR[blockSize - 1] = tmp[1];
            cipher.processBlock(FR, 0, FRE, 0);
            for(int i1 = 2; i1 < blockSize; i1++)
            {
                FR[i1 - 2] = abyte0[i + i1];
                abyte1[j + i1] = encryptByte(abyte0[i + i1], i1 - 2);
            }

            count += blockSize;
        }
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
}
