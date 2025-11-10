// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            OriginatorPublicKey, IssuerAndSerialNumber

public class OriginatorIdentifierOrKey extends ASN1Encodable
{

    public OriginatorIdentifierOrKey(IssuerAndSerialNumber issuerandserialnumber)
    {
        id = issuerandserialnumber;
    }

    public OriginatorIdentifierOrKey(ASN1OctetString asn1octetstring)
    {
        id = new DERTaggedObject(false, 0, asn1octetstring);
    }

    public OriginatorIdentifierOrKey(OriginatorPublicKey originatorpublickey)
    {
        id = new DERTaggedObject(false, 1, originatorpublickey);
    }

    public OriginatorIdentifierOrKey(DERObject derobject)
    {
        id = derobject;
    }

    public static OriginatorIdentifierOrKey getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        if(!flag)
            throw new IllegalArgumentException("Can't implicitly tag OriginatorIdentifierOrKey");
        else
            return getInstance(asn1taggedobject.getObject());
    }

    public static OriginatorIdentifierOrKey getInstance(Object obj)
    {
        if(obj == null || (obj instanceof OriginatorIdentifierOrKey))
            return (OriginatorIdentifierOrKey)obj;
        if(obj instanceof DERObject)
            return new OriginatorIdentifierOrKey((DERObject)obj);
        else
            throw new IllegalArgumentException("Invalid OriginatorIdentifierOrKey: " + obj.getClass().getName());
    }

    public DEREncodable getId()
    {
        return id;
    }

    public OriginatorPublicKey getOriginatorKey()
    {
        if((id instanceof ASN1TaggedObject) && ((ASN1TaggedObject)id).getTagNo() == 1)
            return OriginatorPublicKey.getInstance((ASN1TaggedObject)id, false);
        else
            return null;
    }

    public DERObject toASN1Object()
    {
        return id.getDERObject();
    }

    private DEREncodable id;
}
