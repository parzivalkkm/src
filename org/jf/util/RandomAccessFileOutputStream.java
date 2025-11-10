// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RandomAccessFileOutputStream.java

package org.jf.util;

import java.io.*;

public class RandomAccessFileOutputStream extends OutputStream
{

    public RandomAccessFileOutputStream(RandomAccessFile raf, int startFilePosition)
    {
        filePosition = startFilePosition;
        this.raf = raf;
    }

    public void write(int b)
        throws IOException
    {
        raf.seek(filePosition);
        filePosition++;
        raf.write(b);
    }

    public void write(byte b[])
        throws IOException
    {
        raf.seek(filePosition);
        filePosition += b.length;
        raf.write(b);
    }

    public void write(byte b[], int off, int len)
        throws IOException
    {
        raf.seek(filePosition);
        filePosition += len;
        raf.write(b, off, len);
    }

    private int filePosition;
    private final RandomAccessFile raf;
}
