// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AttributeCertificate;

public class SignerAttribute extends ASN1Encodable
{

    public static SignerAttribute getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SignerAttribute))
            return (SignerAttribute)obj;
        if(obj instanceof ASN1Sequence)
            return new SignerAttribute(obj);
        else
            throw new IllegalArgumentException("unknown object in 'SignerAttribute' factory: " + obj.getClass().getName() + ".");
    }

    private SignerAttribute(Object obj)
    {
        ASN1Sequence asn1sequence = (ASN1Sequence)obj;
        DERTaggedObject dertaggedobject = (DERTaggedObject)asn1sequence.getObjectAt(0);
        if(dertaggedobject.getTagNo() == 0)
            claimedAttributes = ASN1Sequence.getInstance(dertaggedobject, true);
        else
        if(dertaggedobject.getTagNo() == 1)
            certifiedAttributes = AttributeCertificate.getInstance(dertaggedobject);
        else
            throw new IllegalArgumentException("illegal tag.");
    }

    public SignerAttribute(ASN1Sequence asn1sequence)
    {
        claimedAttributes = asn1sequence;
    }

    public SignerAttribute(AttributeCertificate attributecertificate)
    {
        certifiedAttributes = attributecertificate;
    }

    public ASN1Sequence getClaimedAttributes()
    {
        return claimedAttributes;
    }

    public AttributeCertificate getCertifiedAttributes()
    {
        return certifiedAttributes;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(claimedAttributes != null)
            asn1encodablevector.add(new DERTaggedObject(0, claimedAttributes));
        else
            asn1encodablevector.add(new DERTaggedObject(1, certifiedAttributes));
        return new DERSequence(asn1encodablevector);
    }

    private ASN1Sequence claimedAttributes;
    private AttributeCertificate certifiedAttributes;
}
