// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509CertificateStructure

public class CertificatePair extends ASN1Encodable
{

    public static CertificatePair getInstance(Object obj)
    {
        if(obj == null || (obj instanceof CertificatePair))
            return (CertificatePair)obj;
        if(obj instanceof ASN1Sequence)
            return new CertificatePair((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private CertificatePair(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 1 && asn1sequence.size() != 2)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements();)
        {
            ASN1TaggedObject asn1taggedobject = ASN1TaggedObject.getInstance(enumeration.nextElement());
            if(asn1taggedobject.getTagNo() == 0)
                forward = X509CertificateStructure.getInstance(asn1taggedobject, true);
            else
            if(asn1taggedobject.getTagNo() == 1)
                reverse = X509CertificateStructure.getInstance(asn1taggedobject, true);
            else
                throw new IllegalArgumentException("Bad tag number: " + asn1taggedobject.getTagNo());
        }

    }

    public CertificatePair(X509CertificateStructure x509certificatestructure, X509CertificateStructure x509certificatestructure1)
    {
        forward = x509certificatestructure;
        reverse = x509certificatestructure1;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(forward != null)
            asn1encodablevector.add(new DERTaggedObject(0, forward));
        if(reverse != null)
            asn1encodablevector.add(new DERTaggedObject(1, reverse));
        return new DERSequence(asn1encodablevector);
    }

    public X509CertificateStructure getForward()
    {
        return forward;
    }

    public X509CertificateStructure getReverse()
    {
        return reverse;
    }

    private X509CertificateStructure forward;
    private X509CertificateStructure reverse;
}
