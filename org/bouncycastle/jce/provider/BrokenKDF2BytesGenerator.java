// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KDFParameters;

public class BrokenKDF2BytesGenerator
    implements DerivationFunction
{

    public BrokenKDF2BytesGenerator(Digest digest1)
    {
        digest = digest1;
    }

    public void init(DerivationParameters derivationparameters)
    {
        if(!(derivationparameters instanceof KDFParameters))
        {
            throw new IllegalArgumentException("KDF parameters required for KDF2Generator");
        } else
        {
            KDFParameters kdfparameters = (KDFParameters)derivationparameters;
            shared = kdfparameters.getSharedSecret();
            iv = kdfparameters.getIV();
            return;
        }
    }

    public Digest getDigest()
    {
        return digest;
    }

    public int generateBytes(byte abyte0[], int i, int j)
        throws DataLengthException, IllegalArgumentException
    {
        if(abyte0.length - j < i)
            throw new DataLengthException("output buffer too small");
        long l = j * 8;
        if(l > (long)(digest.getDigestSize() * 8) * 29L)
            new IllegalArgumentException("Output length to large");
        int k = (int)(l / (long)digest.getDigestSize());
        byte abyte1[] = null;
        abyte1 = new byte[digest.getDigestSize()];
        for(int i1 = 1; i1 <= k; i1++)
        {
            digest.update(shared, 0, shared.length);
            digest.update((byte)(i1 & 0xff));
            digest.update((byte)(i1 >> 8 & 0xff));
            digest.update((byte)(i1 >> 16 & 0xff));
            digest.update((byte)(i1 >> 24 & 0xff));
            digest.update(iv, 0, iv.length);
            digest.doFinal(abyte1, 0);
            if(j - i > abyte1.length)
            {
                System.arraycopy(abyte1, 0, abyte0, i, abyte1.length);
                i += abyte1.length;
            } else
            {
                System.arraycopy(abyte1, 0, abyte0, i, j - i);
            }
        }

        digest.reset();
        return j;
    }

    private Digest digest;
    private byte shared[];
    private byte iv[];
}
