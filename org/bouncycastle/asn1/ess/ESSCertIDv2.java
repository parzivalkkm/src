// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.IssuerSerial;

public class ESSCertIDv2 extends ASN1Encodable
{

    public static ESSCertIDv2 getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ESSCertIDv2))
            return (ESSCertIDv2)obj;
        if(obj instanceof ASN1Sequence)
            return new ESSCertIDv2((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'ESSCertIDv2' factory : " + obj.getClass().getName() + ".");
    }

    public ESSCertIDv2(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2 && asn1sequence.size() != 3)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        hashAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(0).getDERObject());
        certHash = ASN1OctetString.getInstance(asn1sequence.getObjectAt(1).getDERObject()).getOctets();
        if(asn1sequence.size() > 2)
            issuerSerial = new IssuerSerial(ASN1Sequence.getInstance(asn1sequence.getObjectAt(2).getDERObject()));
    }

    public ESSCertIDv2(AlgorithmIdentifier algorithmidentifier, byte abyte0[])
    {
        this(algorithmidentifier, abyte0, null);
    }

    public ESSCertIDv2(AlgorithmIdentifier algorithmidentifier, byte abyte0[], IssuerSerial issuerserial)
    {
        if(algorithmidentifier == null)
            hashAlgorithm = new AlgorithmIdentifier(NISTObjectIdentifiers.dsa_with_sha256);
        else
            hashAlgorithm = algorithmidentifier;
        certHash = abyte0;
        issuerSerial = issuerserial;
    }

    public AlgorithmIdentifier getHashAlgorithm()
    {
        return hashAlgorithm;
    }

    public byte[] getCertHash()
    {
        return certHash;
    }

    public IssuerSerial getIssuerSerial()
    {
        return issuerSerial;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(hashAlgorithm);
        asn1encodablevector.add((new DEROctetString(certHash)).toASN1Object());
        if(issuerSerial != null)
            asn1encodablevector.add(issuerSerial);
        return new DERSequence(asn1encodablevector);
    }

    private AlgorithmIdentifier hashAlgorithm;
    private byte certHash[];
    private IssuerSerial issuerSerial;
}
