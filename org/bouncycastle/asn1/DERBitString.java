// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DEROutputStream, 
//            ASN1OutputStream, DERString, DEREncodable, DERObject

public class DERBitString extends ASN1Object
    implements DERString
{

    protected static int getPadBits(int i)
    {
        int j = 0;
        for(int k = 3; k >= 0; k--)
        {
            if(k != 0)
            {
                if(i >> k * 8 == 0)
                    continue;
                j = i >> k * 8 & 0xff;
                break;
            }
            if(i == 0)
                continue;
            j = i & 0xff;
            break;
        }

        if(j == 0)
            return 7;
        int l;
        for(l = 1; ((j <<= 1) & 0xff) != 0; l++);
        return 8 - l;
    }

    protected static byte[] getBytes(int i)
    {
        int j = 4;
        for(int k = 3; k >= 1 && (i & 255 << k * 8) == 0; k--)
            j--;

        byte abyte0[] = new byte[j];
        for(int l = 0; l < j; l++)
            abyte0[l] = (byte)(i >> l * 8 & 0xff);

        return abyte0;
    }

    public static DERBitString getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERBitString))
            return (DERBitString)obj;
        if(obj instanceof ASN1OctetString)
        {
            byte abyte0[] = ((ASN1OctetString)obj).getOctets();
            byte byte0 = abyte0[0];
            byte abyte1[] = new byte[abyte0.length - 1];
            System.arraycopy(abyte0, 1, abyte1, 0, abyte0.length - 1);
            return new DERBitString(abyte1, byte0);
        }
        if(obj instanceof ASN1TaggedObject)
            return getInstance(((ASN1TaggedObject)obj).getObject());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERBitString getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    protected DERBitString(byte byte0, int i)
    {
        data = new byte[1];
        data[0] = byte0;
        padBits = i;
    }

    public DERBitString(byte abyte0[], int i)
    {
        data = abyte0;
        padBits = i;
    }

    public DERBitString(byte abyte0[])
    {
        this(abyte0, 0);
    }

    public DERBitString(DEREncodable derencodable)
    {
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            deroutputstream.writeObject(derencodable);
            deroutputstream.close();
            data = bytearrayoutputstream.toByteArray();
            padBits = 0;
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("Error processing object : " + ioexception.toString());
        }
    }

    public byte[] getBytes()
    {
        return data;
    }

    public int getPadBits()
    {
        return padBits;
    }

    public int intValue()
    {
        int i = 0;
        for(int j = 0; j != data.length && j != 4; j++)
            i |= (data[j] & 0xff) << 8 * j;

        return i;
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        byte abyte0[] = new byte[getBytes().length + 1];
        abyte0[0] = (byte)getPadBits();
        System.arraycopy(getBytes(), 0, abyte0, 1, abyte0.length - 1);
        deroutputstream.writeEncoded(3, abyte0);
    }

    public int hashCode()
    {
        int i = 0;
        for(int j = 0; j != data.length; j++)
            i ^= (data[j] & 0xff) << j % 4;

        return i;
    }

    protected boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERBitString))
            return false;
        DERBitString derbitstring = (DERBitString)derobject;
        if(data.length != derbitstring.data.length)
            return false;
        for(int i = 0; i != data.length; i++)
            if(data[i] != derbitstring.data[i])
                return false;

        return padBits == derbitstring.padBits;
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

    private static final char table[] = {
        '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 
        'A', 'B', 'C', 'D', 'E', 'F'
    };
    protected byte data[];
    protected int padBits;

}
