// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

public class OtherRecipientInfo extends ASN1Encodable
{

    public OtherRecipientInfo(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        oriType = derobjectidentifier;
        oriValue = derencodable;
    }

    public OtherRecipientInfo(ASN1Sequence asn1sequence)
    {
        oriType = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0));
        oriValue = asn1sequence.getObjectAt(1);
    }

    public static OtherRecipientInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static OtherRecipientInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof OtherRecipientInfo))
            return (OtherRecipientInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new OtherRecipientInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid OtherRecipientInfo: " + obj.getClass().getName());
    }

    public DERObjectIdentifier getType()
    {
        return oriType;
    }

    public DEREncodable getValue()
    {
        return oriValue;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(oriType);
        asn1encodablevector.add(oriValue);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier oriType;
    private DEREncodable oriValue;
}
