// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

public class ElGamalParameters
    implements CipherParameters
{

    public ElGamalParameters(BigInteger biginteger, BigInteger biginteger1)
    {
        g = biginteger1;
        p = biginteger;
    }

    public ElGamalParameters(BigInteger biginteger, BigInteger biginteger1, int i)
    {
        g = biginteger1;
        p = biginteger;
        l = i;
    }

    public BigInteger getP()
    {
        return p;
    }

    public BigInteger getG()
    {
        return g;
    }

    public int getL()
    {
        return l;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof ElGamalParameters))
        {
            return false;
        } else
        {
            ElGamalParameters elgamalparameters = (ElGamalParameters)obj;
            return elgamalparameters.getP().equals(p) && elgamalparameters.getG().equals(g) && elgamalparameters.getL() == l;
        }
    }

    public int hashCode()
    {
        return (getP().hashCode() ^ getG().hashCode()) + l;
    }

    private BigInteger g;
    private BigInteger p;
    private int l;
}
