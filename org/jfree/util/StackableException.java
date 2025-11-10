// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StackableException.java

package org.jfree.util;

import java.io.PrintStream;
import java.io.PrintWriter;

public abstract class StackableException extends Exception
{

    public StackableException()
    {
    }

    public StackableException(String message, Exception ex)
    {
        super(message);
        parent = ex;
    }

    public StackableException(String message)
    {
        super(message);
    }

    public Exception getParent()
    {
        return parent;
    }

    public void printStackTrace(PrintStream stream)
    {
        super.printStackTrace(stream);
        if(getParent() != null)
        {
            stream.println("ParentException: ");
            getParent().printStackTrace(stream);
        }
    }

    public void printStackTrace(PrintWriter writer)
    {
        super.printStackTrace(writer);
        if(getParent() != null)
        {
            writer.println("ParentException: ");
            getParent().printStackTrace(writer);
        }
    }

    public void printStackTrace()
    {
        synchronized(System.err)
        {
            printStackTrace(System.err);
        }
    }

    private Exception parent;
}
