// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DemuxInputStream.java

package org.apache.commons.io.input;

import java.io.*;
import org.apache.commons.io.IOUtils;

public class DemuxInputStream extends InputStream
{

    public DemuxInputStream()
    {
    }

    public InputStream bindStream(InputStream input)
    {
        InputStream oldValue = (InputStream)inputStream.get();
        inputStream.set(input);
        return oldValue;
    }

    public void close()
        throws IOException
    {
        IOUtils.close((Closeable)inputStream.get());
    }

    public int read()
        throws IOException
    {
        InputStream input = (InputStream)inputStream.get();
        if(null != input)
            return input.read();
        else
            return -1;
    }

    private final InheritableThreadLocal inputStream = new InheritableThreadLocal();
}
