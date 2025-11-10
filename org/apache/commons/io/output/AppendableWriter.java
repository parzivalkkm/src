// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AppendableWriter.java

package org.apache.commons.io.output;

import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

public class AppendableWriter extends Writer
{

    public AppendableWriter(Appendable appendable)
    {
        this.appendable = appendable;
    }

    public Writer append(char c)
        throws IOException
    {
        appendable.append(c);
        return this;
    }

    public Writer append(CharSequence csq)
        throws IOException
    {
        appendable.append(csq);
        return this;
    }

    public Writer append(CharSequence csq, int start, int end)
        throws IOException
    {
        appendable.append(csq, start, end);
        return this;
    }

    public void close()
        throws IOException
    {
    }

    public void flush()
        throws IOException
    {
    }

    public Appendable getAppendable()
    {
        return appendable;
    }

    public void write(char cbuf[], int off, int len)
        throws IOException
    {
        Objects.requireNonNull(cbuf, "Character array is missing");
        if(len < 0 || off + len > cbuf.length)
            throw new IndexOutOfBoundsException((new StringBuilder()).append("Array Size=").append(cbuf.length).append(", offset=").append(off).append(", length=").append(len).toString());
        for(int i = 0; i < len; i++)
            appendable.append(cbuf[off + i]);

    }

    public void write(int c)
        throws IOException
    {
        appendable.append((char)c);
    }

    public void write(String str, int off, int len)
        throws IOException
    {
        Objects.requireNonNull(str, "String is missing");
        appendable.append(str, off, off + len);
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

    private final Appendable appendable;
}
