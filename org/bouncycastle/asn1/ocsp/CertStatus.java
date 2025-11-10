// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.ocsp:
//            RevokedInfo

public class CertStatus extends ASN1Encodable
    implements ASN1Choice
{

    public CertStatus()
    {
        tagNo = 0;
        value = new DERNull();
    }

    public CertStatus(RevokedInfo revokedinfo)
    {
        tagNo = 1;
        value = revokedinfo;
    }

    public CertStatus(int i, DEREncodable derencodable)
    {
        tagNo = i;
        value = derencodable;
    }

    public CertStatus(ASN1TaggedObject asn1taggedobject)
    {
        tagNo = asn1taggedobject.getTagNo();
        switch(asn1taggedobject.getTagNo())
        {
        case 0: // '\0'
            value = new DERNull();
            break;

        case 1: // '\001'
            value = RevokedInfo.getInstance(asn1taggedobject, false);
            break;

        case 2: // '\002'
            value = new DERNull();
            break;
        }
    }

    public static CertStatus getInstance(Object obj)
    {
        if(obj == null || (obj instanceof CertStatus))
            return (CertStatus)obj;
        if(obj instanceof ASN1TaggedObject)
            return new CertStatus((ASN1TaggedObject)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public static CertStatus getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public int getTagNo()
    {
        return tagNo;
    }

    public DEREncodable getStatus()
    {
        return value;
    }

    public DERObject toASN1Object()
    {
        return new DERTaggedObject(false, tagNo, value);
    }

    private int tagNo;
    private DEREncodable value;
}
