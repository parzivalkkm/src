// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class Signature extends ASN1Encodable
{

    public Signature(AlgorithmIdentifier algorithmidentifier, DERBitString derbitstring)
    {
        signatureAlgorithm = algorithmidentifier;
        signature = derbitstring;
    }

    public Signature(AlgorithmIdentifier algorithmidentifier, DERBitString derbitstring, ASN1Sequence asn1sequence)
    {
        signatureAlgorithm = algorithmidentifier;
        signature = derbitstring;
        certs = asn1sequence;
    }

    public Signature(ASN1Sequence asn1sequence)
    {
        signatureAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(0));
        signature = (DERBitString)asn1sequence.getObjectAt(1);
        if(asn1sequence.size() == 3)
            certs = ASN1Sequence.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(2), true);
    }

    public static Signature getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static Signature getInstance(Object obj)
    {
        if(obj == null || (obj instanceof Signature))
            return (Signature)obj;
        if(obj instanceof ASN1Sequence)
            return new Signature((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public AlgorithmIdentifier getSignatureAlgorithm()
    {
        return signatureAlgorithm;
    }

    public DERBitString getSignature()
    {
        return signature;
    }

    public ASN1Sequence getCerts()
    {
        return certs;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(signatureAlgorithm);
        asn1encodablevector.add(signature);
        if(certs != null)
            asn1encodablevector.add(new DERTaggedObject(true, 0, certs));
        return new DERSequence(asn1encodablevector);
    }

    AlgorithmIdentifier signatureAlgorithm;
    DERBitString signature;
    ASN1Sequence certs;
}
