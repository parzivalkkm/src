// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.pkcs:
//            CertificationRequestInfo

public class CertificationRequest extends ASN1Encodable
{

    public static CertificationRequest getInstance(Object obj)
    {
        if(obj instanceof CertificationRequest)
            return (CertificationRequest)obj;
        if(obj instanceof ASN1Sequence)
            return new CertificationRequest((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    protected CertificationRequest()
    {
        reqInfo = null;
        sigAlgId = null;
        sigBits = null;
    }

    public CertificationRequest(CertificationRequestInfo certificationrequestinfo, AlgorithmIdentifier algorithmidentifier, DERBitString derbitstring)
    {
        reqInfo = null;
        sigAlgId = null;
        sigBits = null;
        reqInfo = certificationrequestinfo;
        sigAlgId = algorithmidentifier;
        sigBits = derbitstring;
    }

    public CertificationRequest(ASN1Sequence asn1sequence)
    {
        reqInfo = null;
        sigAlgId = null;
        sigBits = null;
        reqInfo = CertificationRequestInfo.getInstance(asn1sequence.getObjectAt(0));
        sigAlgId = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(1));
        sigBits = (DERBitString)asn1sequence.getObjectAt(2);
    }

    public CertificationRequestInfo getCertificationRequestInfo()
    {
        return reqInfo;
    }

    public AlgorithmIdentifier getSignatureAlgorithm()
    {
        return sigAlgId;
    }

    public DERBitString getSignature()
    {
        return sigBits;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(reqInfo);
        asn1encodablevector.add(sigAlgId);
        asn1encodablevector.add(sigBits);
        return new DERSequence(asn1encodablevector);
    }

    protected CertificationRequestInfo reqInfo;
    protected AlgorithmIdentifier sigAlgId;
    protected DERBitString sigBits;
}
