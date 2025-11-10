// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class DHParameter extends ASN1Encodable
{

    public DHParameter(BigInteger biginteger, BigInteger biginteger1, int i)
    {
        p = new DERInteger(biginteger);
        g = new DERInteger(biginteger1);
        if(i != 0)
            l = new DERInteger(i);
        else
            l = null;
    }

    public DHParameter(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        p = (DERInteger)enumeration.nextElement();
        g = (DERInteger)enumeration.nextElement();
        if(enumeration.hasMoreElements())
            l = (DERInteger)enumeration.nextElement();
        else
            l = null;
    }

    public BigInteger getP()
    {
        return p.getPositiveValue();
    }

    public BigInteger getG()
    {
        return g.getPositiveValue();
    }

    public BigInteger getL()
    {
        if(l == null)
            return null;
        else
            return l.getPositiveValue();
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(p);
        asn1encodablevector.add(g);
        if(getL() != null)
            asn1encodablevector.add(l);
        return new DERSequence(asn1encodablevector);
    }

    DERInteger p;
    DERInteger g;
    DERInteger l;
}
