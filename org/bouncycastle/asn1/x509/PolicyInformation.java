// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

public class PolicyInformation extends ASN1Encodable
{

    public PolicyInformation(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 1 || asn1sequence.size() > 2)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        policyIdentifier = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() > 1)
            policyQualifiers = ASN1Sequence.getInstance(asn1sequence.getObjectAt(1));
    }

    public PolicyInformation(DERObjectIdentifier derobjectidentifier)
    {
        policyIdentifier = derobjectidentifier;
    }

    public PolicyInformation(DERObjectIdentifier derobjectidentifier, ASN1Sequence asn1sequence)
    {
        policyIdentifier = derobjectidentifier;
        policyQualifiers = asn1sequence;
    }

    public static PolicyInformation getInstance(Object obj)
    {
        if(obj == null || (obj instanceof PolicyInformation))
            return (PolicyInformation)obj;
        else
            return new PolicyInformation(ASN1Sequence.getInstance(obj));
    }

    public DERObjectIdentifier getPolicyIdentifier()
    {
        return policyIdentifier;
    }

    public ASN1Sequence getPolicyQualifiers()
    {
        return policyQualifiers;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(policyIdentifier);
        if(policyQualifiers != null)
            asn1encodablevector.add(policyQualifiers);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier policyIdentifier;
    private ASN1Sequence policyQualifiers;
}
