// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomAccessFileInputStream.java

package org.jf.util;

import java.io.*;

public class RandomAccessFileInputStream extends InputStream
{

    public RandomAccessFileInputStream(RandomAccessFile raf, int filePosition)
    {
        this.filePosition = filePosition;
        this.raf = raf;
    }

    public int read()
        throws IOException
    {
        raf.seek(filePosition);
        filePosition++;
        return raf.read();
    }

    public int read(byte bytes[])
        throws IOException
    {
        raf.seek(filePosition);
        int bytesRead = raf.read(bytes);
        filePosition += bytesRead;
        return bytesRead;
    }

    public int read(byte bytes[], int offset, int length)
        throws IOException
    {
        raf.seek(filePosition);
        int bytesRead = raf.read(bytes, offset, length);
        filePosition += bytesRead;
        return bytesRead;
    }

    public long skip(long l)
        throws IOException
    {
        int skipBytes = Math.min((int)l, available());
        filePosition += skipBytes;
        return (long)skipBytes;
    }

    public int available()
        throws IOException
    {
        return (int)raf.length() - filePosition;
    }

    public boolean markSupported()
    {
        return false;
    }

    private int filePosition;
    private final RandomAccessFile raf;
}
