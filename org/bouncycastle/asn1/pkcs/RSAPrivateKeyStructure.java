// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class RSAPrivateKeyStructure extends ASN1Encodable
{

    public static RSAPrivateKeyStructure getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static RSAPrivateKeyStructure getInstance(Object obj)
    {
        if(obj instanceof RSAPrivateKeyStructure)
            return (RSAPrivateKeyStructure)obj;
        if(obj instanceof ASN1Sequence)
            return new RSAPrivateKeyStructure((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public RSAPrivateKeyStructure(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, BigInteger biginteger4, BigInteger biginteger5, BigInteger biginteger6, 
            BigInteger biginteger7)
    {
        otherPrimeInfos = null;
        version = 0;
        modulus = biginteger;
        publicExponent = biginteger1;
        privateExponent = biginteger2;
        prime1 = biginteger3;
        prime2 = biginteger4;
        exponent1 = biginteger5;
        exponent2 = biginteger6;
        coefficient = biginteger7;
    }

    public RSAPrivateKeyStructure(ASN1Sequence asn1sequence)
    {
        otherPrimeInfos = null;
        Enumeration enumeration = asn1sequence.getObjects();
        BigInteger biginteger = ((DERInteger)enumeration.nextElement()).getValue();
        if(biginteger.intValue() != 0 && biginteger.intValue() != 1)
            throw new IllegalArgumentException("wrong version for RSA private key");
        version = biginteger.intValue();
        modulus = ((DERInteger)enumeration.nextElement()).getValue();
        publicExponent = ((DERInteger)enumeration.nextElement()).getValue();
        privateExponent = ((DERInteger)enumeration.nextElement()).getValue();
        prime1 = ((DERInteger)enumeration.nextElement()).getValue();
        prime2 = ((DERInteger)enumeration.nextElement()).getValue();
        exponent1 = ((DERInteger)enumeration.nextElement()).getValue();
        exponent2 = ((DERInteger)enumeration.nextElement()).getValue();
        coefficient = ((DERInteger)enumeration.nextElement()).getValue();
        if(enumeration.hasMoreElements())
            otherPrimeInfos = (ASN1Sequence)enumeration.nextElement();
    }

    public int getVersion()
    {
        return version;
    }

    public BigInteger getModulus()
    {
        return modulus;
    }

    public BigInteger getPublicExponent()
    {
        return publicExponent;
    }

    public BigInteger getPrivateExponent()
    {
        return privateExponent;
    }

    public BigInteger getPrime1()
    {
        return prime1;
    }

    public BigInteger getPrime2()
    {
        return prime2;
    }

    public BigInteger getExponent1()
    {
        return exponent1;
    }

    public BigInteger getExponent2()
    {
        return exponent2;
    }

    public BigInteger getCoefficient()
    {
        return coefficient;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(new DERInteger(version));
        asn1encodablevector.add(new DERInteger(getModulus()));
        asn1encodablevector.add(new DERInteger(getPublicExponent()));
        asn1encodablevector.add(new DERInteger(getPrivateExponent()));
        asn1encodablevector.add(new DERInteger(getPrime1()));
        asn1encodablevector.add(new DERInteger(getPrime2()));
        asn1encodablevector.add(new DERInteger(getExponent1()));
        asn1encodablevector.add(new DERInteger(getExponent2()));
        asn1encodablevector.add(new DERInteger(getCoefficient()));
        if(otherPrimeInfos != null)
            asn1encodablevector.add(otherPrimeInfos);
        return new DERSequence(asn1encodablevector);
    }

    private int version;
    private BigInteger modulus;
    private BigInteger publicExponent;
    private BigInteger privateExponent;
    private BigInteger prime1;
    private BigInteger prime2;
    private BigInteger exponent1;
    private BigInteger exponent2;
    private BigInteger coefficient;
    private ASN1Sequence otherPrimeInfos;
}
