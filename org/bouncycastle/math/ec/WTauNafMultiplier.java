// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;

// Referenced classes of package org.bouncycastle.math.ec:
//            WTauNafPreCompInfo, ECMultiplier, ECPoint, ECCurve, 
//            ECFieldElement, Tnaf, PreCompInfo, ZTauElement

class WTauNafMultiplier
    implements ECMultiplier
{

    WTauNafMultiplier()
    {
    }

    public ECPoint multiply(ECPoint ecpoint, BigInteger biginteger, PreCompInfo precompinfo)
    {
        if(!(ecpoint instanceof ECPoint.F2m))
        {
            throw new IllegalArgumentException("Only ECPoint.F2m can be used in WTauNafMultiplier");
        } else
        {
            ECPoint.F2m f2m = (ECPoint.F2m)ecpoint;
            ECCurve.F2m f2m1 = (ECCurve.F2m)f2m.getCurve();
            int i = f2m1.getM();
            byte byte0 = f2m1.getA().toBigInteger().byteValue();
            byte byte1 = f2m1.getMu();
            BigInteger abiginteger[] = f2m1.getSi();
            ZTauElement ztauelement = Tnaf.partModReduction(biginteger, i, byte0, abiginteger, byte1, (byte)10);
            return multiplyWTnaf(f2m, ztauelement, precompinfo, byte0, byte1);
        }
    }

    private ECPoint.F2m multiplyWTnaf(ECPoint.F2m f2m, ZTauElement ztauelement, PreCompInfo precompinfo, byte byte0, byte byte1)
    {
        ZTauElement aztauelement[];
        if(byte0 == 0)
            aztauelement = Tnaf.alpha0;
        else
            aztauelement = Tnaf.alpha1;
        BigInteger biginteger = Tnaf.getTw(byte1, 4);
        byte abyte0[] = Tnaf.tauAdicWNaf(byte1, ztauelement, (byte)4, BigInteger.valueOf(16L), biginteger, aztauelement);
        return multiplyFromWTnaf(f2m, abyte0, precompinfo);
    }

    private static ECPoint.F2m multiplyFromWTnaf(ECPoint.F2m f2m, byte abyte0[], PreCompInfo precompinfo)
    {
        ECCurve.F2m f2m1 = (ECCurve.F2m)f2m.getCurve();
        byte byte0 = f2m1.getA().toBigInteger().byteValue();
        ECPoint.F2m af2m[];
        if(precompinfo == null || !(precompinfo instanceof WTauNafPreCompInfo))
        {
            af2m = Tnaf.getPreComp(f2m, byte0);
            f2m.setPreCompInfo(new WTauNafPreCompInfo(af2m));
        } else
        {
            af2m = ((WTauNafPreCompInfo)precompinfo).getPreComp();
        }
        ECPoint.F2m f2m2 = (ECPoint.F2m)f2m.getCurve().getInfinity();
        for(int i = abyte0.length - 1; i >= 0; i--)
        {
            f2m2 = Tnaf.tau(f2m2);
            if(abyte0[i] == 0)
                continue;
            if(abyte0[i] > 0)
                f2m2 = f2m2.addSimple(af2m[abyte0[i]]);
            else
                f2m2 = f2m2.subtractSimple(af2m[-abyte0[i]]);
        }

        return f2m2;
    }
}
