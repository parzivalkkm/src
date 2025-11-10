// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package org.bouncycastle.sasn1:
//            BerGenerator, DerObject

/**
 * @deprecated Class BerSequenceGenerator is deprecated
 */

public class BerSequenceGenerator extends BerGenerator
{

    public BerSequenceGenerator(OutputStream outputstream)
        throws IOException
    {
        super(outputstream);
        writeBerHeader(48);
    }

    public BerSequenceGenerator(OutputStream outputstream, int i, boolean flag)
        throws IOException
    {
        super(outputstream, i, flag);
        writeBerHeader(48);
    }

    public void addObject(DerObject derobject)
        throws IOException
    {
        _out.write(derobject.getEncoded());
    }

    public void close()
        throws IOException
    {
        writeBerEnd();
    }
}
