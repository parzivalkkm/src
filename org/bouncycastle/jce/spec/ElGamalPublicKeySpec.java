// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.spec;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.jce.spec:
//            ElGamalKeySpec, ElGamalParameterSpec

public class ElGamalPublicKeySpec extends ElGamalKeySpec
{

    public ElGamalPublicKeySpec(BigInteger biginteger, ElGamalParameterSpec elgamalparameterspec)
    {
        super(elgamalparameterspec);
        y = biginteger;
    }

    public BigInteger getY()
    {
        return y;
    }

    private BigInteger y;
}
