// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class HC256Engine
    implements StreamCipher
{

    public HC256Engine()
    {
        p = new int[1024];
        q = new int[1024];
        cnt = 0;
        buf = new byte[4];
        idx = 0;
    }

    private int step()
    {
        int i = cnt & 0x3ff;
        int j;
        if(cnt < 1024)
        {
            int k = p[i - 3 & 0x3ff];
            int i1 = p[i - 1023 & 0x3ff];
            p[i] += p[i - 10 & 0x3ff] + (rotateRight(k, 10) ^ rotateRight(i1, 23)) + q[(k ^ i1) & 0x3ff];
            k = p[i - 12 & 0x3ff];
            j = q[k & 0xff] + q[(k >> 8 & 0xff) + 256] + q[(k >> 16 & 0xff) + 512] + q[(k >> 24 & 0xff) + 768] ^ p[i];
        } else
        {
            int l = q[i - 3 & 0x3ff];
            int j1 = q[i - 1023 & 0x3ff];
            q[i] += q[i - 10 & 0x3ff] + (rotateRight(l, 10) ^ rotateRight(j1, 23)) + p[(l ^ j1) & 0x3ff];
            l = q[i - 12 & 0x3ff];
            j = p[l & 0xff] + p[(l >> 8 & 0xff) + 256] + p[(l >> 16 & 0xff) + 512] + p[(l >> 24 & 0xff) + 768] ^ q[i];
        }
        cnt = cnt + 1 & 0x7ff;
        return j;
    }

    private void init()
    {
        if(key.length != 32)
            throw new IllegalArgumentException("The key must be 256 bit long");
        cnt = 0;
        int ai[] = new int[2560];
        for(int i = 0; i < 32; i++)
            ai[i >> 3] |= key[i] << (i & 7);

        for(int j = 0; j < iv.length && j < 32; j++)
            ai[(j >> 3) + 8] |= iv[j] << (j & 7);

        for(int k = 16; k < 2560; k++)
        {
            int i1 = ai[k - 2];
            int j1 = ai[k - 15];
            ai[k] = (rotateRight(i1, 17) ^ rotateRight(i1, 19) ^ i1 >>> 10) + ai[k - 7] + (rotateRight(j1, 7) ^ rotateRight(j1, 18) ^ j1 >>> 3) + ai[k - 16] + k;
        }

        System.arraycopy(ai, 512, p, 0, 1024);
        System.arraycopy(ai, 1536, q, 0, 1024);
        for(int l = 0; l < 4096; l++)
            step();

        cnt = 0;
    }

    public String getAlgorithmName()
    {
        return "HC-256";
    }

    public void init(boolean flag, CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        CipherParameters cipherparameters1 = cipherparameters;
        if(cipherparameters instanceof ParametersWithIV)
        {
            iv = ((ParametersWithIV)cipherparameters).getIV();
            cipherparameters1 = ((ParametersWithIV)cipherparameters).getParameters();
        } else
        {
            iv = new byte[0];
        }
        if(cipherparameters1 instanceof KeyParameter)
        {
            key = ((KeyParameter)cipherparameters1).getKey();
            init();
        } else
        {
            throw new IllegalArgumentException("Invalid parameter passed to HC256 init - " + cipherparameters.getClass().getName());
        }
        initialised = true;
    }

    private byte getByte()
    {
        if(idx == 0)
        {
            int i = step();
            buf[3] = (byte)(i & 0xff);
            i >>= 8;
            buf[2] = (byte)(i & 0xff);
            i >>= 8;
            buf[1] = (byte)(i & 0xff);
            i >>= 8;
            buf[0] = (byte)(i & 0xff);
        }
        byte byte0 = buf[idx];
        idx = idx + 1 & 3;
        return byte0;
    }

    public void processBytes(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws DataLengthException
    {
        if(!initialised)
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        if(i + j > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(k + j > abyte1.length)
            throw new DataLengthException("output buffer too short");
        for(int l = 0; l < j; l++)
            abyte1[k + l] = (byte)(abyte0[i + l] ^ getByte());

    }

    public void reset()
    {
        idx = 0;
        init();
    }

    public byte returnByte(byte byte0)
    {
        return (byte)(byte0 ^ getByte());
    }

    private static int rotateRight(int i, int j)
    {
        return i >>> j | i << -j;
    }

    private int p[];
    private int q[];
    private int cnt;
    private byte key[];
    private byte iv[];
    private boolean initialised;
    private byte buf[];
    private int idx;
}
