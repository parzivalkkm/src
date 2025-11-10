// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.IssuerSerial;

public class ESSCertID extends ASN1Encodable
{

    public static ESSCertID getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ESSCertID))
            return (ESSCertID)obj;
        if(obj instanceof ASN1Sequence)
            return new ESSCertID((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'ESSCertID' factory : " + obj.getClass().getName() + ".");
    }

    public ESSCertID(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() < 1 || asn1sequence.size() > 2)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        certHash = ASN1OctetString.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() > 1)
            issuerSerial = IssuerSerial.getInstance(asn1sequence.getObjectAt(1));
    }

    public ESSCertID(byte abyte0[])
    {
        certHash = new DEROctetString(abyte0);
    }

    public ESSCertID(byte abyte0[], IssuerSerial issuerserial)
    {
        certHash = new DEROctetString(abyte0);
        issuerSerial = issuerserial;
    }

    public byte[] getCertHash()
    {
        return certHash.getOctets();
    }

    public IssuerSerial getIssuerSerial()
    {
        return issuerSerial;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(certHash);
        if(issuerSerial != null)
            asn1encodablevector.add(issuerSerial);
        return new DERSequence(asn1encodablevector);
    }

    private ASN1OctetString certHash;
    private IssuerSerial issuerSerial;
}
