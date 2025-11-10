// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CountingInputStream.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.*;

public final class CountingInputStream extends FilterInputStream
{

    public CountingInputStream(InputStream in)
    {
        super((InputStream)Preconditions.checkNotNull(in));
        mark = -1L;
    }

    public long getCount()
    {
        return count;
    }

    public int read()
        throws IOException
    {
        int result = in.read();
        if(result != -1)
            count++;
        return result;
    }

    public int read(byte b[], int off, int len)
        throws IOException
    {
        int result = in.read(b, off, len);
        if(result != -1)
            count += result;
        return result;
    }

    public long skip(long n)
        throws IOException
    {
        long result = in.skip(n);
        count += result;
        return result;
    }

    public synchronized void mark(int readlimit)
    {
        in.mark(readlimit);
        mark = count;
    }

    public synchronized void reset()
        throws IOException
    {
        if(!in.markSupported())
            throw new IOException("Mark not supported");
        if(mark == -1L)
        {
            throw new IOException("Mark not set");
        } else
        {
            in.reset();
            count = mark;
            return;
        }
    }

    private long count;
    private long mark;
}
