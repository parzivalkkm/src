// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.crypto.params:
//            DSAKeyParameters, DSAParameters

public class DSAPublicKeyParameters extends DSAKeyParameters
{

    public DSAPublicKeyParameters(BigInteger biginteger, DSAParameters dsaparameters)
    {
        super(false, dsaparameters);
        y = biginteger;
    }

    public BigInteger getY()
    {
        return y;
    }

    private BigInteger y;
}
