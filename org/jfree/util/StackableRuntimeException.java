// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StackableRuntimeException.java

package org.jfree.util;

import java.io.PrintStream;
import java.io.PrintWriter;

public class StackableRuntimeException extends RuntimeException
{

    public StackableRuntimeException()
    {
    }

    public StackableRuntimeException(String message, Exception ex)
    {
        super(message);
        parent = ex;
    }

    public StackableRuntimeException(String message)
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

    private Exception parent;
}
