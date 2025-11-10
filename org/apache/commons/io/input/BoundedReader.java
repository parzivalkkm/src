// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BoundedReader.java

package org.apache.commons.io.input;

import java.io.IOException;
import java.io.Reader;

public class BoundedReader extends Reader
{

    public BoundedReader(Reader target, int maxCharsFromTargetReader)
        throws IOException
    {
        charsRead = 0;
        markedAt = -1;
        this.target = target;
        this.maxCharsFromTargetReader = maxCharsFromTargetReader;
    }

    public void close()
        throws IOException
    {
        target.close();
    }

    public void reset()
        throws IOException
    {
        charsRead = markedAt;
        target.reset();
    }

    public void mark(int readAheadLimit)
        throws IOException
    {
        this.readAheadLimit = readAheadLimit - charsRead;
        markedAt = charsRead;
        target.mark(readAheadLimit);
    }

    public int read()
        throws IOException
    {
        if(charsRead >= maxCharsFromTargetReader)
            return -1;
        if(markedAt >= 0 && charsRead - markedAt >= readAheadLimit)
        {
            return -1;
        } else
        {
            charsRead++;
            return target.read();
        }
    }

    public int read(char cbuf[], int off, int len)
        throws IOException
    {
        for(int i = 0; i < len; i++)
        {
            int c = read();
            if(c == -1)
                return i != 0 ? i : -1;
            cbuf[off + i] = (char)c;
        }

        return len;
    }

    private static final int INVALID = -1;
    private final Reader target;
    private int charsRead;
    private int markedAt;
    private int readAheadLimit;
    private final int maxCharsFromTargetReader;
}
