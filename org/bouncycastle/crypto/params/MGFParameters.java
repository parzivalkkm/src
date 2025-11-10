// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;

public class MGFParameters
    implements DerivationParameters
{

    public MGFParameters(byte abyte0[])
    {
        this(abyte0, 0, abyte0.length);
    }

    public MGFParameters(byte abyte0[], int i, int j)
    {
        seed = new byte[j];
        System.arraycopy(abyte0, i, seed, 0, j);
    }

    public byte[] getSeed()
    {
        return seed;
    }

    byte seed[];
}
