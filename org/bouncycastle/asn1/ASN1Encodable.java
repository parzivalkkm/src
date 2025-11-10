// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1OutputStream, DEROutputStream, DEREncodable, DERObject

public abstract class ASN1Encodable
    implements DEREncodable
{

    public ASN1Encodable()
    {
    }

    public byte[] getEncoded()
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        ASN1OutputStream asn1outputstream = new ASN1OutputStream(bytearrayoutputstream);
        asn1outputstream.writeObject(this);
        return bytearrayoutputstream.toByteArray();
    }

    public byte[] getEncoded(String s)
        throws IOException
    {
        if(s.equals("DER"))
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            deroutputstream.writeObject(this);
            return bytearrayoutputstream.toByteArray();
        } else
        {
            return getEncoded();
        }
    }

    public byte[] getDEREncoded()
    {
        return getEncoded("DER");
        IOException ioexception;
        ioexception;
        return null;
    }

    public int hashCode()
    {
        return toASN1Object().hashCode();
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!(obj instanceof DEREncodable))
        {
            return false;
        } else
        {
            DEREncodable derencodable = (DEREncodable)obj;
            return toASN1Object().equals(derencodable.getDERObject());
        }
    }

    public DERObject getDERObject()
    {
        return toASN1Object();
    }

    public abstract DERObject toASN1Object();

    public static final String DER = "DER";
    public static final String BER = "BER";
}
