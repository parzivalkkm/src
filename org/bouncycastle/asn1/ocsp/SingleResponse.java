// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509Extensions;

// Referenced classes of package org.bouncycastle.asn1.ocsp:
//            CertID, CertStatus

public class SingleResponse extends ASN1Encodable
{

    public SingleResponse(CertID certid, CertStatus certstatus, DERGeneralizedTime dergeneralizedtime, DERGeneralizedTime dergeneralizedtime1, X509Extensions x509extensions)
    {
        certID = certid;
        certStatus = certstatus;
        thisUpdate = dergeneralizedtime;
        nextUpdate = dergeneralizedtime1;
        singleExtensions = x509extensions;
    }

    public SingleResponse(ASN1Sequence asn1sequence)
    {
        certID = CertID.getInstance(asn1sequence.getObjectAt(0));
        certStatus = CertStatus.getInstance(asn1sequence.getObjectAt(1));
        thisUpdate = (DERGeneralizedTime)asn1sequence.getObjectAt(2);
        if(asn1sequence.size() > 4)
        {
            nextUpdate = DERGeneralizedTime.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(3), true);
            singleExtensions = X509Extensions.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(4), true);
        } else
        if(asn1sequence.size() > 3)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)asn1sequence.getObjectAt(3);
            if(asn1taggedobject.getTagNo() == 0)
                nextUpdate = DERGeneralizedTime.getInstance(asn1taggedobject, true);
            else
                singleExtensions = X509Extensions.getInstance(asn1taggedobject, true);
        }
    }

    public static SingleResponse getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static SingleResponse getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SingleResponse))
            return (SingleResponse)obj;
        if(obj instanceof ASN1Sequence)
            return new SingleResponse((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public CertID getCertID()
    {
        return certID;
    }

    public CertStatus getCertStatus()
    {
        return certStatus;
    }

    public DERGeneralizedTime getThisUpdate()
    {
        return thisUpdate;
    }

    public DERGeneralizedTime getNextUpdate()
    {
        return nextUpdate;
    }

    public X509Extensions getSingleExtensions()
    {
        return singleExtensions;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certID);
        asn1encodablevector.add(certStatus);
        asn1encodablevector.add(thisUpdate);
        if(nextUpdate != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, nextUpdate));
        if(singleExtensions != null)
            asn1encodablevector.add(new DERTaggedObject(true, 1, singleExtensions));
        return new DERSequence(asn1encodablevector);
    }

    private CertID certID;
    private CertStatus certStatus;
    private DERGeneralizedTime thisUpdate;
    private DERGeneralizedTime nextUpdate;
    private X509Extensions singleExtensions;
}
