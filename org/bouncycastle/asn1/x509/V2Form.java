// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            GeneralNames, IssuerSerial, ObjectDigestInfo

public class V2Form extends ASN1Encodable
{

    public static V2Form getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static V2Form getInstance(Object obj)
    {
        if(obj == null || (obj instanceof V2Form))
            return (V2Form)obj;
        if(obj instanceof ASN1Sequence)
            return new V2Form((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public V2Form(GeneralNames generalnames)
    {
        issuerName = generalnames;
    }

    public V2Form(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() > 3)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        int i = 0;
        if(!(asn1sequence.getObjectAt(0) instanceof ASN1TaggedObject))
        {
            i++;
            issuerName = GeneralNames.getInstance(asn1sequence.getObjectAt(0));
        }
        for(int j = i; j != asn1sequence.size(); j++)
        {
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(asn1sequence.getObjectAt(j));
            if(asn1taggedobject.getTagNo() == 0)
            {
                baseCertificateID = IssuerSerial.getInstance(asn1taggedobject, false);
                continue;
            }
            if(asn1taggedobject.getTagNo() == 1)
                objectDigestInfo = ObjectDigestInfo.getInstance(asn1taggedobject, false);
            else
                throw new IllegalArgumentException("Bad tag number: " + asn1taggedobject.getTagNo());
        }

    }

    public GeneralNames getIssuerName()
    {
        return issuerName;
    }

    public IssuerSerial getBaseCertificateID()
    {
        return baseCertificateID;
    }

    public ObjectDigestInfo getObjectDigestInfo()
    {
        return objectDigestInfo;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(issuerName != null)
            asn1encodablevector.add(issuerName);
        if(baseCertificateID != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, baseCertificateID));
        if(objectDigestInfo != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, objectDigestInfo));
        return new DERSequence(asn1encodablevector);
    }

    GeneralNames issuerName;
    IssuerSerial baseCertificateID;
    ObjectDigestInfo objectDigestInfo;
}
