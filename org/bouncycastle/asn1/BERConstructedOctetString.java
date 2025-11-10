// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

// Referenced classes of package org.bouncycastle.asn1:
//            DEROctetString, ASN1OutputStream, BEROutputStream, DEREncodable, 
//            DEROutputStream, DERObject

public class BERConstructedOctetString extends DEROctetString
{

    private static byte[] toBytes(Vector vector)
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        for(int i = 0; i != vector.size(); i++)
            try
            {
                DEROctetString deroctetstring = (DEROctetString)vector.elementAt(i);
                bytearrayoutputstream.write(deroctetstring.getOctets());
            }
            catch(ClassCastException classcastexception)
            {
                throw new IllegalArgumentException(vector.elementAt(i).getClass().getName() + " found in input should only contain DEROctetString");
            }
            catch(IOException ioexception)
            {
                throw new IllegalArgumentException("exception converting octets " + ioexception.toString());
            }

        return bytearrayoutputstream.toByteArray();
    }

    public BERConstructedOctetString(byte abyte0[])
    {
        super(abyte0);
    }

    public BERConstructedOctetString(Vector vector)
    {
        super(toBytes(vector));
        octs = vector;
    }

    public BERConstructedOctetString(DERObject derobject)
    {
        super(derobject);
    }

    public BERConstructedOctetString(DEREncodable derencodable)
    {
        super(derencodable.getDERObject());
    }

    public byte[] getOctets()
    {
        return string;
    }

    public Enumeration getObjects()
    {
        if(octs == null)
            return generateOcts().elements();
        else
            return octs.elements();
    }

    private Vector generateOcts()
    {
        int i = 0;
        int j = 0;
        Vector vector = new Vector();
        for(; j + 1 < string.length; j++)
            if(string[j] == 0 && string[j + 1] == 0)
            {
                byte abyte0[] = new byte[(j - i) + 1];
                System.arraycopy(string, i, abyte0, 0, abyte0.length);
                vector.addElement(new DEROctetString(abyte0));
                i = j + 1;
            }

        byte abyte1[] = new byte[string.length - i];
        System.arraycopy(string, i, abyte1, 0, abyte1.length);
        vector.addElement(new DEROctetString(abyte1));
        return vector;
    }

    public void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        if((deroutputstream instanceof ASN1OutputStream) || (deroutputstream instanceof BEROutputStream))
        {
            deroutputstream.write(36);
            deroutputstream.write(128);
            if(octs != null)
            {
                for(int i = 0; i != octs.size(); i++)
                    deroutputstream.writeObject(octs.elementAt(i));

            } else
            {
                for(int j = 0; j < string.length; j += 1000)
                {
                    int k;
                    if(j + 1000 > string.length)
                        k = string.length;
                    else
                        k = j + 1000;
                    byte abyte0[] = new byte[k - j];
                    System.arraycopy(string, j, abyte0, 0, abyte0.length);
                    deroutputstream.writeObject(new DEROctetString(abyte0));
                }

            }
            deroutputstream.write(0);
            deroutputstream.write(0);
        } else
        {
            super.encode(deroutputstream);
        }
    }

    private static final int MAX_LENGTH = 1000;
    private Vector octs;
}
