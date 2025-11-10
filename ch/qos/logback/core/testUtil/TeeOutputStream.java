// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TeeOutputStream.java

package ch.qos.logback.core.testUtil;

import java.io.*;

public class TeeOutputStream extends OutputStream
{

    public TeeOutputStream(PrintStream targetPS)
    {
        this.targetPS = targetPS;
    }

    public void write(int b)
        throws IOException
    {
        baos.write(b);
        if(targetPS != null)
            targetPS.write(b);
    }

    public String toString()
    {
        return baos.toString();
    }

    public byte[] toByteArray()
    {
        return baos.toByteArray();
    }

    final PrintStream targetPS;
    public final ByteArrayOutputStream baos = new ByteArrayOutputStream();
}
