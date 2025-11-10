// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            GeneralNames

public class DistributionPointName extends ASN1Encodable
    implements ASN1Choice
{

    public static DistributionPointName getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1TaggedObject.getInstance(asn1taggedobject, true));
    }

    public static DistributionPointName getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DistributionPointName))
            return (DistributionPointName)obj;
        if(obj instanceof ASN1TaggedObject)
            return new DistributionPointName((ASN1TaggedObject)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public DistributionPointName(int i, DEREncodable derencodable)
    {
        type = i;
        name = derencodable;
    }

    public DistributionPointName(int i, ASN1Encodable asn1encodable)
    {
        type = i;
        name = asn1encodable;
    }

    public int getType()
    {
        return type;
    }

    public ASN1Encodable getName()
    {
        return (ASN1Encodable)name;
    }

    public DistributionPointName(ASN1TaggedObject asn1taggedobject)
    {
        type = asn1taggedobject.getTagNo();
        if(type == 0)
            name = GeneralNames.getInstance(asn1taggedobject, false);
        else
            name = ASN1Set.getInstance(asn1taggedobject, false);
    }

    public DERObject toASN1Object()
    {
        return new DERTaggedObject(false, type, name);
    }

    public String toString()
    {
        String s = System.getProperty("line.separator");
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append("DistributionPointName: [");
        stringbuffer.append(s);
        if(type == 0)
            appendObject(stringbuffer, s, "fullName", name.toString());
        else
            appendObject(stringbuffer, s, "nameRelativeToCRLIssuer", name.toString());
        stringbuffer.append("]");
        stringbuffer.append(s);
        return stringbuffer.toString();
    }

    private void appendObject(StringBuffer stringbuffer, String s, String s1, String s2)
    {
        String s3 = "    ";
        stringbuffer.append(s3);
        stringbuffer.append(s1);
        stringbuffer.append(":");
        stringbuffer.append(s);
        stringbuffer.append(s3);
        stringbuffer.append(s3);
        stringbuffer.append(s2);
        stringbuffer.append(s);
    }

    DEREncodable name;
    int type;
    public static final int FULL_NAME = 0;
    public static final int NAME_RELATIVE_TO_CRL_ISSUER = 1;
}
