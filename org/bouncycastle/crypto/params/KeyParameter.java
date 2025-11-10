// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class KeyParameter
    implements CipherParameters
{

    public KeyParameter(byte abyte0[])
    {
        this(abyte0, 0, abyte0.length);
    }

    public KeyParameter(byte abyte0[], int i, int j)
    {
        key = new byte[j];
        System.arraycopy(abyte0, i, key, 0, j);
    }

    public byte[] getKey()
    {
        return key;
    }

    private byte key[];
}
