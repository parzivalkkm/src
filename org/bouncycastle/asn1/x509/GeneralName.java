// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;
import org.bouncycastle.util.IPAddress;
import org.bouncycastle.util.Strings;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            X509Name

public class GeneralName extends ASN1Encodable
    implements ASN1Choice
{

    public GeneralName(X509Name x509name)
    {
        obj = x509name;
        tag = 4;
    }

    /**
     * @deprecated Method GeneralName is deprecated
     */

    public GeneralName(DERObject derobject, int i)
    {
        obj = derobject;
        tag = i;
    }

    public GeneralName(int i, ASN1Encodable asn1encodable)
    {
        obj = asn1encodable;
        tag = i;
    }

    public GeneralName(int i, String s)
    {
        tag = i;
        if(i == 1 || i == 2 || i == 6)
            obj = new DERIA5String(s);
        else
        if(i == 8)
            obj = new DERObjectIdentifier(s);
        else
        if(i == 4)
            obj = new X509Name(s);
        else
        if(i == 7)
        {
            if(IPAddress.isValid(s))
                obj = new DEROctetString(Strings.toUTF8ByteArray(s));
            else
                throw new IllegalArgumentException("IP Address is invalid");
        } else
        {
            throw new IllegalArgumentException("can't process String for tag: " + i);
        }
    }

    public static GeneralName getInstance(Object obj1)
    {
        if(obj1 == null || (obj1 instanceof GeneralName))
            return (GeneralName)obj1;
        if(obj1 instanceof ASN1TaggedObject)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)obj1;
            int i = asn1taggedobject.getTagNo();
            switch(i)
            {
            case 0: // '\0'
                return new GeneralName(i, ASN1Sequence.getInstance(asn1taggedobject, false));

            case 1: // '\001'
                return new GeneralName(i, DERIA5String.getInstance(asn1taggedobject, false));

            case 2: // '\002'
                return new GeneralName(i, DERIA5String.getInstance(asn1taggedobject, false));

            case 3: // '\003'
                throw new IllegalArgumentException("unknown tag: " + i);

            case 4: // '\004'
                return new GeneralName(i, ASN1Sequence.getInstance(asn1taggedobject, true));

            case 5: // '\005'
                return new GeneralName(i, ASN1Sequence.getInstance(asn1taggedobject, false));

            case 6: // '\006'
                return new GeneralName(i, DERIA5String.getInstance(asn1taggedobject, false));

            case 7: // '\007'
                return new GeneralName(i, ASN1OctetString.getInstance(asn1taggedobject, false));

            case 8: // '\b'
                return new GeneralName(i, DERObjectIdentifier.getInstance(asn1taggedobject, false));
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance");
    }

    public static GeneralName getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1TaggedObject.getInstance(asn1taggedobject, true));
    }

    public int getTagNo()
    {
        return tag;
    }

    public DEREncodable getName()
    {
        return obj;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append(tag);
        stringbuffer.append(": ");
        switch(tag)
        {
        case 1: // '\001'
        case 2: // '\002'
        case 6: // '\006'
            stringbuffer.append(DERIA5String.getInstance(obj).getString());
            break;

        case 4: // '\004'
            stringbuffer.append(X509Name.getInstance(obj).toString());
            break;

        case 3: // '\003'
        case 5: // '\005'
        default:
            stringbuffer.append(obj.toString());
            break;
        }
        return stringbuffer.toString();
    }

    public DERObject toASN1Object()
    {
        if(tag == 4)
            return new DERTaggedObject(true, tag, obj);
        else
            return new DERTaggedObject(false, tag, obj);
    }

    public static final int otherName = 0;
    public static final int rfc822Name = 1;
    public static final int dNSName = 2;
    public static final int x400Address = 3;
    public static final int directoryName = 4;
    public static final int ediPartyName = 5;
    public static final int uniformResourceIdentifier = 6;
    public static final int iPAddress = 7;
    public static final int registeredID = 8;
    DEREncodable obj;
    int tag;
}
