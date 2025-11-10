// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class ParametersWithSBox
    implements CipherParameters
{

    public ParametersWithSBox(CipherParameters cipherparameters, byte abyte0[])
    {
        parameters = cipherparameters;
        sBox = abyte0;
    }

    public byte[] getSBox()
    {
        return sBox;
    }

    public CipherParameters getParameters()
    {
        return parameters;
    }

    private CipherParameters parameters;
    private byte sBox[];
}
