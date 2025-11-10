// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DERString, 
//            DEROutputStream, DERObject

public class DERBMPString extends ASN1Object
    implements DERString
{

    public static DERBMPString getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERBMPString))
            return (DERBMPString)obj;
        if(obj instanceof ASN1OctetString)
            return new DERBMPString(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERBMPString getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERBMPString(byte abyte0[])
    {
        char ac[] = new char[abyte0.length / 2];
        for(int i = 0; i != ac.length; i++)
            ac[i] = (char)(abyte0[2 * i] << 8 | abyte0[2 * i + 1] & 0xff);

        string = new String(ac);
    }

    public DERBMPString(String s)
    {
        string = s;
    }

    public String getString()
    {
        return string;
    }

    public String toString()
    {
        return string;
    }

    public int hashCode()
    {
        return getString().hashCode();
    }

    protected boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERBMPString))
        {
            return false;
        } else
        {
            DERBMPString derbmpstring = (DERBMPString)derobject;
            return getString().equals(derbmpstring.getString());
        }
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        char ac[] = string.toCharArray();
        byte abyte0[] = new byte[ac.length * 2];
        for(int i = 0; i != ac.length; i++)
        {
            abyte0[2 * i] = (byte)(ac[i] >> 8);
            abyte0[2 * i + 1] = (byte)ac[i];
        }

        deroutputstream.writeEncoded(30, abyte0);
    }

    String string;
}
