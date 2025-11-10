// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DERString, 
//            DEROutputStream, DERObject

public class DERIA5String extends ASN1Object
    implements DERString
{

    public static DERIA5String getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERIA5String))
            return (DERIA5String)obj;
        if(obj instanceof ASN1OctetString)
            return new DERIA5String(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERIA5String getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERIA5String(byte abyte0[])
    {
        char ac[] = new char[abyte0.length];
        for(int i = 0; i != ac.length; i++)
            ac[i] = (char)(abyte0[i] & 0xff);

        string = new String(ac);
    }

    public DERIA5String(String s)
    {
        this(s, false);
    }

    public DERIA5String(String s, boolean flag)
    {
        if(flag && !isIA5String(s))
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
        deroutputstream.writeEncoded(22, getOctets());
    }

    public int hashCode()
    {
        return getString().hashCode();
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERIA5String))
        {
            return false;
        } else
        {
            DERIA5String deria5string = (DERIA5String)derobject;
            return getString().equals(deria5string.getString());
        }
    }

    public static boolean isIA5String(String s)
    {
        for(int i = s.length() - 1; i >= 0; i--)
        {
            char c = s.charAt(i);
            if(c > '\177')
                return false;
        }

        return true;
    }

    String string;
}
