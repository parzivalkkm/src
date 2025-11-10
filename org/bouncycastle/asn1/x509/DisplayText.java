// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

public class DisplayText extends ASN1Encodable
    implements ASN1Choice
{

    public DisplayText(int i, String s)
    {
        if(s.length() > 200)
            s = s.substring(0, 200);
        contentType = i;
        switch(i)
        {
        case 0: // '\0'
            contents = new DERIA5String(s);
            break;

        case 2: // '\002'
            contents = new DERUTF8String(s);
            break;

        case 3: // '\003'
            contents = new DERVisibleString(s);
            break;

        case 1: // '\001'
            contents = new DERBMPString(s);
            break;

        default:
            contents = new DERUTF8String(s);
            break;
        }
    }

    public DisplayText(String s)
    {
        if(s.length() > 200)
            s = s.substring(0, 200);
        contentType = 2;
        contents = new DERUTF8String(s);
    }

    public DisplayText(DERString derstring)
    {
        contents = derstring;
    }

    public static DisplayText getInstance(Object obj)
    {
        if(obj instanceof DERString)
            return new DisplayText((DERString)obj);
        if(obj instanceof DisplayText)
            return (DisplayText)obj;
        else
            throw new IllegalArgumentException("illegal object in getInstance");
    }

    public static DisplayText getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERObject toASN1Object()
    {
        return (DERObject)contents;
    }

    public String getString()
    {
        return contents.getString();
    }

    public static final int CONTENT_TYPE_IA5STRING = 0;
    public static final int CONTENT_TYPE_BMPSTRING = 1;
    public static final int CONTENT_TYPE_UTF8STRING = 2;
    public static final int CONTENT_TYPE_VISIBLESTRING = 3;
    public static final int DISPLAY_TEXT_MAXIMUM_SIZE = 200;
    int contentType;
    DERString contents;
}
