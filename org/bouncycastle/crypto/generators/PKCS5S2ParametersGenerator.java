// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class PKCS5S2ParametersGenerator extends PBEParametersGenerator
{

    public PKCS5S2ParametersGenerator()
    {
        hMac = new HMac(new SHA1Digest());
    }

    private void F(byte abyte0[], byte abyte1[], int i, byte abyte2[], byte abyte3[], int j)
    {
        byte abyte4[] = new byte[hMac.getMacSize()];
        KeyParameter keyparameter = new KeyParameter(abyte0);
        hMac.init(keyparameter);
        if(abyte1 != null)
            hMac.update(abyte1, 0, abyte1.length);
        hMac.update(abyte2, 0, abyte2.length);
        hMac.doFinal(abyte4, 0);
        System.arraycopy(abyte4, 0, abyte3, j, abyte4.length);
        if(i == 0)
            throw new IllegalArgumentException("iteration count must be at least 1.");
        for(int k = 1; k < i; k++)
        {
            hMac.init(keyparameter);
            hMac.update(abyte4, 0, abyte4.length);
            hMac.doFinal(abyte4, 0);
            for(int l = 0; l != abyte4.length; l++)
                abyte3[j + l] ^= abyte4[l];

        }

    }

    private void intToOctet(byte abyte0[], int i)
    {
        abyte0[0] = (byte)(i >>> 24);
        abyte0[1] = (byte)(i >>> 16);
        abyte0[2] = (byte)(i >>> 8);
        abyte0[3] = (byte)i;
    }

    private byte[] generateDerivedKey(int i)
    {
        int j = hMac.getMacSize();
        int k = ((i + j) - 1) / j;
        byte abyte0[] = new byte[4];
        byte abyte1[] = new byte[k * j];
        for(int l = 1; l <= k; l++)
        {
            intToOctet(abyte0, l);
            F(password, salt, iterationCount, abyte0, abyte1, (l - 1) * j);
        }

        return abyte1;
    }

    public CipherParameters generateDerivedParameters(int i)
    {
        i /= 8;
        byte abyte0[] = generateDerivedKey(i);
        return new KeyParameter(abyte0, 0, i);
    }

    public CipherParameters generateDerivedParameters(int i, int j)
    {
        i /= 8;
        j /= 8;
        byte abyte0[] = generateDerivedKey(i + j);
        return new ParametersWithIV(new KeyParameter(abyte0, 0, i), abyte0, i, j);
    }

    public CipherParameters generateDerivedMacParameters(int i)
    {
        return generateDerivedParameters(i);
    }

    private Mac hMac;
}
