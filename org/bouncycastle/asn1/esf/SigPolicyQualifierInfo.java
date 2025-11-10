// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.*;

public class SigPolicyQualifierInfo extends ASN1Encodable
{

    public SigPolicyQualifierInfo(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        sigPolicyQualifierId = derobjectidentifier;
        sigQualifier = derencodable;
    }

    public SigPolicyQualifierInfo(ASN1Sequence asn1sequence)
    {
        sigPolicyQualifierId = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0));
        sigQualifier = asn1sequence.getObjectAt(1);
    }

    public static SigPolicyQualifierInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SigPolicyQualifierInfo))
            return (SigPolicyQualifierInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new SigPolicyQualifierInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'SigPolicyQualifierInfo' factory: " + obj.getClass().getName() + ".");
    }

    public DERObjectIdentifier getSigPolicyQualifierId()
    {
        return sigPolicyQualifierId;
    }

    public DEREncodable getSigQualifier()
    {
        return sigQualifier;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(sigPolicyQualifierId);
        asn1encodablevector.add(sigQualifier);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier sigPolicyQualifierId;
    private DEREncodable sigQualifier;
}
