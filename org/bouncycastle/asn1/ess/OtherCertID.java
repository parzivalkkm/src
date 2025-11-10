// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;

public class OtherCertID extends ASN1Encodable
{

    public static OtherCertID getInstance(Object obj)
    {
        if(obj == null || (obj instanceof OtherCertID))
            return (OtherCertID)obj;
        if(obj instanceof ASN1Sequence)
            return new OtherCertID((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'OtherCertID' factory : " + obj.getClass().getName() + ".");
    }

    public OtherCertID(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 1 || asn1sequence.size() > 2)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        if(asn1sequence.getObjectAt(0).getDERObject() instanceof ASN1OctetString)
            otherCertHash = ASN1OctetString.getInstance(asn1sequence.getObjectAt(0));
        else
            otherCertHash = DigestInfo.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() > 1)
            issuerSerial = new IssuerSerial(ASN1Sequence.getInstance(asn1sequence.getObjectAt(1)));
    }

    public OtherCertID(AlgorithmIdentifier algorithmidentifier, byte abyte0[])
    {
        otherCertHash = new DigestInfo(algorithmidentifier, abyte0);
    }

    public OtherCertID(AlgorithmIdentifier algorithmidentifier, byte abyte0[], IssuerSerial issuerserial)
    {
        otherCertHash = new DigestInfo(algorithmidentifier, abyte0);
        issuerSerial = issuerserial;
    }

    public AlgorithmIdentifier getAlgorithmHash()
    {
        if(otherCertHash.getDERObject() instanceof ASN1OctetString)
            return new AlgorithmIdentifier("1.3.14.3.2.26");
        else
            return DigestInfo.getInstance(otherCertHash).getAlgorithmId();
    }

    public byte[] getCertHash()
    {
        if(otherCertHash.getDERObject() instanceof ASN1OctetString)
            return ((ASN1OctetString)otherCertHash.getDERObject()).getOctets();
        else
            return DigestInfo.getInstance(otherCertHash).getDigest();
    }

    public IssuerSerial getIssuerSerial()
    {
        return issuerSerial;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(otherCertHash);
        if(issuerSerial != null)
            asn1encodablevector.add(issuerSerial);
        return new DERSequence(asn1encodablevector);
    }

    private ASN1Encodable otherCertHash;
    private IssuerSerial issuerSerial;
}
