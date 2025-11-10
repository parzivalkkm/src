// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            KeyAgreeRecipientInfo, KEKRecipientInfo, PasswordRecipientInfo, KeyTransRecipientInfo, 
//            OtherRecipientInfo

public class RecipientInfo extends ASN1Encodable
{

    public RecipientInfo(KeyTransRecipientInfo keytransrecipientinfo)
    {
        info = keytransrecipientinfo;
    }

    public RecipientInfo(KeyAgreeRecipientInfo keyagreerecipientinfo)
    {
        info = new DERTaggedObject(false, 1, keyagreerecipientinfo);
    }

    public RecipientInfo(KEKRecipientInfo kekrecipientinfo)
    {
        info = new DERTaggedObject(false, 2, kekrecipientinfo);
    }

    public RecipientInfo(PasswordRecipientInfo passwordrecipientinfo)
    {
        info = new DERTaggedObject(false, 3, passwordrecipientinfo);
    }

    public RecipientInfo(OtherRecipientInfo otherrecipientinfo)
    {
        info = new DERTaggedObject(false, 4, otherrecipientinfo);
    }

    public RecipientInfo(DERObject derobject)
    {
        info = derobject;
    }

    public static RecipientInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof RecipientInfo))
            return (RecipientInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new RecipientInfo((ASN1Sequence)obj);
        if(obj instanceof ASN1TaggedObject)
            return new RecipientInfo((ASN1TaggedObject)obj);
        else
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
    }

    public DERInteger getVersion()
    {
        if(info instanceof ASN1TaggedObject)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)info;
            switch(asn1taggedobject.getTagNo())
            {
            case 1: // '\001'
                return KeyAgreeRecipientInfo.getInstance(asn1taggedobject, false).getVersion();

            case 2: // '\002'
                return getKEKInfo(asn1taggedobject).getVersion();

            case 3: // '\003'
                return PasswordRecipientInfo.getInstance(asn1taggedobject, false).getVersion();

            case 4: // '\004'
                return new DERInteger(0);
            }
            throw new IllegalStateException("unknown tag");
        } else
        {
            return KeyTransRecipientInfo.getInstance(info).getVersion();
        }
    }

    public boolean isTagged()
    {
        return info instanceof ASN1TaggedObject;
    }

    public DEREncodable getInfo()
    {
        if(info instanceof ASN1TaggedObject)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)info;
            switch(asn1taggedobject.getTagNo())
            {
            case 1: // '\001'
                return KeyAgreeRecipientInfo.getInstance(asn1taggedobject, false);

            case 2: // '\002'
                return getKEKInfo(asn1taggedobject);

            case 3: // '\003'
                return PasswordRecipientInfo.getInstance(asn1taggedobject, false);

            case 4: // '\004'
                return OtherRecipientInfo.getInstance(asn1taggedobject, false);
            }
            throw new IllegalStateException("unknown tag");
        } else
        {
            return KeyTransRecipientInfo.getInstance(info);
        }
    }

    private KEKRecipientInfo getKEKInfo(ASN1TaggedObject asn1taggedobject)
    {
        if(asn1taggedobject.isExplicit())
            return KEKRecipientInfo.getInstance(asn1taggedobject, true);
        else
            return KEKRecipientInfo.getInstance(asn1taggedobject, false);
    }

    public DERObject toASN1Object()
    {
        return info.getDERObject();
    }

    DEREncodable info;
}
