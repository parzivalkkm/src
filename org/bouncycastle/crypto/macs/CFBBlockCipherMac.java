// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;

// Referenced classes of package org.bouncycastle.crypto.macs:
//            MacCFBBlockCipher

public class CFBBlockCipherMac
    implements Mac
{

    public CFBBlockCipherMac(BlockCipher blockcipher)
    {
        this(blockcipher, 8, (blockcipher.getBlockSize() * 8) / 2, null);
    }

    public CFBBlockCipherMac(BlockCipher blockcipher, BlockCipherPadding blockcipherpadding)
    {
        this(blockcipher, 8, (blockcipher.getBlockSize() * 8) / 2, blockcipherpadding);
    }

    public CFBBlockCipherMac(BlockCipher blockcipher, int i, int j)
    {
        this(blockcipher, i, j, null);
    }

    public CFBBlockCipherMac(BlockCipher blockcipher, int i, int j, BlockCipherPadding blockcipherpadding)
    {
        padding = null;
        if(j % 8 != 0)
        {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        } else
        {
            mac = new byte[blockcipher.getBlockSize()];
            cipher = new MacCFBBlockCipher(blockcipher, i);
            padding = blockcipherpadding;
            macSize = j / 8;
            buf = new byte[cipher.getBlockSize()];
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
        cipher.init(cipherparameters);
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
        int j = cipher.getBlockSize();
        if(padding == null)
            for(; bufOff < j; bufOff++)
                buf[bufOff] = 0;

        else
            padding.addPadding(buf, bufOff);
        cipher.processBlock(buf, 0, mac, 0);
        cipher.getMacBlock(mac);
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
    private MacCFBBlockCipher cipher;
    private BlockCipherPadding padding;
    private int macSize;
}
