// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.asn1:
//            DERGenerator, DEROutputStream, DEREncodable, DERObject

public class DERSequenceGenerator extends DERGenerator
{

    public DERSequenceGenerator(OutputStream outputstream)
        throws IOException
    {
        super(outputstream);
        _bOut = new ByteArrayOutputStream();
    }

    public DERSequenceGenerator(OutputStream outputstream, int i, boolean flag)
        throws IOException
    {
        super(outputstream, i, flag);
        _bOut = new ByteArrayOutputStream();
    }

    public void addObject(DEREncodable derencodable)
        throws IOException
    {
        derencodable.getDERObject().encode(new DEROutputStream(_bOut));
    }

    public OutputStream getRawOutputStream()
    {
        return _bOut;
    }

    public void close()
        throws IOException
    {
        writeDEREncoded(48, _bOut.toByteArray());
    }

    private final ByteArrayOutputStream _bOut;
}
