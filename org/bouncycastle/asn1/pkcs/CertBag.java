// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.*;

public class CertBag extends ASN1Encodable
{

    public CertBag(ASN1Sequence asn1sequence)
    {
        seq = asn1sequence;
        certId = (DERObjectIdentifier)asn1sequence.getObjectAt(0);
        certValue = ((DERTaggedObject)asn1sequence.getObjectAt(1)).getObject();
    }

    public CertBag(DERObjectIdentifier derobjectidentifier, DERObject derobject)
    {
        certId = derobjectidentifier;
        certValue = derobject;
    }

    public DERObjectIdentifier getCertId()
    {
        return certId;
    }

    public DERObject getCertValue()
    {
        return certValue;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certId);
        asn1encodablevector.add(new DERTaggedObject(0, certValue));
        return new DERSequence(asn1encodablevector);
    }

    ASN1Sequence seq;
    DERObjectIdentifier certId;
    DERObject certValue;
}
