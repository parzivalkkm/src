// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

public class Attribute extends ASN1Encodable
{

    public static Attribute getInstance(Object obj)
    {
        if(obj == null || (obj instanceof Attribute))
            return (Attribute)obj;
        if(obj instanceof ASN1Sequence)
            return new Attribute((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public Attribute(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            attrType = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0));
            attrValues = ASN1Set.getInstance(asn1sequence.getObjectAt(1));
            return;
        }
    }

    public Attribute(DERObjectIdentifier derobjectidentifier, ASN1Set asn1set)
    {
        attrType = derobjectidentifier;
        attrValues = asn1set;
    }

    public DERObjectIdentifier getAttrType()
    {
        return attrType;
    }

    public ASN1Set getAttrValues()
    {
        return attrValues;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(attrType);
        asn1encodablevector.add(attrValues);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier attrType;
    private ASN1Set attrValues;
}
