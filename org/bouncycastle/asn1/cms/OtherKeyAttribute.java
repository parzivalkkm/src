// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

public class OtherKeyAttribute extends ASN1Encodable
{

    public static OtherKeyAttribute getInstance(Object obj)
    {
        if(obj == null || (obj instanceof OtherKeyAttribute))
            return (OtherKeyAttribute)obj;
        if(obj instanceof ASN1Sequence)
            return new OtherKeyAttribute((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public OtherKeyAttribute(ASN1Sequence asn1sequence)
    {
        keyAttrId = (DERObjectIdentifier)asn1sequence.getObjectAt(0);
        keyAttr = asn1sequence.getObjectAt(1);
    }

    public OtherKeyAttribute(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        keyAttrId = derobjectidentifier;
        keyAttr = derencodable;
    }

    public DERObjectIdentifier getKeyAttrId()
    {
        return keyAttrId;
    }

    public DEREncodable getKeyAttr()
    {
        return keyAttr;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(keyAttrId);
        asn1encodablevector.add(keyAttr);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier keyAttrId;
    private DEREncodable keyAttr;
}
