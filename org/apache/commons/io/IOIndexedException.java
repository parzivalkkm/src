// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IOIndexedException.java

package org.apache.commons.io;

import java.io.IOException;

public class IOIndexedException extends IOException
{

    public IOIndexedException(int index, Throwable cause)
    {
        super(toMessage(index, cause), cause);
        this.index = index;
    }

    protected static String toMessage(int index, Throwable cause)
    {
        String unspecified = "Null";
        String name = cause != null ? cause.getClass().getSimpleName() : "Null";
        String msg = cause != null ? cause.getMessage() : "Null";
        return String.format("%s #%,d: %s", new Object[] {
            name, Integer.valueOf(index), msg
        });
    }

    public int getIndex()
    {
        return index;
    }

    private static final long serialVersionUID = 1L;
    private final int index;
}
