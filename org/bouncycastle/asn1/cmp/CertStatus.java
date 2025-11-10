// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            PKIStatusInfo

public class CertStatus extends ASN1Encodable
{

    private CertStatus(ASN1Sequence asn1sequence)
    {
        certHash = ASN1OctetString.getInstance(asn1sequence.getObjectAt(0));
        certReqId = DERInteger.getInstance(asn1sequence.getObjectAt(1));
        if(asn1sequence.size() > 2)
            statusInfo = PKIStatusInfo.getInstance(asn1sequence.getObjectAt(2));
    }

    public static CertStatus getInstance(Object obj)
    {
        if(obj instanceof CertStatus)
            return (CertStatus)obj;
        if(obj instanceof ASN1Sequence)
            return new CertStatus((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERInteger getCertReqId()
    {
        return certReqId;
    }

    public PKIStatusInfo getStatusInfo()
    {
        return statusInfo;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certHash);
        asn1encodablevector.add(certReqId);
        if(statusInfo != null)
            asn1encodablevector.add(statusInfo);
        return new DERSequence(asn1encodablevector);
    }

    private ASN1OctetString certHash;
    private DERInteger certReqId;
    private PKIStatusInfo statusInfo;
}
