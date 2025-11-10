// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.ISO7816d4Padding;

public class CMac
    implements Mac
{

    public CMac(BlockCipher blockcipher)
    {
        this(blockcipher, blockcipher.getBlockSize() * 8);
    }

    public CMac(BlockCipher blockcipher, int i)
    {
        if(i % 8 != 0)
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        if(i > blockcipher.getBlockSize() * 8)
            throw new IllegalArgumentException("MAC size must be less or equal to " + blockcipher.getBlockSize() * 8);
        if(blockcipher.getBlockSize() != 8 && blockcipher.getBlockSize() != 16)
        {
            throw new IllegalArgumentException("Block size must be either 64 or 128 bits");
        } else
        {
            cipher = new CBCBlockCipher(blockcipher);
            macSize = i / 8;
            mac = new byte[blockcipher.getBlockSize()];
            buf = new byte[blockcipher.getBlockSize()];
            ZEROES = new byte[blockcipher.getBlockSize()];
            bufOff = 0;
            return;
        }
    }

    public String getAlgorithmName()
    {
        return cipher.getAlgorithmName();
    }

    private final byte[] doubleLu(byte abyte0[])
    {
        int i = (abyte0[0] & 0xff) >> 7;
        byte abyte1[] = new byte[abyte0.length];
        for(int j = 0; j < abyte0.length - 1; j++)
            abyte1[j] = (byte)((abyte0[j] << 1) + ((abyte0[j + 1] & 0xff) >> 7));

        abyte1[abyte0.length - 1] = (byte)(abyte0[abyte0.length - 1] << 1);
        if(i == 1)
            abyte1[abyte0.length - 1] ^= ((byte)(abyte0.length != 16 ? 27 : 0x87));
        return abyte1;
    }

    public void init(CipherParameters cipherparameters)
    {
        reset();
        cipher.init(true, cipherparameters);
        L = new byte[ZEROES.length];
        cipher.processBlock(ZEROES, 0, L, 0);
        Lu = doubleLu(L);
        Lu2 = doubleLu(Lu);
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
        int l = k - bufOff;
        if(j > l)
        {
            System.arraycopy(abyte0, i, buf, bufOff, l);
            cipher.processBlock(buf, 0, mac, 0);
            bufOff = 0;
            j -= l;
            for(i += l; j > k; i += k)
            {
                cipher.processBlock(abyte0, i, mac, 0);
                j -= k;
            }

        }
        System.arraycopy(abyte0, i, buf, bufOff, j);
        bufOff += j;
    }

    public int doFinal(byte abyte0[], int i)
    {
        int j = cipher.getBlockSize();
        byte abyte1[];
        if(bufOff == j)
        {
            abyte1 = Lu;
        } else
        {
            (new ISO7816d4Padding()).addPadding(buf, bufOff);
            abyte1 = Lu2;
        }
        for(int k = 0; k < mac.length; k++)
            buf[k] ^= abyte1[k];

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

    private static final byte CONSTANT_128 = -121;
    private static final byte CONSTANT_64 = 27;
    private byte ZEROES[];
    private byte mac[];
    private byte buf[];
    private int bufOff;
    private BlockCipher cipher;
    private int macSize;
    private byte L[];
    private byte Lu[];
    private byte Lu2[];
}
