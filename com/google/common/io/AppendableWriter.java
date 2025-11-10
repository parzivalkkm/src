// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AppendableWriter.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.*;

class AppendableWriter extends Writer
{

    AppendableWriter(Appendable target)
    {
        this.target = (Appendable)Preconditions.checkNotNull(target);
    }

    public void write(char cbuf[], int off, int len)
        throws IOException
    {
        checkNotClosed();
        target.append(new String(cbuf, off, len));
    }

    public void write(int c)
        throws IOException
    {
        checkNotClosed();
        target.append((char)c);
    }

    public void write(String str)
        throws IOException
    {
        checkNotClosed();
        target.append(str);
    }

    public void write(String str, int off, int len)
        throws IOException
    {
        checkNotClosed();
        target.append(str, off, off + len);
    }

    public void flush()
        throws IOException
    {
        checkNotClosed();
        if(target instanceof Flushable)
            ((Flushable)target).flush();
    }

    public void close()
        throws IOException
    {
        closed = true;
        if(target instanceof Closeable)
            ((Closeable)target).close();
    }

    public Writer append(char c)
        throws IOException
    {
        checkNotClosed();
        target.append(c);
        return this;
    }

    public Writer append(CharSequence charSeq)
        throws IOException
    {
        checkNotClosed();
        target.append(charSeq);
        return this;
    }

    public Writer append(CharSequence charSeq, int start, int end)
        throws IOException
    {
        checkNotClosed();
        target.append(charSeq, start, end);
        return this;
    }

    private void checkNotClosed()
        throws IOException
    {
        if(closed)
            throw new IOException("Cannot write to a closed writer.");
        else
            return;
    }

    public volatile Appendable append(char c)
        throws IOException
    {
        return append(c);
    }

    public volatile Appendable append(CharSequence charsequence, int i, int j)
        throws IOException
    {
        return append(charsequence, i, j);
    }

    public volatile Appendable append(CharSequence charsequence)
        throws IOException
    {
        return append(charsequence);
    }

    private final Appendable target;
    private boolean closed;
}
