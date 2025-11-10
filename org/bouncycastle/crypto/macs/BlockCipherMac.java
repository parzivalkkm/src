// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.modes.CBCBlockCipher;

public class BlockCipherMac
    implements Mac
{

    /**
     * @deprecated Method BlockCipherMac is deprecated
     */

    public BlockCipherMac(BlockCipher blockcipher)
    {
        this(blockcipher, (blockcipher.getBlockSize() * 8) / 2);
    }

    /**
     * @deprecated Method BlockCipherMac is deprecated
     */

    public BlockCipherMac(BlockCipher blockcipher, int i)
    {
        if(i % 8 != 0)
        {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        } else
        {
            cipher = new CBCBlockCipher(blockcipher);
            macSize = i / 8;
            mac = new byte[blockcipher.getBlockSize()];
            buf = new byte[blockcipher.getBlockSize()];
            bufOff = 0;
            return;
        }
    }

    public String getAlgorithmName()
    {
        return cipher.getAlgorithmName();
    }

    public void init(CipherParameters cipherparameters)
    {
        reset();
        cipher.init(true, cipherparameters);
    }

    public int getMacSize()
    {
        return macSize;
    }

    public void update(byte byte0)
    {
        if(bufOff == buf.length)
        {
            cipher.processBlock(buf, 0, mac, 0);
            bufOff = 0;
        }
        buf[bufOff++] = byte0;
    }

    public void update(byte abyte0[], int i, int j)
    {
        if(j < 0)
            throw new IllegalArgumentException("Can't have a negative input length!");
        int k = cipher.getBlockSize();
        int l = 0;
        int i1 = k - bufOff;
        if(j > i1)
        {
            System.arraycopy(abyte0, i, buf, bufOff, i1);
            l += cipher.processBlock(buf, 0, mac, 0);
            bufOff = 0;
            j -= i1;
            for(i += i1; j > k; i += k)
            {
                l += cipher.processBlock(abyte0, i, mac, 0);
                j -= k;
            }

        }
        System.arraycopy(abyte0, i, buf, bufOff, j);
        bufOff += j;
    }

    public int doFinal(byte abyte0[], int i)
    {
        for(int j = cipher.getBlockSize(); bufOff < j; bufOff++)
            buf[bufOff] = 0;

        cipher.processBlock(buf, 0, mac, 0);
        System.arraycopy(mac, 0, abyte0, i, macSize);
        reset();
        return macSize;
    }

    public void reset()
    {
        for(int i = 0; i < buf.length; i++)
            buf[i] = 0;

        bufOff = 0;
        cipher.reset();
    }

    private byte mac[];
    private byte buf[];
    private int bufOff;
    private BlockCipher cipher;
    private int macSize;
}
