// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.sasn1:
//            Asn1Generator

/**
 * @deprecated Class DerGenerator is deprecated
 */

public abstract class DerGenerator extends Asn1Generator
{

    protected DerGenerator(OutputStream outputstream)
    {
        super(outputstream);
        _tagged = false;
    }

    public DerGenerator(OutputStream outputstream, int i, boolean flag)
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

    void writeDerEncoded(OutputStream outputstream, int i, byte abyte0[])
        throws IOException
    {
        outputstream.write(i);
        writeLength(outputstream, abyte0.length);
        outputstream.write(abyte0);
    }

    void writeDerEncoded(int i, byte abyte0[])
        throws IOException
    {
        if(_tagged)
        {
            int j = _tagNo | 0x80;
            if(_isExplicit)
            {
                int k = _tagNo | 0x20 | 0x80;
                ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                writeDerEncoded(((OutputStream) (bytearrayoutputstream)), i, abyte0);
                writeDerEncoded(_out, k, bytearrayoutputstream.toByteArray());
            } else
            if((i & 0x20) != 0)
                writeDerEncoded(_out, j | 0x20, abyte0);
            else
                writeDerEncoded(_out, j, abyte0);
        } else
        {
            writeDerEncoded(_out, i, abyte0);
        }
    }

    void writeDerEncoded(OutputStream outputstream, int i, InputStream inputstream)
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
