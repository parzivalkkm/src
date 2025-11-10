// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.CRLReason;

public class RevokedInfo extends ASN1Encodable
{

    public RevokedInfo(DERGeneralizedTime dergeneralizedtime, CRLReason crlreason)
    {
        revocationTime = dergeneralizedtime;
        revocationReason = crlreason;
    }

    public RevokedInfo(ASN1Sequence asn1sequence)
    {
        revocationTime = (DERGeneralizedTime)asn1sequence.getObjectAt(0);
        if(asn1sequence.size() > 1)
            revocationReason = new CRLReason(DEREnumerated.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(1), true));
    }

    public static RevokedInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static RevokedInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof RevokedInfo))
            return (RevokedInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new RevokedInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public DERGeneralizedTime getRevocationTime()
    {
        return revocationTime;
    }

    public CRLReason getRevocationReason()
    {
        return revocationReason;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(revocationTime);
        if(revocationReason != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, revocationReason));
        return new DERSequence(asn1encodablevector);
    }

    private DERGeneralizedTime revocationTime;
    private CRLReason revocationReason;
}
