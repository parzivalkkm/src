// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.asn1:
//            DERObject, DEREncodable, DERTags

public class DEROutputStream extends FilterOutputStream
    implements DERTags
{

    public DEROutputStream(OutputStream outputstream)
    {
        super(outputstream);
    }

    private void writeLength(int i)
        throws IOException
    {
        if(i > 127)
        {
            int j = 1;
            for(int k = i; (k >>>= 8) != 0;)
                j++;

            write((byte)(j | 0x80));
            for(int l = (j - 1) * 8; l >= 0; l -= 8)
                write((byte)(i >> l));

        } else
        {
            write((byte)i);
        }
    }

    void writeEncoded(int i, byte abyte0[])
        throws IOException
    {
        write(i);
        writeLength(abyte0.length);
        write(abyte0);
    }

    protected void writeNull()
        throws IOException
    {
        write(5);
        write(0);
    }

    public void write(byte abyte0[])
        throws IOException
    {
        out.write(abyte0, 0, abyte0.length);
    }

    public void write(byte abyte0[], int i, int j)
        throws IOException
    {
        out.write(abyte0, i, j);
    }

    public void writeObject(Object obj)
        throws IOException
    {
        if(obj == null)
            writeNull();
        else
        if(obj instanceof DERObject)
            ((DERObject)obj).encode(this);
        else
        if(obj instanceof DEREncodable)
            ((DEREncodable)obj).getDERObject().encode(this);
        else
            throw new IOException("object not DEREncodable");
    }
}
