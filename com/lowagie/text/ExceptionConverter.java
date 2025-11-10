// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.io.PrintStream;
import java.io.PrintWriter;

public class ExceptionConverter extends RuntimeException
{

    public ExceptionConverter(Exception exception)
    {
        ex = exception;
        prefix = (exception instanceof RuntimeException) ? "" : "ExceptionConverter: ";
    }

    public Exception getException()
    {
        return ex;
    }

    public String getMessage()
    {
        return ex.getMessage();
    }

    public String getLocalizedMessage()
    {
        return ex.getLocalizedMessage();
    }

    public String toString()
    {
        return prefix + ex;
    }

    public void printStackTrace()
    {
        printStackTrace(System.err);
    }

    public void printStackTrace(PrintStream printstream)
    {
        synchronized(printstream)
        {
            printstream.print(prefix);
            ex.printStackTrace(printstream);
        }
    }

    public void printStackTrace(PrintWriter printwriter)
    {
        synchronized(printwriter)
        {
            printwriter.print(prefix);
            ex.printStackTrace(printwriter);
        }
    }

    public Throwable fillInStackTrace()
    {
        return this;
    }

    private static final long serialVersionUID = 0x782614f206d87cb7L;
    private Exception ex;
    private String prefix;
}
