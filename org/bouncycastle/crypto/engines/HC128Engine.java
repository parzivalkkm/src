// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class HC128Engine
    implements StreamCipher
{

    public HC128Engine()
    {
        p = new int[512];
        q = new int[512];
        cnt = 0;
        buf = new byte[4];
        idx = 0;
    }

    private static int f1(int i)
    {
        return rotateRight(i, 7) ^ rotateRight(i, 18) ^ i >>> 3;
    }

    private static int f2(int i)
    {
        return rotateRight(i, 17) ^ rotateRight(i, 19) ^ i >>> 10;
    }

    private int g1(int i, int j, int k)
    {
        return (rotateRight(i, 10) ^ rotateRight(k, 23)) + rotateRight(j, 8);
    }

    private int g2(int i, int j, int k)
    {
        return (rotateLeft(i, 10) ^ rotateLeft(k, 23)) + rotateLeft(j, 8);
    }

    private static int rotateLeft(int i, int j)
    {
        return i << j | i >>> -j;
    }

    private static int rotateRight(int i, int j)
    {
        return i >>> j | i << -j;
    }

    private int h1(int i)
    {
        return q[i & 0xff] + q[(i >> 16 & 0xff) + 256];
    }

    private int h2(int i)
    {
        return p[i & 0xff] + p[(i >> 16 & 0xff) + 256];
    }

    private static int mod1024(int i)
    {
        return i & 0x3ff;
    }

    private static int mod512(int i)
    {
        return i & 0x1ff;
    }

    private static int dim(int i, int j)
    {
        return mod512(i - j);
    }

    private int step()
    {
        int i = mod512(cnt);
        int j;
        if(cnt < 512)
        {
            p[i] += g1(p[dim(i, 3)], p[dim(i, 10)], p[dim(i, 511)]);
            j = h1(p[dim(i, 12)]) ^ p[i];
        } else
        {
            q[i] += g2(q[dim(i, 3)], q[dim(i, 10)], q[dim(i, 511)]);
            j = h2(q[dim(i, 12)]) ^ q[i];
        }
        cnt = mod1024(cnt + 1);
        return j;
    }

    private void init()
    {
        if(key.length != 16)
            throw new IllegalArgumentException("The key must be 128 bit long");
        cnt = 0;
        int ai[] = new int[1280];
        for(int i = 0; i < 16; i++)
            ai[i >> 3] |= key[i] << (i & 7);

        System.arraycopy(ai, 0, ai, 4, 4);
        for(int j = 0; j < iv.length && j < 16; j++)
            ai[(j >> 3) + 8] |= iv[j] << (j & 7);

        System.arraycopy(ai, 8, ai, 12, 4);
        for(int k = 16; k < 1280; k++)
            ai[k] = f2(ai[k - 2]) + ai[k - 7] + f1(ai[k - 15]) + ai[k - 16] + k;

        System.arraycopy(ai, 256, p, 0, 512);
        System.arraycopy(ai, 768, q, 0, 512);
        for(int l = 0; l < 512; l++)
            p[l] = step();

        for(int i1 = 0; i1 < 512; i1++)
            q[i1] = step();

        cnt = 0;
    }

    public String getAlgorithmName()
    {
        return "HC-128";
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
            throw new IllegalArgumentException("Invalid parameter passed to HC128 init - " + cipherparameters.getClass().getName());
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

    private int p[];
    private int q[];
    private int cnt;
    private byte key[];
    private byte iv[];
    private boolean initialised;
    private byte buf[];
    private int idx;
}
