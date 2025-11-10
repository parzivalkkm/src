// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NonClosableInputStream.java

package ch.qos.logback.core.encoder;

import java.io.*;

public class NonClosableInputStream extends FilterInputStream
{

    NonClosableInputStream(InputStream is)
    {
        super(is);
    }

    public void close()
    {
    }

    public void realClose()
        throws IOException
    {
        super.close();
    }
}
