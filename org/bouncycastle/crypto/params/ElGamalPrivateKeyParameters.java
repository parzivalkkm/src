// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.crypto.params:
//            ElGamalKeyParameters, ElGamalParameters

public class ElGamalPrivateKeyParameters extends ElGamalKeyParameters
{

    public ElGamalPrivateKeyParameters(BigInteger biginteger, ElGamalParameters elgamalparameters)
    {
        super(true, elgamalparameters);
        x = biginteger;
    }

    public BigInteger getX()
    {
        return x;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof ElGamalPrivateKeyParameters))
            return false;
        ElGamalPrivateKeyParameters elgamalprivatekeyparameters = (ElGamalPrivateKeyParameters)obj;
        if(!elgamalprivatekeyparameters.getX().equals(x))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        return getX().hashCode();
    }

    private BigInteger x;
}
