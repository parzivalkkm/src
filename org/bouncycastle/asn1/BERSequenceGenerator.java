// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package org.bouncycastle.asn1:
//            BERGenerator, DEROutputStream, DEREncodable, DERObject

public class BERSequenceGenerator extends BERGenerator
{

    public BERSequenceGenerator(OutputStream outputstream)
        throws IOException
    {
        super(outputstream);
        writeBERHeader(48);
    }

    public BERSequenceGenerator(OutputStream outputstream, int i, boolean flag)
        throws IOException
    {
        super(outputstream, i, flag);
        writeBERHeader(48);
    }

    public void addObject(DEREncodable derencodable)
        throws IOException
    {
        derencodable.getDERObject().encode(new DEROutputStream(_out));
    }

    public void close()
        throws IOException
    {
        writeBEREnd();
    }
}
