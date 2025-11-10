// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class OriginatorPublicKey extends ASN1Encodable
{

    public OriginatorPublicKey(AlgorithmIdentifier algorithmidentifier, byte abyte0[])
    {
        algorithm = algorithmidentifier;
        publicKey = new DERBitString(abyte0);
    }

    public OriginatorPublicKey(ASN1Sequence asn1sequence)
    {
        algorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(0));
        publicKey = (DERBitString)asn1sequence.getObjectAt(1);
    }

    public static OriginatorPublicKey getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static OriginatorPublicKey getInstance(Object obj)
    {
        if(obj == null || (obj instanceof OriginatorPublicKey))
            return (OriginatorPublicKey)obj;
        if(obj instanceof ASN1Sequence)
            return new OriginatorPublicKey((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid OriginatorPublicKey: " + obj.getClass().getName());
    }

    public AlgorithmIdentifier getAlgorithm()
    {
        return algorithm;
    }

    public DERBitString getPublicKey()
    {
        return publicKey;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(algorithm);
        asn1encodablevector.add(publicKey);
        return new DERSequence(asn1encodablevector);
    }

    private AlgorithmIdentifier algorithm;
    private DERBitString publicKey;
}
