// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

// Referenced classes of package org.bouncycastle.crypto.params:
//            DHValidationParameters

public class DHParameters
    implements CipherParameters
{

    public DHParameters(BigInteger biginteger, BigInteger biginteger1)
    {
        this(biginteger, biginteger1, null, 160, 0, null, null);
    }

    public DHParameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2)
    {
        this(biginteger, biginteger1, biginteger2, 160, 0, null, null);
    }

    public DHParameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i)
    {
        this(biginteger, biginteger1, biginteger2, i, i, null, null);
    }

    public DHParameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i, int k)
    {
        this(biginteger, biginteger1, biginteger2, i, k, null, null);
    }

    public DHParameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, DHValidationParameters dhvalidationparameters)
    {
        this(biginteger, biginteger1, biginteger2, 160, 0, biginteger3, dhvalidationparameters);
    }

    public DHParameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i, int k, BigInteger biginteger3, DHValidationParameters dhvalidationparameters)
    {
        m = 160;
        if(k != 0 && i > k)
        {
            throw new IllegalArgumentException("l value must be greater than m value if provided");
        } else
        {
            g = biginteger1;
            p = biginteger;
            q = biginteger2;
            m = i;
            l = k;
            j = biginteger3;
            validation = dhvalidationparameters;
            return;
        }
    }

    public BigInteger getP()
    {
        return p;
    }

    public BigInteger getG()
    {
        return g;
    }

    public BigInteger getQ()
    {
        return q;
    }

    public BigInteger getJ()
    {
        return j;
    }

    public int getM()
    {
        return m;
    }

    public int getL()
    {
        return l;
    }

    public DHValidationParameters getValidationParameters()
    {
        return validation;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof DHParameters))
            return false;
        DHParameters dhparameters = (DHParameters)obj;
        if(getQ() != null)
        {
            if(!getQ().equals(dhparameters.getQ()))
                return false;
        } else
        if(dhparameters.getQ() != null)
            return false;
        return dhparameters.getP().equals(p) && dhparameters.getG().equals(g);
    }

    public int hashCode()
    {
        return getP().hashCode() ^ getG().hashCode() ^ (getQ() == null ? 0 : getQ().hashCode());
    }

    private static final int DEFAULT_MINIMUM_LENGTH = 160;
    private BigInteger g;
    private BigInteger p;
    private BigInteger q;
    private BigInteger j;
    private int m;
    private int l;
    private DHValidationParameters validation;
}
