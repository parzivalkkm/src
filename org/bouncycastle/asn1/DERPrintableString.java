// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DERString, 
//            DEROutputStream, DERObject

public class DERPrintableString extends ASN1Object
    implements DERString
{

    public static DERPrintableString getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERPrintableString))
            return (DERPrintableString)obj;
        if(obj instanceof ASN1OctetString)
            return new DERPrintableString(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERPrintableString getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERPrintableString(byte abyte0[])
    {
        char ac[] = new char[abyte0.length];
        for(int i = 0; i != ac.length; i++)
            ac[i] = (char)(abyte0[i] & 0xff);

        string = new String(ac);
    }

    public DERPrintableString(String s)
    {
        this(s, false);
    }

    public DERPrintableString(String s, boolean flag)
    {
        if(flag && !isPrintableString(s))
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
        deroutputstream.writeEncoded(19, getOctets());
    }

    public int hashCode()
    {
        return getString().hashCode();
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERPrintableString))
        {
            return false;
        } else
        {
            DERPrintableString derprintablestring = (DERPrintableString)derobject;
            return getString().equals(derprintablestring.getString());
        }
    }

    public String toString()
    {
        return string;
    }

    public static boolean isPrintableString(String s)
    {
        int i = s.length() - 1;
        do
            if(i >= 0)
            {
                char c = s.charAt(i);
                if(c > '\177')
                    return false;
                if(('a' > c || c > 'z') && ('A' > c || c > 'Z') && ('0' > c || c > '9'))
                    switch(c)
                    {
                    case 33: // '!'
                    case 34: // '"'
                    case 35: // '#'
                    case 36: // '$'
                    case 37: // '%'
                    case 38: // '&'
                    case 42: // '*'
                    case 48: // '0'
                    case 49: // '1'
                    case 50: // '2'
                    case 51: // '3'
                    case 52: // '4'
                    case 53: // '5'
                    case 54: // '6'
                    case 55: // '7'
                    case 56: // '8'
                    case 57: // '9'
                    case 59: // ';'
                    case 60: // '<'
                    case 62: // '>'
                    default:
                        return false;

                    case 32: // ' '
                    case 39: // '\''
                    case 40: // '('
                    case 41: // ')'
                    case 43: // '+'
                    case 44: // ','
                    case 45: // '-'
                    case 46: // '.'
                    case 47: // '/'
                    case 58: // ':'
                    case 61: // '='
                    case 63: // '?'
                        break;
                    }
                i--;
            } else
            {
                return true;
            }
        while(true);
    }

    String string;
}
