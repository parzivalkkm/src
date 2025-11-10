// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

// Referenced classes of package org.bouncycastle.crypto.params:
//            GOST3410ValidationParameters

public class GOST3410Parameters
    implements CipherParameters
{

    public GOST3410Parameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2)
    {
        p = biginteger;
        q = biginteger1;
        a = biginteger2;
    }

    public GOST3410Parameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, GOST3410ValidationParameters gost3410validationparameters)
    {
        a = biginteger2;
        p = biginteger;
        q = biginteger1;
        validation = gost3410validationparameters;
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

    public GOST3410ValidationParameters getValidationParameters()
    {
        return validation;
    }

    public int hashCode()
    {
        return p.hashCode() ^ q.hashCode() ^ a.hashCode();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof GOST3410Parameters))
        {
            return false;
        } else
        {
            GOST3410Parameters gost3410parameters = (GOST3410Parameters)obj;
            return gost3410parameters.getP().equals(p) && gost3410parameters.getQ().equals(q) && gost3410parameters.getA().equals(a);
        }
    }

    private BigInteger p;
    private BigInteger q;
    private BigInteger a;
    private GOST3410ValidationParameters validation;
}
