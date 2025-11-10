// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class RSAPublicKeyStructure extends ASN1Encodable
{

    public static RSAPublicKeyStructure getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static RSAPublicKeyStructure getInstance(Object obj)
    {
        if(obj == null || (obj instanceof RSAPublicKeyStructure))
            return (RSAPublicKeyStructure)obj;
        if(obj instanceof ASN1Sequence)
            return new RSAPublicKeyStructure((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid RSAPublicKeyStructure: " + obj.getClass().getName());
    }

    public RSAPublicKeyStructure(BigInteger biginteger, BigInteger biginteger1)
    {
        modulus = biginteger;
        publicExponent = biginteger1;
    }

    public RSAPublicKeyStructure(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            Enumeration enumeration = asn1sequence.getObjects();
            modulus = DERInteger.getInstance(enumeration.nextElement()).getPositiveValue();
            publicExponent = DERInteger.getInstance(enumeration.nextElement()).getPositiveValue();
            return;
        }
    }

    public BigInteger getModulus()
    {
        return modulus;
    }

    public BigInteger getPublicExponent()
    {
        return publicExponent;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(new DERInteger(getModulus()));
        asn1encodablevector.add(new DERInteger(getPublicExponent()));
        return new DERSequence(asn1encodablevector);
    }

    private BigInteger modulus;
    private BigInteger publicExponent;
}
