// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClosedWriter.java

package org.apache.commons.io.output;

import java.io.IOException;
import java.io.Writer;

public class ClosedWriter extends Writer
{

    public ClosedWriter()
    {
    }

    public void write(char cbuf[], int off, int len)
        throws IOException
    {
        throw new IOException((new StringBuilder()).append("write(").append(new String(cbuf)).append(", ").append(off).append(", ").append(len).append(") failed: stream is closed").toString());
    }

    public void flush()
        throws IOException
    {
        throw new IOException("flush() failed: stream is closed");
    }

    public void close()
        throws IOException
    {
    }

    public static final ClosedWriter CLOSED_WRITER = new ClosedWriter();

}
