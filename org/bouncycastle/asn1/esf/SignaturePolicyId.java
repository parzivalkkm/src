// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.esf:
//            OtherHashAlgAndValue, SigPolicyQualifiers

public class SignaturePolicyId extends ASN1Encodable
{

    public static SignaturePolicyId getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SignaturePolicyId))
            return (SignaturePolicyId)obj;
        if(obj instanceof ASN1Sequence)
            return new SignaturePolicyId((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Unknown object in 'SignaturePolicyId' factory : " + obj.getClass().getName() + ".");
    }

    public SignaturePolicyId(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2 && asn1sequence.size() != 3)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        sigPolicyId = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0));
        sigPolicyHash = OtherHashAlgAndValue.getInstance(asn1sequence.getObjectAt(1));
        if(asn1sequence.size() == 3)
            sigPolicyQualifiers = SigPolicyQualifiers.getInstance(asn1sequence.getObjectAt(2));
    }

    public SignaturePolicyId(DERObjectIdentifier derobjectidentifier, OtherHashAlgAndValue otherhashalgandvalue)
    {
        this(derobjectidentifier, otherhashalgandvalue, null);
    }

    public SignaturePolicyId(DERObjectIdentifier derobjectidentifier, OtherHashAlgAndValue otherhashalgandvalue, SigPolicyQualifiers sigpolicyqualifiers)
    {
        sigPolicyId = derobjectidentifier;
        sigPolicyHash = otherhashalgandvalue;
        sigPolicyQualifiers = sigpolicyqualifiers;
    }

    public DERObjectIdentifier getSigPolicyId()
    {
        return sigPolicyId;
    }

    public OtherHashAlgAndValue getSigPolicyHash()
    {
        return sigPolicyHash;
    }

    public SigPolicyQualifiers getSigPolicyQualifiers()
    {
        return sigPolicyQualifiers;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(sigPolicyId);
        asn1encodablevector.add(sigPolicyHash);
        if(sigPolicyQualifiers != null)
            asn1encodablevector.add(sigPolicyQualifiers);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier sigPolicyId;
    private OtherHashAlgAndValue sigPolicyHash;
    private SigPolicyQualifiers sigPolicyQualifiers;
}
