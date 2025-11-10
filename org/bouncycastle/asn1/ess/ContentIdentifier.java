// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ess;

import org.bouncycastle.asn1.*;

public class ContentIdentifier extends ASN1Encodable
{

    public static ContentIdentifier getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ContentIdentifier))
            return (ContentIdentifier)obj;
        if(obj instanceof ASN1OctetString)
            return new ContentIdentifier((ASN1OctetString)obj);
        else
            throw new IllegalArgumentException("unknown object in 'ContentIdentifier' factory : " + obj.getClass().getName() + ".");
    }

    public ContentIdentifier(ASN1OctetString asn1octetstring)
    {
        value = asn1octetstring;
    }

    public ContentIdentifier(byte abyte0[])
    {
        this(((ASN1OctetString) (new DEROctetString(abyte0))));
    }

    public ASN1OctetString getValue()
    {
        return value;
    }

    public DERObject toASN1Object()
    {
        return value;
    }

    ASN1OctetString value;
}
