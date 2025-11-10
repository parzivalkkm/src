// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, DEROutputStream, ASN1InputStream, DEREncodable, 
//            DERObject

public class DERApplicationSpecific extends ASN1Object
{

    public DERApplicationSpecific(int i, byte abyte0[])
    {
        tag = i;
        octets = abyte0;
    }

    public DERApplicationSpecific(int i, DEREncodable derencodable)
        throws IOException
    {
        this(true, i, derencodable);
    }

    public DERApplicationSpecific(boolean flag, int i, DEREncodable derencodable)
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(derencodable);
        byte abyte0[] = bytearrayoutputstream.toByteArray();
        if(i >= 31)
            throw new IOException("unsupported tag number");
        if(flag)
        {
            tag = i | 0x20;
            octets = abyte0;
        } else
        {
            tag = i;
            int j = getLengthOfLength(abyte0);
            byte abyte1[] = new byte[abyte0.length - j];
            System.arraycopy(abyte0, j, abyte1, 0, abyte1.length);
            octets = abyte1;
        }
    }

    private int getLengthOfLength(byte abyte0[])
    {
        int i;
        for(i = 2; (abyte0[i - 1] & 0x80) != 0; i++);
        return i;
    }

    public boolean isConstructed()
    {
        return (tag & 0x20) != 0;
    }

    public byte[] getContents()
    {
        return octets;
    }

    public int getApplicationTag()
    {
        return tag;
    }

    public DERObject getObject()
        throws IOException
    {
        return (new ASN1InputStream(getContents())).readObject();
    }

    public DERObject getObject(int i)
        throws IOException
    {
        if(tag >= 31)
        {
            throw new IOException("unsupported tag number");
        } else
        {
            byte abyte0[] = getEncoded();
            abyte0[0] = (byte)i;
            return (new ASN1InputStream(abyte0)).readObject();
        }
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(0x40 | tag, octets);
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERApplicationSpecific))
            return false;
        DERApplicationSpecific derapplicationspecific = (DERApplicationSpecific)derobject;
        if(tag != derapplicationspecific.tag)
            return false;
        if(octets.length != derapplicationspecific.octets.length)
            return false;
        for(int i = 0; i < octets.length; i++)
            if(octets[i] != derapplicationspecific.octets[i])
                return false;

        return true;
    }

    public int hashCode()
    {
        byte abyte0[] = getContents();
        int i = 0;
        for(int j = 0; j != abyte0.length; j++)
            i ^= (abyte0[j] & 0xff) << j % 4;

        return i ^ getApplicationTag();
    }

    private int tag;
    private byte octets[];
}
