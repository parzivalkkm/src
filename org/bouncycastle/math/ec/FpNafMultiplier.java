// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.math.ec:
//            ECMultiplier, ECPoint, PreCompInfo

class FpNafMultiplier
    implements ECMultiplier
{

    FpNafMultiplier()
    {
    }

    public ECPoint multiply(ECPoint ecpoint, BigInteger biginteger, PreCompInfo precompinfo)
    {
        BigInteger biginteger1 = biginteger;
        BigInteger biginteger2 = biginteger1.multiply(BigInteger.valueOf(3L));
        ECPoint ecpoint1 = ecpoint.negate();
        ECPoint ecpoint2 = ecpoint;
        for(int i = biginteger2.bitLength() - 2; i > 0; i--)
        {
            ecpoint2 = ecpoint2.twice();
            boolean flag = biginteger2.testBit(i);
            boolean flag1 = biginteger1.testBit(i);
            if(flag != flag1)
                ecpoint2 = ecpoint2.add(flag ? ecpoint : ecpoint1);
        }

        return ecpoint2;
    }
}
