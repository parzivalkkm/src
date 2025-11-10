// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class ParametersWithSalt
    implements CipherParameters
{

    public ParametersWithSalt(CipherParameters cipherparameters, byte abyte0[])
    {
        this(cipherparameters, abyte0, 0, abyte0.length);
    }

    public ParametersWithSalt(CipherParameters cipherparameters, byte abyte0[], int i, int j)
    {
        salt = new byte[j];
        parameters = cipherparameters;
        System.arraycopy(abyte0, i, salt, 0, j);
    }

    public byte[] getSalt()
    {
        return salt;
    }

    public CipherParameters getParameters()
    {
        return parameters;
    }

    private byte salt[];
    private CipherParameters parameters;
}
