// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.math.ec;

import java.math.BigInteger;

class ZTauElement
{

    public ZTauElement(BigInteger biginteger, BigInteger biginteger1)
    {
        u = biginteger;
        v = biginteger1;
    }

    public final BigInteger u;
    public final BigInteger v;
}
