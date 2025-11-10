// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class RC5Parameters
    implements CipherParameters
{

    public RC5Parameters(byte abyte0[], int i)
    {
        if(abyte0.length > 255)
        {
            throw new IllegalArgumentException("RC5 key length can be no greater than 255");
        } else
        {
            key = new byte[abyte0.length];
            rounds = i;
            System.arraycopy(abyte0, 0, key, 0, abyte0.length);
            return;
        }
    }

    public byte[] getKey()
    {
        return key;
    }

    public int getRounds()
    {
        return rounds;
    }

    private byte key[];
    private int rounds;
}
