// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Closeables.java

package com.google.common.io;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class Closeables
{

    private Closeables()
    {
    }

    public static void close(Closeable closeable, boolean swallowIOException)
        throws IOException
    {
        if(closeable == null)
            return;
        try
        {
            closeable.close();
        }
        catch(IOException e)
        {
            if(swallowIOException)
                logger.log(Level.WARNING, "IOException thrown while closing Closeable.", e);
            else
                throw e;
        }
    }

    public static void closeQuietly(InputStream inputStream)
    {
        try
        {
            close(inputStream, true);
        }
        catch(IOException impossible)
        {
            throw new AssertionError(impossible);
        }
    }

    public static void closeQuietly(Reader reader)
    {
        try
        {
            close(reader, true);
        }
        catch(IOException impossible)
        {
            throw new AssertionError(impossible);
        }
    }

    static final Logger logger = Logger.getLogger(com/google/common/io/Closeables.getName());

}
