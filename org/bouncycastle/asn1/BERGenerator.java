// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Generator

public class BERGenerator extends ASN1Generator
{

    protected BERGenerator(OutputStream outputstream)
    {
        super(outputstream);
        _tagged = false;
    }

    public BERGenerator(OutputStream outputstream, int i, boolean flag)
    {
        super(outputstream);
        _tagged = false;
        _tagged = true;
        _isExplicit = flag;
        _tagNo = i;
    }

    public OutputStream getRawOutputStream()
    {
        return _out;
    }

    private void writeHdr(int i)
        throws IOException
    {
        _out.write(i);
        _out.write(128);
    }

    protected void writeBERHeader(int i)
        throws IOException
    {
        if(_tagged)
        {
            int j = _tagNo | 0x80;
            if(_isExplicit)
            {
                writeHdr(j | 0x20);
                writeHdr(i);
            } else
            if((i & 0x20) != 0)
                writeHdr(j | 0x20);
            else
                writeHdr(j);
        } else
        {
            writeHdr(i);
        }
    }

    protected void writeBERBody(InputStream inputstream)
        throws IOException
    {
        int i;
        while((i = inputstream.read()) >= 0) 
            _out.write(i);
    }

    protected void writeBEREnd()
        throws IOException
    {
        _out.write(0);
        _out.write(0);
        if(_tagged && _isExplicit)
        {
            _out.write(0);
            _out.write(0);
        }
    }

    private boolean _tagged;
    private boolean _isExplicit;
    private int _tagNo;
}
