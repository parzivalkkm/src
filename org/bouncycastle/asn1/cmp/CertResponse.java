// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            PKIStatusInfo, CertifiedKeyPair

public class CertResponse extends ASN1Encodable
{

    private CertResponse(ASN1Sequence asn1sequence)
    {
        certReqId = DERInteger.getInstance(asn1sequence.getObjectAt(0));
        status = PKIStatusInfo.getInstance(asn1sequence.getObjectAt(1));
        if(asn1sequence.size() >= 3)
            if(asn1sequence.size() == 3)
            {
                org.bouncycastle.asn1.DEREncodable derencodable = asn1sequence.getObjectAt(2);
                if(derencodable instanceof ASN1OctetString)
                    rspInfo = ASN1OctetString.getInstance(derencodable);
                else
                    certifiedKeyPair = CertifiedKeyPair.getInstance(derencodable);
            } else
            {
                certifiedKeyPair = CertifiedKeyPair.getInstance(asn1sequence.getObjectAt(2));
                rspInfo = ASN1OctetString.getInstance(asn1sequence.getObjectAt(3));
            }
    }

    public static CertResponse getInstance(Object obj)
    {
        if(obj instanceof CertResponse)
            return (CertResponse)obj;
        if(obj instanceof ASN1Sequence)
            return new CertResponse((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERInteger getCertReqId()
    {
        return certReqId;
    }

    public PKIStatusInfo getStatus()
    {
        return status;
    }

    public CertifiedKeyPair getCertifiedKeyPair()
    {
        return certifiedKeyPair;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certReqId);
        asn1encodablevector.add(status);
        if(certifiedKeyPair != null)
            asn1encodablevector.add(certifiedKeyPair);
        if(rspInfo != null)
            asn1encodablevector.add(rspInfo);
        return new DERSequence(asn1encodablevector);
    }

    private DERInteger certReqId;
    private PKIStatusInfo status;
    private CertifiedKeyPair certifiedKeyPair;
    private ASN1OctetString rspInfo;
}
