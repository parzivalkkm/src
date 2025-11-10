// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DERString, 
//            DEROutputStream, DERObject

public class DERVisibleString extends ASN1Object
    implements DERString
{

    public static DERVisibleString getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERVisibleString))
            return (DERVisibleString)obj;
        if(obj instanceof ASN1OctetString)
            return new DERVisibleString(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERVisibleString getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERVisibleString(byte abyte0[])
    {
        char ac[] = new char[abyte0.length];
        for(int i = 0; i != ac.length; i++)
            ac[i] = (char)(abyte0[i] & 0xff);

        string = new String(ac);
    }

    public DERVisibleString(String s)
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
        deroutputstream.writeEncoded(26, getOctets());
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERVisibleString))
            return false;
        else
            return getString().equals(((DERVisibleString)derobject).getString());
    }

    public int hashCode()
    {
        return getString().hashCode();
    }

    String string;
}
