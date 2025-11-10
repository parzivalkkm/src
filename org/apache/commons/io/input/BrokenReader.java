// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BrokenReader.java

package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Reader;

public class BrokenReader extends Reader
{

    public BrokenReader(IOException exception)
    {
        this.exception = exception;
    }

    public BrokenReader()
    {
        this(new IOException("Broken reader"));
    }

    public int read(char cbuf[], int off, int len)
        throws IOException
    {
        throw exception;
    }

    public long skip(long n)
        throws IOException
    {
        throw exception;
    }

    public boolean ready()
        throws IOException
    {
        throw exception;
    }

    public void mark(int readAheadLimit)
        throws IOException
    {
        throw exception;
    }

    public synchronized void reset()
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
