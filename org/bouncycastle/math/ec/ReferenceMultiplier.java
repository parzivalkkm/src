// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.math.ec:
//            ECMultiplier, ECPoint, ECCurve, PreCompInfo

class ReferenceMultiplier
    implements ECMultiplier
{

    ReferenceMultiplier()
    {
    }

    public ECPoint multiply(ECPoint ecpoint, BigInteger biginteger, PreCompInfo precompinfo)
    {
        ECPoint ecpoint1 = ecpoint.getCurve().getInfinity();
        int i = biginteger.bitLength();
        for(int j = 0; j < i; j++)
        {
            if(biginteger.testBit(j))
                ecpoint1 = ecpoint1.add(ecpoint);
            ecpoint = ecpoint.twice();
        }

        return ecpoint1;
    }
}
