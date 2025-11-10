// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509Extensions;

// Referenced classes of package org.bouncycastle.asn1.ocsp:
//            CertID

public class Request extends ASN1Encodable
{

    public Request(CertID certid, X509Extensions x509extensions)
    {
        reqCert = certid;
        singleRequestExtensions = x509extensions;
    }

    public Request(ASN1Sequence asn1sequence)
    {
        reqCert = CertID.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() == 2)
            singleRequestExtensions = X509Extensions.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(1), true);
    }

    public static Request getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static Request getInstance(Object obj)
    {
        if(obj == null || (obj instanceof Request))
            return (Request)obj;
        if(obj instanceof ASN1Sequence)
            return new Request((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public CertID getReqCert()
    {
        return reqCert;
    }

    public X509Extensions getSingleRequestExtensions()
    {
        return singleRequestExtensions;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(reqCert);
        if(singleRequestExtensions != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, singleRequestExtensions));
        return new DERSequence(asn1encodablevector);
    }

    CertID reqCert;
    X509Extensions singleRequestExtensions;
}
