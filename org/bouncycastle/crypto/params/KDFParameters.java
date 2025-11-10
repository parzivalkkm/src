// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;

public class KDFParameters
    implements DerivationParameters
{

    public KDFParameters(byte abyte0[], byte abyte1[])
    {
        shared = abyte0;
        iv = abyte1;
    }

    public byte[] getSharedSecret()
    {
        return shared;
    }

    public byte[] getIV()
    {
        return iv;
    }

    byte iv[];
    byte shared[];
}
