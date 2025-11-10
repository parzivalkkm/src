// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

public class PKIConfirmContent extends ASN1Encodable
{

    private PKIConfirmContent(ASN1Null asn1null)
    {
        val = asn1null;
    }

    public static PKIConfirmContent getInstance(Object obj)
    {
        if(obj instanceof PKIConfirmContent)
            return (PKIConfirmContent)obj;
        if(obj instanceof ASN1Null)
            return new PKIConfirmContent((ASN1Null)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERObject toASN1Object()
    {
        return val;
    }

    private ASN1Null val;
}
