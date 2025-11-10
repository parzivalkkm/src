// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.sasn1:
//            Asn1Generator

/**
 * @deprecated Class BerGenerator is deprecated
 */

public class BerGenerator extends Asn1Generator
{

    protected BerGenerator(OutputStream outputstream)
    {
        super(outputstream);
        _tagged = false;
    }

    public BerGenerator(OutputStream outputstream, int i, boolean flag)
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

    protected void writeBerHeader(int i)
        throws IOException
    {
        int j = _tagNo | 0x80;
        if(_tagged)
        {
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

    protected void writeBerBody(InputStream inputstream)
        throws IOException
    {
        int i;
        while((i = inputstream.read()) >= 0) 
            _out.write(i);
    }

    protected void writeBerEnd()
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
