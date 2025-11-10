// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.sasn1:
//            DerGenerator, DerObject

/**
 * @deprecated Class DerSequenceGenerator is deprecated
 */

public class DerSequenceGenerator extends DerGenerator
{

    public DerSequenceGenerator(OutputStream outputstream)
        throws IOException
    {
        super(outputstream);
        _bOut = new ByteArrayOutputStream();
    }

    public DerSequenceGenerator(OutputStream outputstream, int i, boolean flag)
        throws IOException
    {
        super(outputstream, i, flag);
        _bOut = new ByteArrayOutputStream();
    }

    public void addObject(DerObject derobject)
        throws IOException
    {
        _bOut.write(derobject.getEncoded());
    }

    public OutputStream getRawOutputStream()
    {
        return _bOut;
    }

    public void close()
        throws IOException
    {
        writeDerEncoded(48, _bOut.toByteArray());
    }

    private final ByteArrayOutputStream _bOut;
}
