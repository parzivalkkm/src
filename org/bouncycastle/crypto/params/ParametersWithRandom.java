// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;

public class ParametersWithRandom
    implements CipherParameters
{

    public ParametersWithRandom(CipherParameters cipherparameters, SecureRandom securerandom)
    {
        random = securerandom;
        parameters = cipherparameters;
    }

    public ParametersWithRandom(CipherParameters cipherparameters)
    {
        this(cipherparameters, new SecureRandom());
    }

    public SecureRandom getRandom()
    {
        return random;
    }

    public CipherParameters getParameters()
    {
        return parameters;
    }

    private SecureRandom random;
    private CipherParameters parameters;
}
