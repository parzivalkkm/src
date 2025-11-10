// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;
import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.util.encoders.Hex;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1TaggedObject, ASN1Sequence, BERConstructedOctetString, 
//            DEROutputStream, ASN1OctetStringParser, DEREncodable, DERObject

public abstract class ASN1OctetString extends ASN1Object
    implements ASN1OctetStringParser
{

    public static ASN1OctetString getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public static ASN1OctetString getInstance(Object obj)
    {
        if(obj == null || (obj instanceof ASN1OctetString))
            return (ASN1OctetString)obj;
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        if(obj instanceof ASN1Sequence)
        {
            Vector vector = new Vector();
            for(Enumeration enumeration = ((ASN1Sequence)obj).getObjects(); enumeration.hasMoreElements(); vector.addElement(enumeration.nextElement()));
            return new BERConstructedOctetString(vector);
        } else
        {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public ASN1OctetString(byte abyte0[])
    {
        string = abyte0;
    }

    public ASN1OctetString(DEREncodable derencodable)
    {
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            deroutputstream.writeObject(derencodable);
            deroutputstream.close();
            string = bytearrayoutputstream.toByteArray();
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("Error processing object : " + ioexception.toString());
        }
    }

    public InputStream getOctetStream()
    {
        return new ByteArrayInputStream(string);
    }

    public ASN1OctetStringParser parser()
    {
        return this;
    }

    public byte[] getOctets()
    {
        return string;
    }

    public int hashCode()
    {
        byte abyte0[] = getOctets();
        int i = 0;
        for(int j = 0; j != abyte0.length; j++)
            i ^= (abyte0[j] & 0xff) << j % 4;

        return i;
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof ASN1OctetString))
            return false;
        ASN1OctetString asn1octetstring = (ASN1OctetString)derobject;
        byte abyte0[] = asn1octetstring.string;
        byte abyte1[] = string;
        if(abyte0.length != abyte1.length)
            return false;
        for(int i = 0; i != abyte0.length; i++)
            if(abyte0[i] != abyte1[i])
                return false;

        return true;
    }

    abstract void encode(DEROutputStream deroutputstream)
        throws IOException;

    public String toString()
    {
        return "#" + new String(Hex.encode(string));
    }

    byte string[];
}
