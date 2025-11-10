// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharSequenceReader.java

package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;

final class CharSequenceReader extends Reader
{

    public CharSequenceReader(CharSequence seq)
    {
        this.seq = (CharSequence)Preconditions.checkNotNull(seq);
    }

    private void checkOpen()
        throws IOException
    {
        if(seq == null)
            throw new IOException("reader closed");
        else
            return;
    }

    private boolean hasRemaining()
    {
        return remaining() > 0;
    }

    private int remaining()
    {
        return seq.length() - pos;
    }

    public synchronized int read(CharBuffer target)
        throws IOException
    {
        Preconditions.checkNotNull(target);
        checkOpen();
        if(!hasRemaining())
            return -1;
        int charsToRead = Math.min(target.remaining(), remaining());
        for(int i = 0; i < charsToRead; i++)
            target.put(seq.charAt(pos++));

        return charsToRead;
    }

    public synchronized int read()
        throws IOException
    {
        checkOpen();
        return hasRemaining() ? seq.charAt(pos++) : -1;
    }

    public synchronized int read(char cbuf[], int off, int len)
        throws IOException
    {
        Preconditions.checkPositionIndexes(off, off + len, cbuf.length);
        checkOpen();
        if(!hasRemaining())
            return -1;
        int charsToRead = Math.min(len, remaining());
        for(int i = 0; i < charsToRead; i++)
            cbuf[off + i] = seq.charAt(pos++);

        return charsToRead;
    }

    public synchronized long skip(long n)
        throws IOException
    {
        Preconditions.checkArgument(n >= 0L, "n (%s) may not be negative", n);
        checkOpen();
        int charsToSkip = (int)Math.min(remaining(), n);
        pos += charsToSkip;
        return (long)charsToSkip;
    }

    public synchronized boolean ready()
        throws IOException
    {
        checkOpen();
        return true;
    }

    public boolean markSupported()
    {
        return true;
    }

    public synchronized void mark(int readAheadLimit)
        throws IOException
    {
        Preconditions.checkArgument(readAheadLimit >= 0, "readAheadLimit (%s) may not be negative", readAheadLimit);
        checkOpen();
        mark = pos;
    }

    public synchronized void reset()
        throws IOException
    {
        checkOpen();
        pos = mark;
    }

    public synchronized void close()
        throws IOException
    {
        seq = null;
    }

    private CharSequence seq;
    private int pos;
    private int mark;
}
