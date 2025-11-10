// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.ISO18033KDFParameters;
import org.bouncycastle.crypto.params.KDFParameters;

public class BaseKDFBytesGenerator
    implements DerivationFunction
{

    protected BaseKDFBytesGenerator(int i, Digest digest1)
    {
        counterStart = i;
        digest = digest1;
    }

    public void init(DerivationParameters derivationparameters)
    {
        if(derivationparameters instanceof KDFParameters)
        {
            KDFParameters kdfparameters = (KDFParameters)derivationparameters;
            shared = kdfparameters.getSharedSecret();
            iv = kdfparameters.getIV();
        } else
        if(derivationparameters instanceof ISO18033KDFParameters)
        {
            ISO18033KDFParameters iso18033kdfparameters = (ISO18033KDFParameters)derivationparameters;
            shared = iso18033kdfparameters.getSeed();
            iv = null;
        } else
        {
            throw new IllegalArgumentException("KDF parameters required for KDF2Generator");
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
        long l = j;
        int k = digest.getDigestSize();
        if(l > 0x1ffffffffL)
            throw new IllegalArgumentException("Output length too large");
        int i1 = (int)(((l + (long)k) - 1L) / (long)k);
        byte abyte1[] = null;
        abyte1 = new byte[digest.getDigestSize()];
        int j1 = counterStart;
        for(int k1 = 0; k1 < i1; k1++)
        {
            digest.update(shared, 0, shared.length);
            digest.update((byte)(j1 >> 24));
            digest.update((byte)(j1 >> 16));
            digest.update((byte)(j1 >> 8));
            digest.update((byte)j1);
            if(iv != null)
                digest.update(iv, 0, iv.length);
            digest.doFinal(abyte1, 0);
            if(j > k)
            {
                System.arraycopy(abyte1, 0, abyte0, i, k);
                i += k;
                j -= k;
            } else
            {
                System.arraycopy(abyte1, 0, abyte0, i, j);
            }
            j1++;
        }

        digest.reset();
        return j;
    }

    private int counterStart;
    private Digest digest;
    private byte shared[];
    private byte iv[];
}
