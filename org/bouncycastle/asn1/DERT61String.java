// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DERString, 
//            DEROutputStream, DERObject

public class DERT61String extends ASN1Object
    implements DERString
{

    public static DERT61String getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERT61String))
            return (DERT61String)obj;
        if(obj instanceof ASN1OctetString)
            return new DERT61String(((ASN1OctetString)obj).getOctets());
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERT61String getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERT61String(byte abyte0[])
    {
        char ac[] = new char[abyte0.length];
        for(int i = 0; i != ac.length; i++)
            ac[i] = (char)(abyte0[i] & 0xff);

        string = new String(ac);
    }

    public DERT61String(String s)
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

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(20, getOctets());
    }

    public byte[] getOctets()
    {
        char ac[] = string.toCharArray();
        byte abyte0[] = new byte[ac.length];
        for(int i = 0; i != ac.length; i++)
            abyte0[i] = (byte)ac[i];

        return abyte0;
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERT61String))
            return false;
        else
            return getString().equals(((DERT61String)derobject).getString());
    }

    public int hashCode()
    {
        return getString().hashCode();
    }

    String string;
}
