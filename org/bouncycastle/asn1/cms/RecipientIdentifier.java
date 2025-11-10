// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            IssuerAndSerialNumber

public class RecipientIdentifier extends ASN1Encodable
{

    public RecipientIdentifier(IssuerAndSerialNumber issuerandserialnumber)
    {
        id = issuerandserialnumber;
    }

    public RecipientIdentifier(ASN1OctetString asn1octetstring)
    {
        id = new DERTaggedObject(false, 0, asn1octetstring);
    }

    public RecipientIdentifier(DERObject derobject)
    {
        id = derobject;
    }

    public static RecipientIdentifier getInstance(Object obj)
    {
        if(obj == null || (obj instanceof RecipientIdentifier))
            return (RecipientIdentifier)obj;
        if(obj instanceof IssuerAndSerialNumber)
            return new RecipientIdentifier((IssuerAndSerialNumber)obj);
        if(obj instanceof ASN1OctetString)
            return new RecipientIdentifier((ASN1OctetString)obj);
        if(obj instanceof DERObject)
            return new RecipientIdentifier((DERObject)obj);
        else
            throw new IllegalArgumentException("Illegal object in RecipientIdentifier: " + obj.getClass().getName());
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
            return IssuerAndSerialNumber.getInstance(id);
    }

    public DERObject toASN1Object()
    {
        return id.getDERObject();
    }

    private DEREncodable id;
}
