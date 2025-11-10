// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509ObjectIdentifiers, AlgorithmIdentifier, X509Name, Time, 
//            SubjectPublicKeyInfo, X509Extensions

public class TBSCertificateStructure extends ASN1Encodable
    implements X509ObjectIdentifiers, PKCSObjectIdentifiers
{

    public static TBSCertificateStructure getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static TBSCertificateStructure getInstance(Object obj)
    {
        if(obj instanceof TBSCertificateStructure)
            return (TBSCertificateStructure)obj;
        if(obj instanceof ASN1Sequence)
            return new TBSCertificateStructure((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public TBSCertificateStructure(ASN1Sequence asn1sequence)
    {
        byte byte0 = 0;
        seq = asn1sequence;
        if(asn1sequence.getObjectAt(0) instanceof DERTaggedObject)
        {
            version = DERInteger.getInstance(asn1sequence.getObjectAt(0));
        } else
        {
            byte0 = -1;
            version = new DERInteger(0);
        }
        serialNumber = DERInteger.getInstance(asn1sequence.getObjectAt(byte0 + 1));
        signature = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(byte0 + 2));
        issuer = X509Name.getInstance(asn1sequence.getObjectAt(byte0 + 3));
        ASN1Sequence asn1sequence1 = (ASN1Sequence)asn1sequence.getObjectAt(byte0 + 4);
        startDate = Time.getInstance(asn1sequence1.getObjectAt(0));
        endDate = Time.getInstance(asn1sequence1.getObjectAt(1));
        subject = X509Name.getInstance(asn1sequence.getObjectAt(byte0 + 5));
        subjectPublicKeyInfo = SubjectPublicKeyInfo.getInstance(asn1sequence.getObjectAt(byte0 + 6));
        for(int i = asn1sequence.size() - (byte0 + 6) - 1; i > 0; i--)
        {
            DERTaggedObject dertaggedobject = (DERTaggedObject)asn1sequence.getObjectAt(byte0 + 6 + i);
            switch(dertaggedobject.getTagNo())
            {
            case 1: // '\001'
                issuerUniqueId = DERBitString.getInstance(dertaggedobject, false);
                break;

            case 2: // '\002'
                subjectUniqueId = DERBitString.getInstance(dertaggedobject, false);
                break;

            case 3: // '\003'
                extensions = X509Extensions.getInstance(dertaggedobject);
                break;
            }
        }

    }

    public int getVersion()
    {
        return version.getValue().intValue() + 1;
    }

    public DERInteger getVersionNumber()
    {
        return version;
    }

    public DERInteger getSerialNumber()
    {
        return serialNumber;
    }

    public AlgorithmIdentifier getSignature()
    {
        return signature;
    }

    public X509Name getIssuer()
    {
        return issuer;
    }

    public Time getStartDate()
    {
        return startDate;
    }

    public Time getEndDate()
    {
        return endDate;
    }

    public X509Name getSubject()
    {
        return subject;
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo()
    {
        return subjectPublicKeyInfo;
    }

    public DERBitString getIssuerUniqueId()
    {
        return issuerUniqueId;
    }

    public DERBitString getSubjectUniqueId()
    {
        return subjectUniqueId;
    }

    public X509Extensions getExtensions()
    {
        return extensions;
    }

    public DERObject toASN1Object()
    {
        return seq;
    }

    ASN1Sequence seq;
    DERInteger version;
    DERInteger serialNumber;
    AlgorithmIdentifier signature;
    X509Name issuer;
    Time startDate;
    Time endDate;
    X509Name subject;
    SubjectPublicKeyInfo subjectPublicKeyInfo;
    DERBitString issuerUniqueId;
    DERBitString subjectUniqueId;
    X509Extensions extensions;
}
