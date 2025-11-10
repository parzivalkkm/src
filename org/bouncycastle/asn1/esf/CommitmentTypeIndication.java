// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.*;

public class CommitmentTypeIndication extends ASN1Encodable
{

    public CommitmentTypeIndication(ASN1Sequence asn1sequence)
    {
        commitmentTypeId = (DERObjectIdentifier)asn1sequence.getObjectAt(0);
        if(asn1sequence.size() > 1)
            commitmentTypeQualifier = (ASN1Sequence)asn1sequence.getObjectAt(1);
    }

    public CommitmentTypeIndication(DERObjectIdentifier derobjectidentifier)
    {
        commitmentTypeId = derobjectidentifier;
    }

    public CommitmentTypeIndication(DERObjectIdentifier derobjectidentifier, ASN1Sequence asn1sequence)
    {
        commitmentTypeId = derobjectidentifier;
        commitmentTypeQualifier = asn1sequence;
    }

    public static CommitmentTypeIndication getInstance(Object obj)
    {
        if(obj == null || (obj instanceof CommitmentTypeIndication))
            return (CommitmentTypeIndication)obj;
        else
            return new CommitmentTypeIndication(ASN1Sequence.getInstance(obj));
    }

    public DERObjectIdentifier getCommitmentTypeId()
    {
        return commitmentTypeId;
    }

    public ASN1Sequence getCommitmentTypeQualifier()
    {
        return commitmentTypeQualifier;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(commitmentTypeId);
        if(commitmentTypeQualifier != null)
            asn1encodablevector.add(commitmentTypeQualifier);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier commitmentTypeId;
    private ASN1Sequence commitmentTypeQualifier;
}
