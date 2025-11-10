// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            IssuerAndSerialNumber

public class SignerIdentifier extends ASN1Encodable
{

    public SignerIdentifier(IssuerAndSerialNumber issuerandserialnumber)
    {
        id = issuerandserialnumber;
    }

    public SignerIdentifier(ASN1OctetString asn1octetstring)
    {
        id = new DERTaggedObject(false, 0, asn1octetstring);
    }

    public SignerIdentifier(DERObject derobject)
    {
        id = derobject;
    }

    public static SignerIdentifier getInstance(Object obj)
    {
        if(obj == null || (obj instanceof SignerIdentifier))
            return (SignerIdentifier)obj;
        if(obj instanceof IssuerAndSerialNumber)
            return new SignerIdentifier((IssuerAndSerialNumber)obj);
        if(obj instanceof ASN1OctetString)
            return new SignerIdentifier((ASN1OctetString)obj);
        if(obj instanceof DERObject)
            return new SignerIdentifier((DERObject)obj);
        else
            throw new IllegalArgumentException("Illegal object in SignerIdentifier: " + obj.getClass().getName());
    }

    public boolean isTagged()
    {
        return id instanceof ASN1TaggedObject;
    }

    public DEREncodable getId()
    {
        if(id instanceof ASN1TaggedObject)
            return ASN1OctetString.getInstance((ASN1TaggedObject)id, false);
        else
            return id;
    }

    public DERObject toASN1Object()
    {
        return id.getDERObject();
    }

    private DEREncodable id;
}
