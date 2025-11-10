// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cryptopro;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class ECGOST3410ParamSetParameters extends ASN1Encodable
{

    public static ECGOST3410ParamSetParameters getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static ECGOST3410ParamSetParameters getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ECGOST3410ParamSetParameters))
            return (ECGOST3410ParamSetParameters)obj;
        if(obj instanceof ASN1Sequence)
            return new ECGOST3410ParamSetParameters((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid GOST3410Parameter: " + obj.getClass().getName());
    }

    public ECGOST3410ParamSetParameters(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, int i, BigInteger biginteger4)
    {
        a = new DERInteger(biginteger);
        b = new DERInteger(biginteger1);
        p = new DERInteger(biginteger2);
        q = new DERInteger(biginteger3);
        x = new DERInteger(i);
        y = new DERInteger(biginteger4);
    }

    public ECGOST3410ParamSetParameters(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        a = (DERInteger)enumeration.nextElement();
        b = (DERInteger)enumeration.nextElement();
        p = (DERInteger)enumeration.nextElement();
        q = (DERInteger)enumeration.nextElement();
        x = (DERInteger)enumeration.nextElement();
        y = (DERInteger)enumeration.nextElement();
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
        asn1encodablevector.add(a);
        asn1encodablevector.add(b);
        asn1encodablevector.add(p);
        asn1encodablevector.add(q);
        asn1encodablevector.add(x);
        asn1encodablevector.add(y);
        return new DERSequence(asn1encodablevector);
    }

    DERInteger p;
    DERInteger q;
    DERInteger a;
    DERInteger b;
    DERInteger x;
    DERInteger y;
}
