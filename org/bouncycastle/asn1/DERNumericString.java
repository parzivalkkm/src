// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DERString, 
//            DEROutputStream, DERObject

public class DERNumericString extends ASN1Object
    implements DERString
{

    public static DERNumericString getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERNumericString))
            return (DERNumericString)obj;
        if(obj instanceof ASN1OctetString)
            return new DERNumericString(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERNumericString getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERNumericString(byte abyte0[])
    {
        char ac[] = new char[abyte0.length];
        for(int i = 0; i != ac.length; i++)
            ac[i] = (char)(abyte0[i] & 0xff);

        string = new String(ac);
    }

    public DERNumericString(String s)
    {
        this(s, false);
    }

    public DERNumericString(String s, boolean flag)
    {
        if(flag && !isNumericString(s))
        {
            throw new IllegalArgumentException("string contains illegal characters");
        } else
        {
            string = s;
            return;
        }
    }

    public String getString()
    {
        return string;
    }

    public String toString()
    {
        return string;
    }

    public byte[] getOctets()
    {
        char ac[] = string.toCharArray();
        byte abyte0[] = new byte[ac.length];
        for(int i = 0; i != ac.length; i++)
            abyte0[i] = (byte)ac[i];

        return abyte0;
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(18, getOctets());
    }

    public int hashCode()
    {
        return getString().hashCode();
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERNumericString))
        {
            return false;
        } else
        {
            DERNumericString dernumericstring = (DERNumericString)derobject;
            return getString().equals(dernumericstring.getString());
        }
    }

    public static boolean isNumericString(String s)
    {
        for(int i = s.length() - 1; i >= 0; i--)
        {
            char c = s.charAt(i);
            if(c > '\177')
                return false;
            if(('0' > c || c > '9') && c != ' ')
                return false;
        }

        return true;
    }

    String string;
}
