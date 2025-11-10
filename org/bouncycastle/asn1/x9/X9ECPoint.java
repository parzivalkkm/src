// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.*;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

public class X9ECPoint extends ASN1Encodable
{

    public X9ECPoint(ECPoint ecpoint)
    {
        p = ecpoint;
    }

    public X9ECPoint(ECCurve eccurve, ASN1OctetString asn1octetstring)
    {
        p = eccurve.decodePoint(asn1octetstring.getOctets());
    }

    public ECPoint getPoint()
    {
        return p;
    }

    public DERObject toASN1Object()
    {
        return new DEROctetString(p.getEncoded());
    }

    ECPoint p;
}
