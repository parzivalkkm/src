// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.crypto.params:
//            DHKeyParameters, DHParameters

public class DHPrivateKeyParameters extends DHKeyParameters
{

    public DHPrivateKeyParameters(BigInteger biginteger, DHParameters dhparameters)
    {
        super(true, dhparameters);
        x = biginteger;
    }

    public BigInteger getX()
    {
        return x;
    }

    public int hashCode()
    {
        return x.hashCode() ^ super.hashCode();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof DHPrivateKeyParameters))
        {
            return false;
        } else
        {
            DHPrivateKeyParameters dhprivatekeyparameters = (DHPrivateKeyParameters)obj;
            return dhprivatekeyparameters.getX().equals(x) && super.equals(obj);
        }
    }

    private BigInteger x;
}
