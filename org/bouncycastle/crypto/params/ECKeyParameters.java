// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;


// Referenced classes of package org.bouncycastle.crypto.params:
//            AsymmetricKeyParameter, ECDomainParameters

public class ECKeyParameters extends AsymmetricKeyParameter
{

    protected ECKeyParameters(boolean flag, ECDomainParameters ecdomainparameters)
    {
        super(flag);
        params = ecdomainparameters;
    }

    public ECDomainParameters getParameters()
    {
        return params;
    }

    ECDomainParameters params;
}
