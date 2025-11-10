// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.crypto.params:
//            ElGamalKeyParameters, ElGamalParameters

public class ElGamalPublicKeyParameters extends ElGamalKeyParameters
{

    public ElGamalPublicKeyParameters(BigInteger biginteger, ElGamalParameters elgamalparameters)
    {
        super(false, elgamalparameters);
        y = biginteger;
    }

    public BigInteger getY()
    {
        return y;
    }

    public int hashCode()
    {
        return y.hashCode() ^ super.hashCode();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof ElGamalPublicKeyParameters))
        {
            return false;
        } else
        {
            ElGamalPublicKeyParameters elgamalpublickeyparameters = (ElGamalPublicKeyParameters)obj;
            return elgamalpublickeyparameters.getY().equals(y) && super.equals(obj);
        }
    }

    private BigInteger y;
}
