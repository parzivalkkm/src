// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cryptopro;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class GOST28147Parameters extends ASN1Encodable
{

    public static GOST28147Parameters getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static GOST28147Parameters getInstance(Object obj)
    {
        if(obj == null || (obj instanceof GOST28147Parameters))
            return (GOST28147Parameters)obj;
        if(obj instanceof ASN1Sequence)
            return new GOST28147Parameters((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid GOST3410Parameter: " + obj.getClass().getName());
    }

    public GOST28147Parameters(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        iv = (ASN1OctetString)enumeration.nextElement();
        paramSet = (DERObjectIdentifier)enumeration.nextElement();
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(iv);
        asn1encodablevector.add(paramSet);
        return new DERSequence(asn1encodablevector);
    }

    ASN1OctetString iv;
    DERObjectIdentifier paramSet;
}
