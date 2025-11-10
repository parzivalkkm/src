// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class OtherHashAlgAndValue extends ASN1Encodable
{

    public static OtherHashAlgAndValue getInstance(Object obj)
    {
        if(obj == null || (obj instanceof OtherHashAlgAndValue))
            return (OtherHashAlgAndValue)obj;
        if(obj instanceof ASN1Sequence)
            return new OtherHashAlgAndValue((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'OtherHashAlgAndValue' factory : " + obj.getClass().getName() + ".");
    }

    public OtherHashAlgAndValue(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            hashAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(0));
            hashValue = ASN1OctetString.getInstance(asn1sequence.getObjectAt(1));
            return;
        }
    }

    public OtherHashAlgAndValue(AlgorithmIdentifier algorithmidentifier, ASN1OctetString asn1octetstring)
    {
        hashAlgorithm = algorithmidentifier;
        hashValue = asn1octetstring;
    }

    public AlgorithmIdentifier getHashAlgorithm()
    {
        return hashAlgorithm;
    }

    public ASN1OctetString getHashValue()
    {
        return hashValue;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(hashAlgorithm);
        asn1encodablevector.add(hashValue);
        return new DERSequence(asn1encodablevector);
    }

    private AlgorithmIdentifier hashAlgorithm;
    private ASN1OctetString hashValue;
}
