// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BrokenWriter.java

package org.apache.commons.io.output;

import java.io.IOException;
import java.io.Writer;

public class BrokenWriter extends Writer
{

    public BrokenWriter(IOException exception)
    {
        this.exception = exception;
    }

    public BrokenWriter()
    {
        this(new IOException("Broken writer"));
    }

    public void write(char cbuf[], int off, int len)
        throws IOException
    {
        throw exception;
    }

    public void flush()
        throws IOException
    {
        throw exception;
    }

    public void close()
        throws IOException
    {
        throw exception;
    }

    private final IOException exception;
}
