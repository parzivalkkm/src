// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto;

import java.security.SecureRandom;

// Referenced classes of package org.bouncycastle.crypto:
//            KeyGenerationParameters

public class CipherKeyGenerator
{

    public CipherKeyGenerator()
    {
    }

    public void init(KeyGenerationParameters keygenerationparameters)
    {
        random = keygenerationparameters.getRandom();
        strength = (keygenerationparameters.getStrength() + 7) / 8;
    }

    public byte[] generateKey()
    {
        byte abyte0[] = new byte[strength];
        random.nextBytes(abyte0);
        return abyte0;
    }

    protected SecureRandom random;
    protected int strength;
}
