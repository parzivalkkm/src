// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

public class ECParameterSpec
    implements AlgorithmParameterSpec
{

    public ECParameterSpec(ECCurve eccurve, ECPoint ecpoint, BigInteger biginteger)
    {
        curve = eccurve;
        G = ecpoint;
        n = biginteger;
        h = BigInteger.valueOf(1L);
        seed = null;
    }

    public ECParameterSpec(ECCurve eccurve, ECPoint ecpoint, BigInteger biginteger, BigInteger biginteger1)
    {
        curve = eccurve;
        G = ecpoint;
        n = biginteger;
        h = biginteger1;
        seed = null;
    }

    public ECParameterSpec(ECCurve eccurve, ECPoint ecpoint, BigInteger biginteger, BigInteger biginteger1, byte abyte0[])
    {
        curve = eccurve;
        G = ecpoint;
        n = biginteger;
        h = biginteger1;
        seed = abyte0;
    }

    public ECCurve getCurve()
    {
        return curve;
    }

    public ECPoint getG()
    {
        return G;
    }

    public BigInteger getN()
    {
        return n;
    }

    public BigInteger getH()
    {
        return h;
    }

    public byte[] getSeed()
    {
        return seed;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof ECParameterSpec))
        {
            return false;
        } else
        {
            ECParameterSpec ecparameterspec = (ECParameterSpec)obj;
            return getCurve().equals(ecparameterspec.getCurve()) && getG().equals(ecparameterspec.getG());
        }
    }

    public int hashCode()
    {
        return getCurve().hashCode() ^ getG().hashCode();
    }

    private ECCurve curve;
    private byte seed[];
    private ECPoint G;
    private BigInteger n;
    private BigInteger h;
}
