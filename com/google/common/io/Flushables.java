// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Flushables.java

package com.google.common.io;

import java.io.Flushable;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class Flushables
{

    private Flushables()
    {
    }

    public static void flush(Flushable flushable, boolean swallowIOException)
        throws IOException
    {
        try
        {
            flushable.flush();
        }
        catch(IOException e)
        {
            if(swallowIOException)
                logger.log(Level.WARNING, "IOException thrown while flushing Flushable.", e);
            else
                throw e;
        }
    }

    public static void flushQuietly(Flushable flushable)
    {
        try
        {
            flush(flushable, true);
        }
        catch(IOException e)
        {
            logger.log(Level.SEVERE, "IOException should not have been thrown.", e);
        }
    }

    private static final Logger logger = Logger.getLogger(com/google/common/io/Flushables.getName());

}
