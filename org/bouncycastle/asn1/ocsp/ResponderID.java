// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509Name;

public class ResponderID extends ASN1Encodable
    implements ASN1Choice
{

    public ResponderID(ASN1OctetString asn1octetstring)
    {
        value = asn1octetstring;
    }

    public ResponderID(X509Name x509name)
    {
        value = x509name;
    }

    public static ResponderID getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ResponderID))
            return (ResponderID)obj;
        if(obj instanceof DEROctetString)
            return new ResponderID((DEROctetString)obj);
        if(obj instanceof ASN1TaggedObject)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)obj;
            if(asn1taggedobject.getTagNo() == 1)
                return new ResponderID(X509Name.getInstance(asn1taggedobject, true));
            else
                return new ResponderID(ASN1OctetString.getInstance(asn1taggedobject, true));
        } else
        {
            return new ResponderID(X509Name.getInstance(obj));
        }
    }

    public static ResponderID getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERObject toASN1Object()
    {
        if(value instanceof ASN1OctetString)
            return new DERTaggedObject(true, 2, value);
        else
            return new DERTaggedObject(true, 1, value);
    }

    private DEREncodable value;
}
