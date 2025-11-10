// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.agreement.kdf;

import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.crypto.DerivationParameters;

public class DHKDFParameters
    implements DerivationParameters
{

    public DHKDFParameters(DERObjectIdentifier derobjectidentifier, int i, byte abyte0[])
    {
        algorithm = derobjectidentifier;
        keySize = i;
        z = abyte0;
        extraInfo = null;
    }

    public DHKDFParameters(DERObjectIdentifier derobjectidentifier, int i, byte abyte0[], byte abyte1[])
    {
        algorithm = derobjectidentifier;
        keySize = i;
        z = abyte0;
        extraInfo = abyte1;
    }

    public DERObjectIdentifier getAlgorithm()
    {
        return algorithm;
    }

    public int getKeySize()
    {
        return keySize;
    }

    public byte[] getZ()
    {
        return z;
    }

    public byte[] getExtraInfo()
    {
        return extraInfo;
    }

    private final DERObjectIdentifier algorithm;
    private final int keySize;
    private final byte z[];
    private final byte extraInfo[];
}
