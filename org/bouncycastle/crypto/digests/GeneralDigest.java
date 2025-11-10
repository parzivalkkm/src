// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;

public abstract class GeneralDigest
    implements ExtendedDigest
{

    protected GeneralDigest()
    {
        xBuf = new byte[4];
        xBufOff = 0;
    }

    protected GeneralDigest(GeneralDigest generaldigest)
    {
        xBuf = new byte[generaldigest.xBuf.length];
        System.arraycopy(generaldigest.xBuf, 0, xBuf, 0, generaldigest.xBuf.length);
        xBufOff = generaldigest.xBufOff;
        byteCount = generaldigest.byteCount;
    }

    public void update(byte byte0)
    {
        xBuf[xBufOff++] = byte0;
        if(xBufOff == xBuf.length)
        {
            processWord(xBuf, 0);
            xBufOff = 0;
        }
        byteCount++;
    }

    public void update(byte abyte0[], int i, int j)
    {
        for(; xBufOff != 0 && j > 0; j--)
        {
            update(abyte0[i]);
            i++;
        }

        while(j > xBuf.length) 
        {
            processWord(abyte0, i);
            i += xBuf.length;
            j -= xBuf.length;
            byteCount += xBuf.length;
        }
        for(; j > 0; j--)
        {
            update(abyte0[i]);
            i++;
        }

    }

    public void finish()
    {
        long l = byteCount << 3;
        update((byte)-128);
        while(xBufOff != 0) 
            update((byte)0);
        processLength(l);
        processBlock();
    }

    public void reset()
    {
        byteCount = 0L;
        xBufOff = 0;
        for(int i = 0; i < xBuf.length; i++)
            xBuf[i] = 0;

    }

    public int getByteLength()
    {
        return 64;
    }

    protected abstract void processWord(byte abyte0[], int i);

    protected abstract void processLength(long l);

    protected abstract void processBlock();

    private static final int BYTE_LENGTH = 64;
    private byte xBuf[];
    private int xBufOff;
    private long byteCount;
}
