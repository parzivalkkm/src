// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.sasn1;

import java.io.*;

// Referenced classes of package org.bouncycastle.sasn1:
//            IndefiniteLengthInputStream

abstract class LimitedInputStream extends InputStream
{

    LimitedInputStream(InputStream inputstream)
    {
        _in = inputstream;
    }

    byte[] toByteArray()
        throws IOException
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        for(int i = 0; (i = read()) >= 0;)
            bytearrayoutputstream.write(i);

        return bytearrayoutputstream.toByteArray();
    }

    InputStream getUnderlyingStream()
    {
        return _in;
    }

    protected void setParentEofDetect(boolean flag)
    {
        if(_in instanceof IndefiniteLengthInputStream)
            ((IndefiniteLengthInputStream)_in).setEofOn00(flag);
    }

    protected final InputStream _in;
}
