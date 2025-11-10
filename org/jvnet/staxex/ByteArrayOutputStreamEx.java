// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ByteArrayOutputStreamEx.java

package org.jvnet.staxex;

import java.io.*;

// Referenced classes of package org.jvnet.staxex:
//            Base64Data

final class ByteArrayOutputStreamEx extends ByteArrayOutputStream
{

    public ByteArrayOutputStreamEx()
    {
    }

    public ByteArrayOutputStreamEx(int size)
    {
        super(size);
    }

    public void set(Base64Data dt, String mimeType)
    {
        dt.set(buf, count, mimeType);
    }

    public byte[] getBuffer()
    {
        return buf;
    }

    public void readFrom(InputStream is)
        throws IOException
    {
        do
        {
            if(count == buf.length)
            {
                byte data[] = new byte[buf.length * 2];
                System.arraycopy(buf, 0, data, 0, buf.length);
                buf = data;
            }
            int sz = is.read(buf, count, buf.length - count);
            if(sz < 0)
                return;
            count += sz;
        } while(true);
    }
}
