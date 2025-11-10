// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;


// Referenced classes of package org.bouncycastle.crypto.params:
//            AsymmetricKeyParameter, DSAParameters

public class DSAKeyParameters extends AsymmetricKeyParameter
{

    public DSAKeyParameters(boolean flag, DSAParameters dsaparameters)
    {
        super(flag);
        params = dsaparameters;
    }

    public DSAParameters getParameters()
    {
        return params;
    }

    private DSAParameters params;
}
