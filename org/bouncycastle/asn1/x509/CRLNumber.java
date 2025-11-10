// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.DERInteger;

public class CRLNumber extends DERInteger
{

    public CRLNumber(BigInteger biginteger)
    {
        super(biginteger);
    }

    public BigInteger getCRLNumber()
    {
        return getPositiveValue();
    }

    public String toString()
    {
        return "CRLNumber: " + getCRLNumber();
    }
}
