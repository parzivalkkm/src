// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509Extensions, Holder, AttCertIssuer, AlgorithmIdentifier, 
//            AttCertValidityPeriod

public class AttributeCertificateInfo extends ASN1Encodable
{

    public static AttributeCertificateInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static AttributeCertificateInfo getInstance(Object obj)
    {
        if(obj instanceof AttributeCertificateInfo)
            return (AttributeCertificateInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new AttributeCertificateInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public AttributeCertificateInfo(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 7 || asn1sequence.size() > 9)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        version = DERInteger.getInstance(asn1sequence.getObjectAt(0));
        holder = Holder.getInstance(asn1sequence.getObjectAt(1));
        issuer = AttCertIssuer.getInstance(asn1sequence.getObjectAt(2));
        signature = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(3));
        serialNumber = DERInteger.getInstance(asn1sequence.getObjectAt(4));
        attrCertValidityPeriod = AttCertValidityPeriod.getInstance(asn1sequence.getObjectAt(5));
        attributes = ASN1Sequence.getInstance(asn1sequence.getObjectAt(6));
        for(int i = 7; i < asn1sequence.size(); i++)
        {
            ASN1Encodable asn1encodable = (ASN1Encodable)asn1sequence.getObjectAt(i);
            if(asn1encodable instanceof DERBitString)
            {
                issuerUniqueID = DERBitString.getInstance(asn1sequence.getObjectAt(i));
                continue;
            }
            if((asn1encodable instanceof ASN1Sequence) || (asn1encodable instanceof X509Extensions))
                extensions = X509Extensions.getInstance(asn1sequence.getObjectAt(i));
        }

    }

    public DERInteger getVersion()
    {
        return version;
    }

    public Holder getHolder()
    {
        return holder;
    }

    public AttCertIssuer getIssuer()
    {
        return issuer;
    }

    public AlgorithmIdentifier getSignature()
    {
        return signature;
    }

    public DERInteger getSerialNumber()
    {
        return serialNumber;
    }

    public AttCertValidityPeriod getAttrCertValidityPeriod()
    {
        return attrCertValidityPeriod;
    }

    public ASN1Sequence getAttributes()
    {
        return attributes;
    }

    public DERBitString getIssuerUniqueID()
    {
        return issuerUniqueID;
    }

    public X509Extensions getExtensions()
    {
        return extensions;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(holder);
        asn1encodablevector.add(issuer);
        asn1encodablevector.add(signature);
        asn1encodablevector.add(serialNumber);
        asn1encodablevector.add(attrCertValidityPeriod);
        asn1encodablevector.add(attributes);
        if(issuerUniqueID != null)
            asn1encodablevector.add(issuerUniqueID);
        if(extensions != null)
            asn1encodablevector.add(extensions);
        return new DERSequence(asn1encodablevector);
    }

    private DERInteger version;
    private Holder holder;
    private AttCertIssuer issuer;
    private AlgorithmIdentifier signature;
    private DERInteger serialNumber;
    private AttCertValidityPeriod attrCertValidityPeriod;
    private ASN1Sequence attributes;
    private DERBitString issuerUniqueID;
    private X509Extensions extensions;
}
