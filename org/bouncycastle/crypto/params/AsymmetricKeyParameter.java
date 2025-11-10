// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class AsymmetricKeyParameter
    implements CipherParameters
{

    public AsymmetricKeyParameter(boolean flag)
    {
        privateKey = flag;
    }

    public boolean isPrivate()
    {
        return privateKey;
    }

    boolean privateKey;
}
