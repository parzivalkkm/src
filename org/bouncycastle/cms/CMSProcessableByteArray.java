// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package org.bouncycastle.cms:
//            CMSProcessable, CMSException

public class CMSProcessableByteArray
    implements CMSProcessable
{

    public CMSProcessableByteArray(byte abyte0[])
    {
        bytes = abyte0;
    }

    public void write(OutputStream outputstream)
        throws IOException, CMSException
    {
        outputstream.write(bytes);
    }

    public Object getContent()
    {
        return bytes.clone();
    }

    private byte bytes[];
}
