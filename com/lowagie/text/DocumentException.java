// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import java.io.PrintStream;
import java.io.PrintWriter;

public class DocumentException extends Exception
{

    public DocumentException(Exception exception)
    {
        ex = exception;
    }

    public DocumentException()
    {
    }

    public DocumentException(String s)
    {
        super(s);
    }

    public String getMessage()
    {
        if(ex == null)
            return super.getMessage();
        else
            return ex.getMessage();
    }

    public String getLocalizedMessage()
    {
        if(ex == null)
            return super.getLocalizedMessage();
        else
            return ex.getLocalizedMessage();
    }

    public String toString()
    {
        if(ex == null)
            return super.toString();
        else
            return split(getClass().getName()) + ": " + ex;
    }

    public void printStackTrace()
    {
        printStackTrace(System.err);
    }

    public void printStackTrace(PrintStream printstream)
    {
        if(ex == null)
            super.printStackTrace(printstream);
        else
            synchronized(printstream)
            {
                printstream.print(split(getClass().getName()) + ": ");
                ex.printStackTrace(printstream);
            }
    }

    public void printStackTrace(PrintWriter printwriter)
    {
        if(ex == null)
            super.printStackTrace(printwriter);
        else
            synchronized(printwriter)
            {
                printwriter.print(split(getClass().getName()) + ": ");
                ex.printStackTrace(printwriter);
            }
    }

    private static String split(String s)
    {
        int i = s.lastIndexOf('.');
        if(i < 0)
            return s;
        else
            return s.substring(i + 1);
    }

    private static final long serialVersionUID = 0xe1978984feafb45dL;
    private Exception ex;
}
