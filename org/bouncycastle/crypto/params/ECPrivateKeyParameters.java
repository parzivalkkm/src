// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.crypto.params:
//            ECKeyParameters, ECDomainParameters

public class ECPrivateKeyParameters extends ECKeyParameters
{

    public ECPrivateKeyParameters(BigInteger biginteger, ECDomainParameters ecdomainparameters)
    {
        super(true, ecdomainparameters);
        d = biginteger;
    }

    public BigInteger getD()
    {
        return d;
    }

    BigInteger d;
}
