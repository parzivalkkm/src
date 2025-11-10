// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.*;

public class SafeBag extends ASN1Encodable
{

    public SafeBag(DERObjectIdentifier derobjectidentifier, DERObject derobject)
    {
        bagId = derobjectidentifier;
        bagValue = derobject;
        bagAttributes = null;
    }

    public SafeBag(DERObjectIdentifier derobjectidentifier, DERObject derobject, ASN1Set asn1set)
    {
        bagId = derobjectidentifier;
        bagValue = derobject;
        bagAttributes = asn1set;
    }

    public SafeBag(ASN1Sequence asn1sequence)
    {
        bagId = (DERObjectIdentifier)asn1sequence.getObjectAt(0);
        bagValue = ((DERTaggedObject)asn1sequence.getObjectAt(1)).getObject();
        if(asn1sequence.size() == 3)
            bagAttributes = (ASN1Set)asn1sequence.getObjectAt(2);
    }

    public DERObjectIdentifier getBagId()
    {
        return bagId;
    }

    public DERObject getBagValue()
    {
        return bagValue;
    }

    public ASN1Set getBagAttributes()
    {
        return bagAttributes;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(bagId);
        asn1encodablevector.add(new DERTaggedObject(0, bagValue));
        if(bagAttributes != null)
            asn1encodablevector.add(bagAttributes);
        return new DERSequence(asn1encodablevector);
    }

    DERObjectIdentifier bagId;
    DERObject bagValue;
    ASN1Set bagAttributes;
}
