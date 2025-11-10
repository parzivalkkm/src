// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChunkedOutputStream.java

package org.apache.commons.io.output;

import java.io.*;

public class ChunkedOutputStream extends FilterOutputStream
{

    public ChunkedOutputStream(OutputStream stream, int chunkSize)
    {
        super(stream);
        if(chunkSize <= 0)
        {
            throw new IllegalArgumentException();
        } else
        {
            this.chunkSize = chunkSize;
            return;
        }
    }

    public ChunkedOutputStream(OutputStream stream)
    {
        this(stream, 4096);
    }

    public void write(byte data[], int srcOffset, int length)
        throws IOException
    {
        int bytes = length;
        int chunk;
        for(int dstOffset = srcOffset; bytes > 0; dstOffset += chunk)
        {
            chunk = Math.min(bytes, chunkSize);
            out.write(data, dstOffset, chunk);
            bytes -= chunk;
        }

    }

    private static final int DEFAULT_CHUNK_SIZE = 4096;
    private final int chunkSize;
}
