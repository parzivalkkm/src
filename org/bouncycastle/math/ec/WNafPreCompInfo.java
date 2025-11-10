// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;


// Referenced classes of package org.bouncycastle.math.ec:
//            PreCompInfo, ECPoint

class WNafPreCompInfo
    implements PreCompInfo
{

    WNafPreCompInfo()
    {
        preComp = null;
        twiceP = null;
    }

    protected ECPoint[] getPreComp()
    {
        return preComp;
    }

    protected void setPreComp(ECPoint aecpoint[])
    {
        preComp = aecpoint;
    }

    protected ECPoint getTwiceP()
    {
        return twiceP;
    }

    protected void setTwiceP(ECPoint ecpoint)
    {
        twiceP = ecpoint;
    }

    private ECPoint preComp[];
    private ECPoint twiceP;
}
