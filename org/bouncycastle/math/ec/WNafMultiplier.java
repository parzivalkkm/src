// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.math.ec:
//            WNafPreCompInfo, ECPoint, ECMultiplier, ECCurve, 
//            PreCompInfo

class WNafMultiplier
    implements ECMultiplier
{

    WNafMultiplier()
    {
    }

    public byte[] windowNaf(byte byte0, BigInteger biginteger)
    {
        byte abyte0[] = new byte[biginteger.bitLength() + 1];
        int i = (short)(1 << byte0);
        BigInteger biginteger1 = BigInteger.valueOf(i);
        int j = 0;
        int k = 0;
        while(biginteger.signum() > 0) 
        {
            if(biginteger.testBit(0))
            {
                BigInteger biginteger2 = biginteger.mod(biginteger1);
                if(biginteger2.testBit(byte0 - 1))
                    abyte0[j] = (byte)(biginteger2.intValue() - i);
                else
                    abyte0[j] = (byte)biginteger2.intValue();
                biginteger = biginteger.subtract(BigInteger.valueOf(abyte0[j]));
                k = j;
            } else
            {
                abyte0[j] = 0;
            }
            biginteger = biginteger.shiftRight(1);
            j++;
        }
        byte abyte1[] = new byte[++k];
        System.arraycopy(abyte0, 0, abyte1, 0, k);
        return abyte1;
    }

    public ECPoint multiply(ECPoint ecpoint, BigInteger biginteger, PreCompInfo precompinfo)
    {
        WNafPreCompInfo wnafprecompinfo;
        if(precompinfo != null && (precompinfo instanceof WNafPreCompInfo))
            wnafprecompinfo = (WNafPreCompInfo)precompinfo;
        else
            wnafprecompinfo = new WNafPreCompInfo();
        int i = biginteger.bitLength();
        byte byte0;
        byte byte1;
        if(i < 13)
        {
            byte0 = 2;
            byte1 = 1;
        } else
        if(i < 41)
        {
            byte0 = 3;
            byte1 = 2;
        } else
        if(i < 121)
        {
            byte0 = 4;
            byte1 = 4;
        } else
        if(i < 337)
        {
            byte0 = 5;
            byte1 = 8;
        } else
        if(i < 897)
        {
            byte0 = 6;
            byte1 = 16;
        } else
        if(i < 2305)
        {
            byte0 = 7;
            byte1 = 32;
        } else
        {
            byte0 = 8;
            byte1 = 127;
        }
        int j = 1;
        ECPoint aecpoint[] = wnafprecompinfo.getPreComp();
        ECPoint ecpoint1 = wnafprecompinfo.getTwiceP();
        if(aecpoint == null)
            aecpoint = (new ECPoint[] {
                ecpoint
            });
        else
            j = aecpoint.length;
        if(ecpoint1 == null)
            ecpoint1 = ecpoint.twice();
        if(j < byte1)
        {
            ECPoint aecpoint1[] = aecpoint;
            aecpoint = new ECPoint[byte1];
            System.arraycopy(aecpoint1, 0, aecpoint, 0, j);
            for(int k = j; k < byte1; k++)
                aecpoint[k] = ecpoint1.add(aecpoint[k - 1]);

        }
        byte abyte0[] = windowNaf(byte0, biginteger);
        int l = abyte0.length;
        ECPoint ecpoint2 = ecpoint.getCurve().getInfinity();
        for(int i1 = l - 1; i1 >= 0; i1--)
        {
            ecpoint2 = ecpoint2.twice();
            if(abyte0[i1] == 0)
                continue;
            if(abyte0[i1] > 0)
                ecpoint2 = ecpoint2.add(aecpoint[(abyte0[i1] - 1) / 2]);
            else
                ecpoint2 = ecpoint2.subtract(aecpoint[(-abyte0[i1] - 1) / 2]);
        }

        wnafprecompinfo.setPreComp(aecpoint);
        wnafprecompinfo.setTwiceP(ecpoint1);
        ecpoint.setPreCompInfo(wnafprecompinfo);
        return ecpoint2;
    }
}
