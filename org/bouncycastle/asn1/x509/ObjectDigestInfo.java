// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            AlgorithmIdentifier

public class ObjectDigestInfo extends ASN1Encodable
{

    public static ObjectDigestInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ObjectDigestInfo))
            return (ObjectDigestInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new ObjectDigestInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static ObjectDigestInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public ObjectDigestInfo(int i, String s, AlgorithmIdentifier algorithmidentifier, byte abyte0[])
    {
        digestedObjectType = new DEREnumerated(i);
        if(i == 2)
            otherObjectTypeID = new DERObjectIdentifier(s);
        digestAlgorithm = algorithmidentifier;
        objectDigest = new DERBitString(abyte0);
    }

    private ObjectDigestInfo(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() > 4 || asn1sequence.size() < 3)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        digestedObjectType = DEREnumerated.getInstance(asn1sequence.getObjectAt(0));
        int i = 0;
        if(asn1sequence.size() == 4)
        {
            otherObjectTypeID = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(1));
            i++;
        }
        digestAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(1 + i));
        objectDigest = DERBitString.getInstance(asn1sequence.getObjectAt(2 + i));
    }

    public DEREnumerated getDigestedObjectType()
    {
        return digestedObjectType;
    }

    public DERObjectIdentifier getOtherObjectTypeID()
    {
        return otherObjectTypeID;
    }

    public AlgorithmIdentifier getDigestAlgorithm()
    {
        return digestAlgorithm;
    }

    public DERBitString getObjectDigest()
    {
        return objectDigest;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(digestedObjectType);
        if(otherObjectTypeID != null)
            asn1encodablevector.add(otherObjectTypeID);
        asn1encodablevector.add(digestAlgorithm);
        asn1encodablevector.add(objectDigest);
        return new DERSequence(asn1encodablevector);
    }

    public static final int publicKey = 0;
    public static final int publicKeyCert = 1;
    public static final int otherObjectDigest = 2;
    DEREnumerated digestedObjectType;
    DERObjectIdentifier otherObjectTypeID;
    AlgorithmIdentifier digestAlgorithm;
    DERBitString objectDigest;
}
