// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class CertHash extends ASN1Encodable
{

    public static CertHash getInstance(Object obj)
    {
        if(obj == null || (obj instanceof CertHash))
            return (CertHash)obj;
        if(obj instanceof ASN1Sequence)
            return new CertHash((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private CertHash(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            hashAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(0));
            certificateHash = DEROctetString.getInstance(asn1sequence.getObjectAt(1)).getOctets();
            return;
        }
    }

    public CertHash(AlgorithmIdentifier algorithmidentifier, byte abyte0[])
    {
        hashAlgorithm = algorithmidentifier;
        certificateHash = new byte[abyte0.length];
        System.arraycopy(abyte0, 0, certificateHash, 0, abyte0.length);
    }

    public AlgorithmIdentifier getHashAlgorithm()
    {
        return hashAlgorithm;
    }

    public byte[] getCertificateHash()
    {
        return certificateHash;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(hashAlgorithm);
        asn1encodablevector.add(new DEROctetString(certificateHash));
        return new DERSequence(asn1encodablevector);
    }

    private AlgorithmIdentifier hashAlgorithm;
    private byte certificateHash[];
}
