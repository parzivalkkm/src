// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1OutputStream, DERString, 
//            ASN1TaggedObject, DEROutputStream, DERObject

public class DERUniversalString extends ASN1Object
    implements DERString
{

    public static DERUniversalString getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERUniversalString))
            return (DERUniversalString)obj;
        if(obj instanceof ASN1OctetString)
            return new DERUniversalString(((ASN1OctetString)obj).getOctets());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERUniversalString getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERUniversalString(byte abyte0[])
    {
        string = abyte0;
    }

    public String getString()
    {
        StringBuffer stringbuffer = new StringBuffer("#");
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        try
        {
            asn1outputstream.writeObject(this);
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException("internal error encoding BitString");
        }
        byte abyte0[] = bytearrayoutputstream.toByteArray();
        for(int i = 0; i != abyte0.length; i++)
        {
            stringbuffer.append(table[abyte0[i] >>> 4 & 0xf]);
            stringbuffer.append(table[abyte0[i] & 0xf]);
        }

        return stringbuffer.toString();
    }

    public String toString()
    {
        return getString();
    }

    public byte[] getOctets()
    {
        return string;
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(28, getOctets());
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERUniversalString))
            return false;
        else
            return getString().equals(((DERUniversalString)derobject).getString());
    }

    public int hashCode()
    {
        return getString().hashCode();
    }

    private static final char table[] = {
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
        'A', 'B', 'C', 'D', 'E', 'F'
    };
    private byte string[];

}
