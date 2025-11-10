// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            Time, AlgorithmIdentifier, X509Name, X509Extensions

public class TBSCertList extends ASN1Encodable
{
    public class CRLEntry extends ASN1Encodable
    {

        public DERInteger getUserCertificate()
        {
            return userCertificate;
        }

        public Time getRevocationDate()
        {
            return revocationDate;
        }

        public X509Extensions getExtensions()
        {
            return crlEntryExtensions;
        }

        public DERObject toASN1Object()
        {
            return seq;
        }

        ASN1Sequence seq;
        DERInteger userCertificate;
        Time revocationDate;
        X509Extensions crlEntryExtensions;

        public CRLEntry(ASN1Sequence asn1sequence)
        {
            if(asn1sequence.size() < 2 || asn1sequence.size() > 3)
                throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
            seq = asn1sequence;
            userCertificate = DERInteger.getInstance(asn1sequence.getObjectAt(0));
            revocationDate = Time.getInstance(asn1sequence.getObjectAt(1));
            if(asn1sequence.size() == 3)
                crlEntryExtensions = X509Extensions.getInstance(asn1sequence.getObjectAt(2));
        }
    }


    public static TBSCertList getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static TBSCertList getInstance(Object obj)
    {
        if(obj instanceof TBSCertList)
            return (TBSCertList)obj;
        if(obj instanceof ASN1Sequence)
            return new TBSCertList((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public TBSCertList(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 3 || asn1sequence.size() > 7)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        int i = 0;
        seq = asn1sequence;
        if(asn1sequence.getObjectAt(i) instanceof DERInteger)
            version = DERInteger.getInstance(asn1sequence.getObjectAt(i++));
        else
            version = new DERInteger(0);
        signature = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(i++));
        issuer = X509Name.getInstance(asn1sequence.getObjectAt(i++));
        thisUpdate = Time.getInstance(asn1sequence.getObjectAt(i++));
        if(i < asn1sequence.size() && ((asn1sequence.getObjectAt(i) instanceof DERUTCTime) || (asn1sequence.getObjectAt(i) instanceof DERGeneralizedTime) || (asn1sequence.getObjectAt(i) instanceof Time)))
            nextUpdate = Time.getInstance(asn1sequence.getObjectAt(i++));
        if(i < asn1sequence.size() && !(asn1sequence.getObjectAt(i) instanceof DERTaggedObject))
        {
            ASN1Sequence asn1sequence1 = ASN1Sequence.getInstance(asn1sequence.getObjectAt(i++));
            revokedCertificates = new CRLEntry[asn1sequence1.size()];
            for(int j = 0; j < revokedCertificates.length; j++)
                revokedCertificates[j] = new CRLEntry(ASN1Sequence.getInstance(asn1sequence1.getObjectAt(j)));

        }
        if(i < asn1sequence.size() && (asn1sequence.getObjectAt(i) instanceof DERTaggedObject))
            crlExtensions = X509Extensions.getInstance(asn1sequence.getObjectAt(i++));
    }

    public int getVersion()
    {
        return version.getValue().intValue() + 1;
    }

    public DERInteger getVersionNumber()
    {
        return version;
    }

    public AlgorithmIdentifier getSignature()
    {
        return signature;
    }

    public X509Name getIssuer()
    {
        return issuer;
    }

    public Time getThisUpdate()
    {
        return thisUpdate;
    }

    public Time getNextUpdate()
    {
        return nextUpdate;
    }

    public CRLEntry[] getRevokedCertificates()
    {
        return revokedCertificates;
    }

    public X509Extensions getExtensions()
    {
        return crlExtensions;
    }

    public DERObject toASN1Object()
    {
        return seq;
    }

    ASN1Sequence seq;
    DERInteger version;
    AlgorithmIdentifier signature;
    X509Name issuer;
    Time thisUpdate;
    Time nextUpdate;
    CRLEntry revokedCertificates[];
    X509Extensions crlExtensions;
}
