// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cryptopro;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class GOST3410ParamSetParameters extends ASN1Encodable
{

    public static GOST3410ParamSetParameters getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static GOST3410ParamSetParameters getInstance(Object obj)
    {
        if(obj == null || (obj instanceof GOST3410ParamSetParameters))
            return (GOST3410ParamSetParameters)obj;
        if(obj instanceof ASN1Sequence)
            return new GOST3410ParamSetParameters((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid GOST3410Parameter: " + obj.getClass().getName());
    }

    public GOST3410ParamSetParameters(int i, BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2)
    {
        keySize = i;
        p = new DERInteger(biginteger);
        q = new DERInteger(biginteger1);
        a = new DERInteger(biginteger2);
    }

    public GOST3410ParamSetParameters(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        keySize = ((DERInteger)enumeration.nextElement()).getValue().intValue();
        p = (DERInteger)enumeration.nextElement();
        q = (DERInteger)enumeration.nextElement();
        a = (DERInteger)enumeration.nextElement();
    }

    /**
     * @deprecated Method getLKeySize is deprecated
     */

    public int getLKeySize()
    {
        return keySize;
    }

    public int getKeySize()
    {
        return keySize;
    }

    public BigInteger getP()
    {
        return p.getPositiveValue();
    }

    public BigInteger getQ()
    {
        return q.getPositiveValue();
    }

    public BigInteger getA()
    {
        return a.getPositiveValue();
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(new DERInteger(keySize));
        asn1encodablevector.add(p);
        asn1encodablevector.add(q);
        asn1encodablevector.add(a);
        return new DERSequence(asn1encodablevector);
    }

    int keySize;
    DERInteger p;
    DERInteger q;
    DERInteger a;
}
