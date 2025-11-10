// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.X509Extensions;

public class TBSRequest extends ASN1Encodable
{

    public TBSRequest(GeneralName generalname, ASN1Sequence asn1sequence, X509Extensions x509extensions)
    {
        version = V1;
        requestorName = generalname;
        requestList = asn1sequence;
        requestExtensions = x509extensions;
    }

    public TBSRequest(ASN1Sequence asn1sequence)
    {
        int i = 0;
        if(asn1sequence.getObjectAt(0) instanceof ASN1TaggedObject)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)asn1sequence.getObjectAt(0);
            if(asn1taggedobject.getTagNo() == 0)
            {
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
        if(asn1sequence.getObjectAt(i) instanceof ASN1TaggedObject)
            requestorName = GeneralName.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(i++), true);
        requestList = (ASN1Sequence)asn1sequence.getObjectAt(i++);
        if(asn1sequence.size() == i + 1)
            requestExtensions = X509Extensions.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(i), true);
    }

    public static TBSRequest getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static TBSRequest getInstance(Object obj)
    {
        if(obj == null || (obj instanceof TBSRequest))
            return (TBSRequest)obj;
        if(obj instanceof ASN1Sequence)
            return new TBSRequest((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public GeneralName getRequestorName()
    {
        return requestorName;
    }

    public ASN1Sequence getRequestList()
    {
        return requestList;
    }

    public X509Extensions getRequestExtensions()
    {
        return requestExtensions;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(!version.equals(V1))
            asn1encodablevector.add(new DERTaggedObject(true, 0, version));
        if(requestorName != null)
            asn1encodablevector.add(new DERTaggedObject(true, 1, requestorName));
        asn1encodablevector.add(requestList);
        if(requestExtensions != null)
            asn1encodablevector.add(new DERTaggedObject(true, 2, requestExtensions));
        return new DERSequence(asn1encodablevector);
    }

    private static final DERInteger V1 = new DERInteger(0);
    DERInteger version;
    GeneralName requestorName;
    ASN1Sequence requestList;
    X509Extensions requestExtensions;

}
