// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class PKCS5S1ParametersGenerator extends PBEParametersGenerator
{

    public PKCS5S1ParametersGenerator(Digest digest1)
    {
        digest = digest1;
    }

    private byte[] generateDerivedKey()
    {
        byte abyte0[] = new byte[digest.getDigestSize()];
        digest.update(password, 0, password.length);
        digest.update(salt, 0, salt.length);
        digest.doFinal(abyte0, 0);
        for(int i = 1; i < iterationCount; i++)
        {
            digest.update(abyte0, 0, abyte0.length);
            digest.doFinal(abyte0, 0);
        }

        return abyte0;
    }

    public CipherParameters generateDerivedParameters(int i)
    {
        i /= 8;
        if(i > digest.getDigestSize())
        {
            throw new IllegalArgumentException("Can't generate a derived key " + i + " bytes long.");
        } else
        {
            byte abyte0[] = generateDerivedKey();
            return new KeyParameter(abyte0, 0, i);
        }
    }

    public CipherParameters generateDerivedParameters(int i, int j)
    {
        i /= 8;
        j /= 8;
        if(i + j > digest.getDigestSize())
        {
            throw new IllegalArgumentException("Can't generate a derived key " + (i + j) + " bytes long.");
        } else
        {
            byte abyte0[] = generateDerivedKey();
            return new ParametersWithIV(new KeyParameter(abyte0, 0, i), abyte0, i, j);
        }
    }

    public CipherParameters generateDerivedMacParameters(int i)
    {
        return generateDerivedParameters(i);
    }

    private Digest digest;
}
