// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class DSAParameter extends ASN1Encodable
{

    public static DSAParameter getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static DSAParameter getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DSAParameter))
            return (DSAParameter)obj;
        if(obj instanceof ASN1Sequence)
            return new DSAParameter((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid DSAParameter: " + obj.getClass().getName());
    }

    public DSAParameter(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2)
    {
        p = new DERInteger(biginteger);
        q = new DERInteger(biginteger1);
        g = new DERInteger(biginteger2);
    }

    public DSAParameter(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 3)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            Enumeration enumeration = asn1sequence.getObjects();
            p = DERInteger.getInstance(enumeration.nextElement());
            q = DERInteger.getInstance(enumeration.nextElement());
            g = DERInteger.getInstance(enumeration.nextElement());
            return;
        }
    }

    public BigInteger getP()
    {
        return p.getPositiveValue();
    }

    public BigInteger getQ()
    {
        return q.getPositiveValue();
    }

    public BigInteger getG()
    {
        return g.getPositiveValue();
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(p);
        asn1encodablevector.add(q);
        asn1encodablevector.add(g);
        return new DERSequence(asn1encodablevector);
    }

    DERInteger p;
    DERInteger q;
    DERInteger g;
}
