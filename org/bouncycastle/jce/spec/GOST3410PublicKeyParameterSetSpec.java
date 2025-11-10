// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.spec;

import java.math.BigInteger;

public class GOST3410PublicKeyParameterSetSpec
{

    public GOST3410PublicKeyParameterSetSpec(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2)
    {
        p = biginteger;
        q = biginteger1;
        a = biginteger2;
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

    public boolean equals(Object obj)
    {
        if(obj instanceof GOST3410PublicKeyParameterSetSpec)
        {
            GOST3410PublicKeyParameterSetSpec gost3410publickeyparametersetspec = (GOST3410PublicKeyParameterSetSpec)obj;
            return a.equals(gost3410publickeyparametersetspec.a) && p.equals(gost3410publickeyparametersetspec.p) && q.equals(gost3410publickeyparametersetspec.q);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return a.hashCode() ^ p.hashCode() ^ q.hashCode();
    }

    private BigInteger p;
    private BigInteger q;
    private BigInteger a;
}
