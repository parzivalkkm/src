// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.math.ec:
//            ECPoint, ECCurve

public class ECAlgorithms
{

    public ECAlgorithms()
    {
    }

    public static ECPoint sumOfTwoMultiplies(ECPoint ecpoint, BigInteger biginteger, ECPoint ecpoint1, BigInteger biginteger1)
    {
        ECCurve eccurve = ecpoint.getCurve();
        if(!eccurve.equals(ecpoint1.getCurve()))
            throw new IllegalArgumentException("P and Q must be on same curve");
        else
            return implShamirsTrick(ecpoint, biginteger, ecpoint1, biginteger1);
    }

    public static ECPoint shamirsTrick(ECPoint ecpoint, BigInteger biginteger, ECPoint ecpoint1, BigInteger biginteger1)
    {
        if(!ecpoint.getCurve().equals(ecpoint1.getCurve()))
            throw new IllegalArgumentException("P and Q must be on same curve");
        else
            return implShamirsTrick(ecpoint, biginteger, ecpoint1, biginteger1);
    }

    private static ECPoint implShamirsTrick(ECPoint ecpoint, BigInteger biginteger, ECPoint ecpoint1, BigInteger biginteger1)
    {
        int i = Math.max(biginteger.bitLength(), biginteger1.bitLength());
        ECPoint ecpoint2 = ecpoint.add(ecpoint1);
        ECPoint ecpoint3 = ecpoint.getCurve().getInfinity();
        for(int j = i - 1; j >= 0; j--)
        {
            ecpoint3 = ecpoint3.twice();
            if(biginteger.testBit(j))
            {
                if(biginteger1.testBit(j))
                    ecpoint3 = ecpoint3.add(ecpoint2);
                else
                    ecpoint3 = ecpoint3.add(ecpoint);
                continue;
            }
            if(biginteger1.testBit(j))
                ecpoint3 = ecpoint3.add(ecpoint1);
        }

        return ecpoint3;
    }
}
