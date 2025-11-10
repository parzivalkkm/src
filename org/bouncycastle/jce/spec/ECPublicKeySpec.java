// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.spec;

import org.bouncycastle.math.ec.ECPoint;

// Referenced classes of package org.bouncycastle.jce.spec:
//            ECKeySpec, ECParameterSpec

public class ECPublicKeySpec extends ECKeySpec
{

    public ECPublicKeySpec(ECPoint ecpoint, ECParameterSpec ecparameterspec)
    {
        super(ecparameterspec);
        q = ecpoint;
    }

    public ECPoint getQ()
    {
        return q;
    }

    private ECPoint q;
}
