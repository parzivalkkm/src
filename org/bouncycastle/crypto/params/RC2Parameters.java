// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class RC2Parameters
    implements CipherParameters
{

    public RC2Parameters(byte abyte0[])
    {
        this(abyte0, abyte0.length <= 128 ? abyte0.length * 8 : 1024);
    }

    public RC2Parameters(byte abyte0[], int i)
    {
        key = new byte[abyte0.length];
        bits = i;
        System.arraycopy(abyte0, 0, key, 0, abyte0.length);
    }

    public byte[] getKey()
    {
        return key;
    }

    public int getEffectiveKeyBits()
    {
        return bits;
    }

    private byte key[];
    private int bits;
}
