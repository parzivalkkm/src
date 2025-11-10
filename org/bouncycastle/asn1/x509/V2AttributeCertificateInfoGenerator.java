// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            Attribute, AttCertValidityPeriod, AttributeCertificateInfo, Holder, 
//            AttCertIssuer, AlgorithmIdentifier, X509Extensions

public class V2AttributeCertificateInfoGenerator
{

    public V2AttributeCertificateInfoGenerator()
    {
        version = new DERInteger(1);
        attributes = new ASN1EncodableVector();
    }

    public void setHolder(Holder holder1)
    {
        holder = holder1;
    }

    public void addAttribute(String s, ASN1Encodable asn1encodable)
    {
        attributes.add(new Attribute(new DERObjectIdentifier(s), new DERSet(asn1encodable)));
    }

    public void addAttribute(Attribute attribute)
    {
        attributes.add(attribute);
    }

    public void setSerialNumber(DERInteger derinteger)
    {
        serialNumber = derinteger;
    }

    public void setSignature(AlgorithmIdentifier algorithmidentifier)
    {
        signature = algorithmidentifier;
    }

    public void setIssuer(AttCertIssuer attcertissuer)
    {
        issuer = attcertissuer;
    }

    public void setStartDate(DERGeneralizedTime dergeneralizedtime)
    {
        startDate = dergeneralizedtime;
    }

    public void setEndDate(DERGeneralizedTime dergeneralizedtime)
    {
        endDate = dergeneralizedtime;
    }

    public void setIssuerUniqueID(DERBitString derbitstring)
    {
        issuerUniqueID = derbitstring;
    }

    public void setExtensions(X509Extensions x509extensions)
    {
        extensions = x509extensions;
    }

    public AttributeCertificateInfo generateAttributeCertificateInfo()
    {
        if(serialNumber == null || signature == null || issuer == null || startDate == null || endDate == null || holder == null || attributes == null)
            throw new IllegalStateException("not all mandatory fields set in V2 AttributeCertificateInfo generator");
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(holder);
        asn1encodablevector.add(issuer);
        asn1encodablevector.add(signature);
        asn1encodablevector.add(serialNumber);
        AttCertValidityPeriod attcertvalidityperiod = new AttCertValidityPeriod(startDate, endDate);
        asn1encodablevector.add(attcertvalidityperiod);
        asn1encodablevector.add(new DERSequence(attributes));
        if(issuerUniqueID != null)
            asn1encodablevector.add(issuerUniqueID);
        if(extensions != null)
            asn1encodablevector.add(extensions);
        return new AttributeCertificateInfo(new DERSequence(asn1encodablevector));
    }

    private DERInteger version;
    private Holder holder;
    private AttCertIssuer issuer;
    private AlgorithmIdentifier signature;
    private DERInteger serialNumber;
    private ASN1EncodableVector attributes;
    private DERBitString issuerUniqueID;
    private X509Extensions extensions;
    private DERGeneralizedTime startDate;
    private DERGeneralizedTime endDate;
}
