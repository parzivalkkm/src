// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.params.KeyParameter;

public class ISO9797Alg3Mac
    implements Mac
{

    public ISO9797Alg3Mac(BlockCipher blockcipher)
    {
        this(blockcipher, blockcipher.getBlockSize() * 8, null);
    }

    public ISO9797Alg3Mac(BlockCipher blockcipher, BlockCipherPadding blockcipherpadding)
    {
        this(blockcipher, blockcipher.getBlockSize() * 8, blockcipherpadding);
    }

    public ISO9797Alg3Mac(BlockCipher blockcipher, int i)
    {
        this(blockcipher, i, null);
    }

    public ISO9797Alg3Mac(BlockCipher blockcipher, int i, BlockCipherPadding blockcipherpadding)
    {
        if(i % 8 != 0)
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        if(!(blockcipher instanceof DESEngine))
        {
            throw new IllegalArgumentException("cipher must be instance of DESEngine");
        } else
        {
            cipher = new CBCBlockCipher(blockcipher);
            padding = blockcipherpadding;
            macSize = i / 8;
            mac = new byte[blockcipher.getBlockSize()];
            buf = new byte[blockcipher.getBlockSize()];
            bufOff = 0;
            return;
        }
    }

    public String getAlgorithmName()
    {
        return "ISO9797Alg3";
    }

    public void init(CipherParameters cipherparameters)
    {
        reset();
        if(!(cipherparameters instanceof KeyParameter))
            throw new IllegalArgumentException("params must be an instance of KeyParameter");
        KeyParameter keyparameter = (KeyParameter)cipherparameters;
        byte abyte0[] = keyparameter.getKey();
        KeyParameter keyparameter1;
        if(abyte0.length == 16)
        {
            keyparameter1 = new KeyParameter(abyte0, 0, 8);
            lastKey2 = new KeyParameter(abyte0, 8, 8);
            lastKey3 = keyparameter1;
        } else
        if(abyte0.length == 24)
        {
            keyparameter1 = new KeyParameter(abyte0, 0, 8);
            lastKey2 = new KeyParameter(abyte0, 8, 8);
            lastKey3 = new KeyParameter(abyte0, 16, 8);
        } else
        {
            throw new IllegalArgumentException("Key must be either 112 or 168 bit long");
        }
        cipher.init(true, keyparameter1);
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
        {
            for(; bufOff < j; bufOff++)
                buf[bufOff] = 0;

        } else
        {
            if(bufOff == j)
            {
                cipher.processBlock(buf, 0, mac, 0);
                bufOff = 0;
            }
            padding.addPadding(buf, bufOff);
        }
        cipher.processBlock(buf, 0, mac, 0);
        DESEngine desengine = new DESEngine();
        desengine.init(false, lastKey2);
        desengine.processBlock(mac, 0, mac, 0);
        desengine.init(true, lastKey3);
        desengine.processBlock(mac, 0, mac, 0);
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
    private BlockCipherPadding padding;
    private int macSize;
    private KeyParameter lastKey2;
    private KeyParameter lastKey3;
}
