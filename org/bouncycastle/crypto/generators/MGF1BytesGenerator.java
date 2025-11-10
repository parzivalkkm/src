// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.MGFParameters;

public class MGF1BytesGenerator
    implements DerivationFunction
{

    public MGF1BytesGenerator(Digest digest1)
    {
        digest = digest1;
        hLen = digest1.getDigestSize();
    }

    public void init(DerivationParameters derivationparameters)
    {
        if(!(derivationparameters instanceof MGFParameters))
        {
            throw new IllegalArgumentException("MGF parameters required for MGF1Generator");
        } else
        {
            MGFParameters mgfparameters = (MGFParameters)derivationparameters;
            seed = mgfparameters.getSeed();
            return;
        }
    }

    public Digest getDigest()
    {
        return digest;
    }

    private void ItoOSP(int i, byte abyte0[])
    {
        abyte0[0] = (byte)(i >>> 24);
        abyte0[1] = (byte)(i >>> 16);
        abyte0[2] = (byte)(i >>> 8);
        abyte0[3] = (byte)(i >>> 0);
    }

    public int generateBytes(byte abyte0[], int i, int j)
        throws DataLengthException, IllegalArgumentException
    {
        if(abyte0.length - j < i)
            throw new DataLengthException("output buffer too small");
        byte abyte1[] = new byte[hLen];
        byte abyte2[] = new byte[4];
        int k = 0;
        digest.reset();
        if(j > hLen)
            do
            {
                ItoOSP(k, abyte2);
                digest.update(seed, 0, seed.length);
                digest.update(abyte2, 0, abyte2.length);
                digest.doFinal(abyte1, 0);
                System.arraycopy(abyte1, 0, abyte0, i + k * hLen, hLen);
            } while(++k < j / hLen);
        if(k * hLen < j)
        {
            ItoOSP(k, abyte2);
            digest.update(seed, 0, seed.length);
            digest.update(abyte2, 0, abyte2.length);
            digest.doFinal(abyte1, 0);
            System.arraycopy(abyte1, 0, abyte0, i + k * hLen, j - k * hLen);
        }
        return j;
    }

    private Digest digest;
    private byte seed[];
    private int hLen;
}
