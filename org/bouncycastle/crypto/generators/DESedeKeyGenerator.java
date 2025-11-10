// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.generators;

import java.security.SecureRandom;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.DESedeParameters;

// Referenced classes of package org.bouncycastle.crypto.generators:
//            DESKeyGenerator

public class DESedeKeyGenerator extends DESKeyGenerator
{

    public DESedeKeyGenerator()
    {
    }

    public void init(KeyGenerationParameters keygenerationparameters)
    {
        super.init(keygenerationparameters);
        if(strength == 0 || strength == 21)
            strength = 24;
        else
        if(strength == 14)
            strength = 16;
        else
        if(strength != 24 && strength != 16)
            throw new IllegalArgumentException("DESede key must be 192 or 128 bits long.");
    }

    public byte[] generateKey()
    {
        byte abyte0[] = new byte[strength];
        do
        {
            random.nextBytes(abyte0);
            DESedeParameters.setOddParity(abyte0);
        } while(DESedeParameters.isWeakKey(abyte0, 0, abyte0.length));
        return abyte0;
    }
}
