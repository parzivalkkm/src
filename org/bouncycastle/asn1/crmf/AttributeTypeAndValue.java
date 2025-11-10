// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;

public class AttributeTypeAndValue extends ASN1Encodable
{

    private AttributeTypeAndValue(ASN1Sequence asn1sequence)
    {
        type = (DERObjectIdentifier)asn1sequence.getObjectAt(0);
        value = (ASN1Encodable)asn1sequence.getObjectAt(1);
    }

    public static AttributeTypeAndValue getInstance(Object obj)
    {
        if(obj instanceof AttributeTypeAndValue)
            return (AttributeTypeAndValue)obj;
        if(obj instanceof ASN1Sequence)
            return new AttributeTypeAndValue((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERObjectIdentifier getType()
    {
        return type;
    }

    public ASN1Encodable getValue()
    {
        return value;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(type);
        asn1encodablevector.add(value);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier type;
    private ASN1Encodable value;
}
