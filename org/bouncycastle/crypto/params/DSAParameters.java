// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

// Referenced classes of package org.bouncycastle.crypto.params:
//            DSAValidationParameters

public class DSAParameters
    implements CipherParameters
{

    public DSAParameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2)
    {
        g = biginteger2;
        p = biginteger;
        q = biginteger1;
    }

    public DSAParameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, DSAValidationParameters dsavalidationparameters)
    {
        g = biginteger2;
        p = biginteger;
        q = biginteger1;
        validation = dsavalidationparameters;
    }

    public BigInteger getP()
    {
        return p;
    }

    public BigInteger getQ()
    {
        return q;
    }

    public BigInteger getG()
    {
        return g;
    }

    public DSAValidationParameters getValidationParameters()
    {
        return validation;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof DSAParameters))
        {
            return false;
        } else
        {
            DSAParameters dsaparameters = (DSAParameters)obj;
            return dsaparameters.getP().equals(p) && dsaparameters.getQ().equals(q) && dsaparameters.getG().equals(g);
        }
    }

    public int hashCode()
    {
        return getP().hashCode() ^ getQ().hashCode() ^ getG().hashCode();
    }

    private BigInteger g;
    private BigInteger q;
    private BigInteger p;
    private DSAValidationParameters validation;
}
