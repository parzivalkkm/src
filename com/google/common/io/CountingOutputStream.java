// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CountingOutputStream.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.*;

public final class CountingOutputStream extends FilterOutputStream
{

    public CountingOutputStream(OutputStream out)
    {
        super((OutputStream)Preconditions.checkNotNull(out));
    }

    public long getCount()
    {
        return count;
    }

    public void write(byte b[], int off, int len)
        throws IOException
    {
        out.write(b, off, len);
        count += len;
    }

    public void write(int b)
        throws IOException
    {
        out.write(b);
        count++;
    }

    public void close()
        throws IOException
    {
        out.close();
    }

    private long count;
}
