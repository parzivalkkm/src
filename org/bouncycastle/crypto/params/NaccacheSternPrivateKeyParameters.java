// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import java.util.Vector;

// Referenced classes of package org.bouncycastle.crypto.params:
//            NaccacheSternKeyParameters

public class NaccacheSternPrivateKeyParameters extends NaccacheSternKeyParameters
{

    public NaccacheSternPrivateKeyParameters(BigInteger biginteger, BigInteger biginteger1, int i, Vector vector, BigInteger biginteger2)
    {
        super(true, biginteger, biginteger1, i);
        smallPrimes = vector;
        phi_n = biginteger2;
    }

    public BigInteger getPhi_n()
    {
        return phi_n;
    }

    public Vector getSmallPrimes()
    {
        return smallPrimes;
    }

    private BigInteger phi_n;
    private Vector smallPrimes;
}
