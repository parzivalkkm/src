// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

public class GOST3410PublicKeySpec
    implements KeySpec
{

    public GOST3410PublicKeySpec(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3)
    {
        y = biginteger;
        p = biginteger1;
        q = biginteger2;
        a = biginteger3;
    }

    public BigInteger getY()
    {
        return y;
    }

    public BigInteger getP()
    {
        return p;
    }

    public BigInteger getQ()
    {
        return q;
    }

    public BigInteger getA()
    {
        return a;
    }

    private BigInteger y;
    private BigInteger p;
    private BigInteger q;
    private BigInteger a;
}
