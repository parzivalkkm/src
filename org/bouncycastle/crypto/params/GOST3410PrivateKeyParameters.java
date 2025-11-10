// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.crypto.params:
//            GOST3410KeyParameters, GOST3410Parameters

public class GOST3410PrivateKeyParameters extends GOST3410KeyParameters
{

    public GOST3410PrivateKeyParameters(BigInteger biginteger, GOST3410Parameters gost3410parameters)
    {
        super(true, gost3410parameters);
        x = biginteger;
    }

    public BigInteger getX()
    {
        return x;
    }

    private BigInteger x;
}
