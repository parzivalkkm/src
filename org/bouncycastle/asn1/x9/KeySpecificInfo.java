// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x9;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class KeySpecificInfo extends ASN1Encodable
{

    public KeySpecificInfo(DERObjectIdentifier derobjectidentifier, ASN1OctetString asn1octetstring)
    {
        algorithm = derobjectidentifier;
        counter = asn1octetstring;
    }

    public KeySpecificInfo(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        algorithm = (DERObjectIdentifier)enumeration.nextElement();
        counter = (ASN1OctetString)enumeration.nextElement();
    }

    public DERObjectIdentifier getAlgorithm()
    {
        return algorithm;
    }

    public ASN1OctetString getCounter()
    {
        return counter;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(algorithm);
        asn1encodablevector.add(counter);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier algorithm;
    private ASN1OctetString counter;
}
