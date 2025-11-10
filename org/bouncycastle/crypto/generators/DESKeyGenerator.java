// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.params.DESParameters;

public class DESKeyGenerator extends CipherKeyGenerator
{

    public DESKeyGenerator()
    {
    }

    public byte[] generateKey()
    {
        byte abyte0[] = new byte[8];
        do
        {
            random.nextBytes(abyte0);
            DESParameters.setOddParity(abyte0);
        } while(DESParameters.isWeakKey(abyte0, 0));
        return abyte0;
    }
}
