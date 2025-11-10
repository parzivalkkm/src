// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.ocsp:
//            ResponseData

public class BasicOCSPResponse extends ASN1Encodable
{

    public BasicOCSPResponse(ResponseData responsedata, AlgorithmIdentifier algorithmidentifier, DERBitString derbitstring, ASN1Sequence asn1sequence)
    {
        tbsResponseData = responsedata;
        signatureAlgorithm = algorithmidentifier;
        signature = derbitstring;
        certs = asn1sequence;
    }

    public BasicOCSPResponse(ASN1Sequence asn1sequence)
    {
        tbsResponseData = ResponseData.getInstance(asn1sequence.getObjectAt(0));
        signatureAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(1));
        signature = (DERBitString)asn1sequence.getObjectAt(2);
        if(asn1sequence.size() > 3)
            certs = ASN1Sequence.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(3), true);
    }

    public static BasicOCSPResponse getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static BasicOCSPResponse getInstance(Object obj)
    {
        if(obj == null || (obj instanceof BasicOCSPResponse))
            return (BasicOCSPResponse)obj;
        if(obj instanceof ASN1Sequence)
            return new BasicOCSPResponse((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public ResponseData getTbsResponseData()
    {
        return tbsResponseData;
    }

    public AlgorithmIdentifier getSignatureAlgorithm()
    {
        return signatureAlgorithm;
    }

    public DERBitString getSignature()
    {
        return signature;
    }

    public ASN1Sequence getCerts()
    {
        return certs;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(tbsResponseData);
        asn1encodablevector.add(signatureAlgorithm);
        asn1encodablevector.add(signature);
        if(certs != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, certs));
        return new DERSequence(asn1encodablevector);
    }

    private ResponseData tbsResponseData;
    private AlgorithmIdentifier signatureAlgorithm;
    private DERBitString signature;
    private ASN1Sequence certs;
}
