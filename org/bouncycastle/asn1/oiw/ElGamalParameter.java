// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.oiw;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class ElGamalParameter extends ASN1Encodable
{

    public ElGamalParameter(BigInteger biginteger, BigInteger biginteger1)
    {
        p = new DERInteger(biginteger);
        g = new DERInteger(biginteger1);
    }

    public ElGamalParameter(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        p = (DERInteger)enumeration.nextElement();
        g = (DERInteger)enumeration.nextElement();
    }

    public BigInteger getP()
    {
        return p.getPositiveValue();
    }

    public BigInteger getG()
    {
        return g.getPositiveValue();
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(p);
        asn1encodablevector.add(g);
        return new DERSequence(asn1encodablevector);
    }

    DERInteger p;
    DERInteger g;
}
