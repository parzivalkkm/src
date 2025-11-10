// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DemuxOutputStream.java

package org.apache.commons.io.output;

import java.io.*;
import org.apache.commons.io.IOUtils;

public class DemuxOutputStream extends OutputStream
{

    public DemuxOutputStream()
    {
    }

    public OutputStream bindStream(OutputStream output)
    {
        OutputStream stream = (OutputStream)outputStreamThreadLocal.get();
        outputStreamThreadLocal.set(output);
        return stream;
    }

    public void close()
        throws IOException
    {
        IOUtils.close((Closeable)outputStreamThreadLocal.get());
    }

    public void flush()
        throws IOException
    {
        OutputStream output = (OutputStream)outputStreamThreadLocal.get();
        if(null != output)
            output.flush();
    }

    public void write(int ch)
        throws IOException
    {
        OutputStream output = (OutputStream)outputStreamThreadLocal.get();
        if(null != output)
            output.write(ch);
    }

    private final InheritableThreadLocal outputStreamThreadLocal = new InheritableThreadLocal();
}
