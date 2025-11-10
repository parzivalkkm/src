// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509Extensions;

// Referenced classes of package org.bouncycastle.asn1.ocsp:
//            ResponderID

public class ResponseData extends ASN1Encodable
{

    public ResponseData(DERInteger derinteger, ResponderID responderid, DERGeneralizedTime dergeneralizedtime, ASN1Sequence asn1sequence, X509Extensions x509extensions)
    {
        version = derinteger;
        responderID = responderid;
        producedAt = dergeneralizedtime;
        responses = asn1sequence;
        responseExtensions = x509extensions;
    }

    public ResponseData(ResponderID responderid, DERGeneralizedTime dergeneralizedtime, ASN1Sequence asn1sequence, X509Extensions x509extensions)
    {
        this(V1, responderid, dergeneralizedtime, asn1sequence, x509extensions);
    }

    public ResponseData(ASN1Sequence asn1sequence)
    {
        int i = 0;
        if(asn1sequence.getObjectAt(0) instanceof ASN1TaggedObject)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)asn1sequence.getObjectAt(0);
            if(asn1taggedobject.getTagNo() == 0)
            {
                versionPresent = true;
                version = DERInteger.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(0), true);
                i++;
            } else
            {
                version = V1;
            }
        } else
        {
            version = V1;
        }
        responderID = ResponderID.getInstance(asn1sequence.getObjectAt(i++));
        producedAt = (DERGeneralizedTime)asn1sequence.getObjectAt(i++);
        responses = (ASN1Sequence)asn1sequence.getObjectAt(i++);
        if(asn1sequence.size() > i)
            responseExtensions = X509Extensions.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(i), true);
    }

    public static ResponseData getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static ResponseData getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ResponseData))
            return (ResponseData)obj;
        if(obj instanceof ASN1Sequence)
            return new ResponseData((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public ResponderID getResponderID()
    {
        return responderID;
    }

    public DERGeneralizedTime getProducedAt()
    {
        return producedAt;
    }

    public ASN1Sequence getResponses()
    {
        return responses;
    }

    public X509Extensions getResponseExtensions()
    {
        return responseExtensions;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(versionPresent || !version.equals(V1))
            asn1encodablevector.add(new DERTaggedObject(true, 0, version));
        asn1encodablevector.add(responderID);
        asn1encodablevector.add(producedAt);
        asn1encodablevector.add(responses);
        if(responseExtensions != null)
            asn1encodablevector.add(new DERTaggedObject(true, 1, responseExtensions));
        return new DERSequence(asn1encodablevector);
    }

    private static final DERInteger V1 = new DERInteger(0);
    private boolean versionPresent;
    private DERInteger version;
    private ResponderID responderID;
    private DERGeneralizedTime producedAt;
    private ASN1Sequence responses;
    private X509Extensions responseExtensions;

}
