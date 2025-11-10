// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

class OldPKCS12ParametersGenerator extends PBEParametersGenerator
{

    public OldPKCS12ParametersGenerator(Digest digest1)
    {
        digest = digest1;
        if(digest1 instanceof MD5Digest)
        {
            u = 16;
            v = 64;
        } else
        if(digest1 instanceof SHA1Digest)
        {
            u = 20;
            v = 64;
        } else
        if(digest1 instanceof RIPEMD160Digest)
        {
            u = 20;
            v = 64;
        } else
        {
            throw new IllegalArgumentException("Digest " + digest1.getAlgorithmName() + " unsupported");
        }
    }

    private void adjust(byte abyte0[], int i, byte abyte1[])
    {
        int j = (abyte1[abyte1.length - 1] & 0xff) + (abyte0[(i + abyte1.length) - 1] & 0xff) + 1;
        abyte0[(i + abyte1.length) - 1] = (byte)j;
        j >>>= 8;
        for(int k = abyte1.length - 2; k >= 0; k--)
        {
            j += (abyte1[k] & 0xff) + (abyte0[i + k] & 0xff);
            abyte0[i + k] = (byte)j;
            j >>>= 8;
        }

    }

    private byte[] generateDerivedKey(int i, int j)
    {
        byte abyte0[] = new byte[v];
        byte abyte1[] = new byte[j];
        for(int k = 0; k != abyte0.length; k++)
            abyte0[k] = (byte)i;

        byte abyte2[];
        if(salt != null && salt.length != 0)
        {
            abyte2 = new byte[v * (((salt.length + v) - 1) / v)];
            for(int l = 0; l != abyte2.length; l++)
                abyte2[l] = salt[l % salt.length];

        } else
        {
            abyte2 = new byte[0];
        }
        byte abyte3[];
        if(password != null && password.length != 0)
        {
            abyte3 = new byte[v * (((password.length + v) - 1) / v)];
            for(int i1 = 0; i1 != abyte3.length; i1++)
                abyte3[i1] = password[i1 % password.length];

        } else
        {
            abyte3 = new byte[0];
        }
        byte abyte4[] = new byte[abyte2.length + abyte3.length];
        System.arraycopy(abyte2, 0, abyte4, 0, abyte2.length);
        System.arraycopy(abyte3, 0, abyte4, abyte2.length, abyte3.length);
        byte abyte5[] = new byte[v];
        int j1 = ((j + u) - 1) / u;
        for(int k1 = 1; k1 <= j1; k1++)
        {
            byte abyte6[] = new byte[u];
            digest.update(abyte0, 0, abyte0.length);
            digest.update(abyte4, 0, abyte4.length);
            digest.doFinal(abyte6, 0);
            for(int l1 = 1; l1 != iterationCount; l1++)
            {
                digest.update(abyte6, 0, abyte6.length);
                digest.doFinal(abyte6, 0);
            }

            for(int i2 = 0; i2 != abyte5.length; i2++)
                abyte5[k1] = abyte6[i2 % abyte6.length];

            for(int j2 = 0; j2 != abyte4.length / v; j2++)
                adjust(abyte4, j2 * v, abyte5);

            if(k1 == j1)
                System.arraycopy(abyte6, 0, abyte1, (k1 - 1) * u, abyte1.length - (k1 - 1) * u);
            else
                System.arraycopy(abyte6, 0, abyte1, (k1 - 1) * u, abyte6.length);
        }

        return abyte1;
    }

    public CipherParameters generateDerivedParameters(int i)
    {
        i /= 8;
        byte abyte0[] = generateDerivedKey(1, i);
        return new KeyParameter(abyte0, 0, i);
    }

    public CipherParameters generateDerivedParameters(int i, int j)
    {
        i /= 8;
        j /= 8;
        byte abyte0[] = generateDerivedKey(1, i);
        byte abyte1[] = generateDerivedKey(2, j);
        return new ParametersWithIV(new KeyParameter(abyte0, 0, i), abyte1, 0, j);
    }

    public CipherParameters generateDerivedMacParameters(int i)
    {
        i /= 8;
        byte abyte0[] = generateDerivedKey(3, i);
        return new KeyParameter(abyte0, 0, i);
    }

    public static final int KEY_MATERIAL = 1;
    public static final int IV_MATERIAL = 2;
    public static final int MAC_MATERIAL = 3;
    private Digest digest;
    private int u;
    private int v;
}
