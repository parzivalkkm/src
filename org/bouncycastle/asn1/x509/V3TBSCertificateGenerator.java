// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            Time, TBSCertificateStructure, X509Extensions, X509Extension, 
//            AlgorithmIdentifier, X509Name, SubjectPublicKeyInfo

public class V3TBSCertificateGenerator
{

    public V3TBSCertificateGenerator()
    {
        version = new DERTaggedObject(0, new DERInteger(2));
    }

    public void setSerialNumber(DERInteger derinteger)
    {
        serialNumber = derinteger;
    }

    public void setSignature(AlgorithmIdentifier algorithmidentifier)
    {
        signature = algorithmidentifier;
    }

    public void setIssuer(X509Name x509name)
    {
        issuer = x509name;
    }

    public void setStartDate(DERUTCTime derutctime)
    {
        startDate = new Time(derutctime);
    }

    public void setStartDate(Time time)
    {
        startDate = time;
    }

    public void setEndDate(DERUTCTime derutctime)
    {
        endDate = new Time(derutctime);
    }

    public void setEndDate(Time time)
    {
        endDate = time;
    }

    public void setSubject(X509Name x509name)
    {
        subject = x509name;
    }

    public void setSubjectPublicKeyInfo(SubjectPublicKeyInfo subjectpublickeyinfo)
    {
        subjectPublicKeyInfo = subjectpublickeyinfo;
    }

    public void setExtensions(X509Extensions x509extensions)
    {
        extensions = x509extensions;
        if(x509extensions != null)
        {
            X509Extension x509extension = x509extensions.getExtension(X509Extensions.SubjectAlternativeName);
            if(x509extension != null && x509extension.isCritical())
                altNamePresentAndCritical = true;
        }
    }

    public TBSCertificateStructure generateTBSCertificate()
    {
        if(serialNumber == null || signature == null || issuer == null || startDate == null || endDate == null || subject == null && !altNamePresentAndCritical || subjectPublicKeyInfo == null)
            throw new IllegalStateException("not all mandatory fields set in V3 TBScertificate generator");
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(serialNumber);
        asn1encodablevector.add(signature);
        asn1encodablevector.add(issuer);
        ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
        asn1encodablevector1.add(startDate);
        asn1encodablevector1.add(endDate);
        asn1encodablevector.add(new DERSequence(asn1encodablevector1));
        if(subject != null)
            asn1encodablevector.add(subject);
        else
            asn1encodablevector.add(new DERSequence());
        asn1encodablevector.add(subjectPublicKeyInfo);
        if(extensions != null)
            asn1encodablevector.add(new DERTaggedObject(3, extensions));
        return new TBSCertificateStructure(new DERSequence(asn1encodablevector));
    }

    DERTaggedObject version;
    DERInteger serialNumber;
    AlgorithmIdentifier signature;
    X509Name issuer;
    Time startDate;
    Time endDate;
    X509Name subject;
    SubjectPublicKeyInfo subjectPublicKeyInfo;
    X509Extensions extensions;
    private boolean altNamePresentAndCritical;
}
