// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;

public class ShortenedDigest
    implements ExtendedDigest
{

    public ShortenedDigest(ExtendedDigest extendeddigest, int i)
    {
        if(extendeddigest == null)
            throw new IllegalArgumentException("baseDigest must not be null");
        if(i > extendeddigest.getDigestSize())
        {
            throw new IllegalArgumentException("baseDigest output not large enough to support length");
        } else
        {
            baseDigest = extendeddigest;
            length = i;
            return;
        }
    }

    public String getAlgorithmName()
    {
        return baseDigest.getAlgorithmName() + "(" + length * 8 + ")";
    }

    public int getDigestSize()
    {
        return length;
    }

    public void update(byte byte0)
    {
        baseDigest.update(byte0);
    }

    public void update(byte abyte0[], int i, int j)
    {
        baseDigest.update(abyte0, i, j);
    }

    public int doFinal(byte abyte0[], int i)
    {
        byte abyte1[] = new byte[baseDigest.getDigestSize()];
        baseDigest.doFinal(abyte1, 0);
        System.arraycopy(abyte1, 0, abyte0, i, length);
        return length;
    }

    public void reset()
    {
        baseDigest.reset();
    }

    public int getByteLength()
    {
        return baseDigest.getByteLength();
    }

    private ExtendedDigest baseDigest;
    private int length;
}
