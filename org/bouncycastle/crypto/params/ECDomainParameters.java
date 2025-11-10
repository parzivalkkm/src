// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.math.ec.*;

public class ECDomainParameters
    implements ECConstants
{

    public ECDomainParameters(ECCurve eccurve, ECPoint ecpoint, BigInteger biginteger)
    {
        curve = eccurve;
        G = ecpoint;
        n = biginteger;
        h = ECConstants.ONE;
        seed = null;
    }

    public ECDomainParameters(ECCurve eccurve, ECPoint ecpoint, BigInteger biginteger, BigInteger biginteger1)
    {
        curve = eccurve;
        G = ecpoint;
        n = biginteger;
        h = biginteger1;
        seed = null;
    }

    public ECDomainParameters(ECCurve eccurve, ECPoint ecpoint, BigInteger biginteger, BigInteger biginteger1, byte abyte0[])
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

    ECCurve curve;
    byte seed[];
    ECPoint G;
    BigInteger n;
    BigInteger h;
}
