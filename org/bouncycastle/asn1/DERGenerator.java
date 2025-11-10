// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Generator

public abstract class DERGenerator extends ASN1Generator
{

    protected DERGenerator(OutputStream outputstream)
    {
        super(outputstream);
        _tagged = false;
    }

    public DERGenerator(OutputStream outputstream, int i, boolean flag)
    {
        super(outputstream);
        _tagged = false;
        _tagged = true;
        _isExplicit = flag;
        _tagNo = i;
    }

    private void writeLength(OutputStream outputstream, int i)
        throws IOException
    {
        if(i > 127)
        {
            int j = 1;
            for(int k = i; (k >>>= 8) != 0;)
                j++;

            outputstream.write((byte)(j | 0x80));
            for(int l = (j - 1) * 8; l >= 0; l -= 8)
                outputstream.write((byte)(i >> l));

        } else
        {
            outputstream.write((byte)i);
        }
    }

    void writeDEREncoded(OutputStream outputstream, int i, byte abyte0[])
        throws IOException
    {
        outputstream.write(i);
        writeLength(outputstream, abyte0.length);
        outputstream.write(abyte0);
    }

    void writeDEREncoded(int i, byte abyte0[])
        throws IOException
    {
        if(_tagged)
        {
            int j = _tagNo | 0x80;
            if(_isExplicit)
            {
                int k = _tagNo | 0x20 | 0x80;
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                writeDEREncoded(((OutputStream) (bytearrayoutputstream)), i, abyte0);
                writeDEREncoded(_out, k, bytearrayoutputstream.toByteArray());
            } else
            if((i & 0x20) != 0)
                writeDEREncoded(_out, j | 0x20, abyte0);
            else
                writeDEREncoded(_out, j, abyte0);
        } else
        {
            writeDEREncoded(_out, i, abyte0);
        }
    }

    void writeDEREncoded(OutputStream outputstream, int i, InputStream inputstream)
        throws IOException
    {
        outputstream.write(i);
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        for(int j = 0; (j = inputstream.read()) >= 0;)
            bytearrayoutputstream.write(j);

        byte abyte0[] = bytearrayoutputstream.toByteArray();
        writeLength(outputstream, abyte0.length);
        outputstream.write(abyte0);
    }

    private boolean _tagged;
    private boolean _isExplicit;
    private int _tagNo;
}
