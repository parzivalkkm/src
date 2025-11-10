// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.crypto.params:
//            AsymmetricKeyParameter

public class RSAKeyParameters extends AsymmetricKeyParameter
{

    public RSAKeyParameters(boolean flag, BigInteger biginteger, BigInteger biginteger1)
    {
        super(flag);
        modulus = biginteger;
        exponent = biginteger1;
    }

    public BigInteger getModulus()
    {
        return modulus;
    }

    public BigInteger getExponent()
    {
        return exponent;
    }

    private BigInteger modulus;
    private BigInteger exponent;
}
