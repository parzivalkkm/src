// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.io.IOException;
import java.io.OutputStream;

public class OutputStreamCounter extends OutputStream
{

    public OutputStreamCounter(OutputStream outputstream)
    {
        counter = 0;
        out = outputstream;
    }

    public void close()
        throws IOException
    {
        out.close();
    }

    public void flush()
        throws IOException
    {
        out.flush();
    }

    public void write(byte abyte0[])
        throws IOException
    {
        counter += abyte0.length;
        out.write(abyte0);
    }

    public void write(int i)
        throws IOException
    {
        counter++;
        out.write(i);
    }

    public void write(byte abyte0[], int i, int j)
        throws IOException
    {
        counter += j;
        out.write(abyte0, i, j);
    }

    public int getCounter()
    {
        return counter;
    }

    public void resetCounter()
    {
        counter = 0;
    }

    protected OutputStream out;
    protected int counter;
}
