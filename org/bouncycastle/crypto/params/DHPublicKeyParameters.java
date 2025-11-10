// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.crypto.params:
//            DHKeyParameters, DHParameters

public class DHPublicKeyParameters extends DHKeyParameters
{

    public DHPublicKeyParameters(BigInteger biginteger, DHParameters dhparameters)
    {
        super(false, dhparameters);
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
        if(!(obj instanceof DHPublicKeyParameters))
        {
            return false;
        } else
        {
            DHPublicKeyParameters dhpublickeyparameters = (DHPublicKeyParameters)obj;
            return dhpublickeyparameters.getY().equals(y) && super.equals(obj);
        }
    }

    private BigInteger y;
}
