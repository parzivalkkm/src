// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

public class InfoTypeAndValue extends ASN1Encodable
{

    private InfoTypeAndValue(ASN1Sequence asn1sequence)
    {
        infoType = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() > 1)
            infoValue = (ASN1Encodable)asn1sequence.getObjectAt(1);
    }

    public static InfoTypeAndValue getInstance(Object obj)
    {
        if(obj instanceof InfoTypeAndValue)
            return (InfoTypeAndValue)obj;
        if(obj instanceof ASN1Sequence)
            return new InfoTypeAndValue((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERObjectIdentifier getInfoType()
    {
        return infoType;
    }

    public ASN1Encodable getInfoValue()
    {
        return infoValue;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(infoType);
        if(infoValue != null)
            asn1encodablevector.add(infoValue);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier infoType;
    private ASN1Encodable infoValue;
}
