// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.ocsp:
//            TBSRequest, Signature

public class OCSPRequest extends ASN1Encodable
{

    public OCSPRequest(TBSRequest tbsrequest, Signature signature)
    {
        tbsRequest = tbsrequest;
        optionalSignature = signature;
    }

    public OCSPRequest(ASN1Sequence asn1sequence)
    {
        tbsRequest = TBSRequest.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() == 2)
            optionalSignature = Signature.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(1), true);
    }

    public static OCSPRequest getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static OCSPRequest getInstance(Object obj)
    {
        if(obj == null || (obj instanceof OCSPRequest))
            return (OCSPRequest)obj;
        if(obj instanceof ASN1Sequence)
            return new OCSPRequest((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public TBSRequest getTbsRequest()
    {
        return tbsRequest;
    }

    public Signature getOptionalSignature()
    {
        return optionalSignature;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(tbsRequest);
        if(optionalSignature != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, optionalSignature));
        return new DERSequence(asn1encodablevector);
    }

    TBSRequest tbsRequest;
    Signature optionalSignature;
}
