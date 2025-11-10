// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParseException.java

package org.jfree.xml;

import java.io.PrintStream;
import java.io.PrintWriter;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

public class ParseException extends SAXException
{

    public ParseException(String message)
    {
        super(message);
        fillLocation(null);
    }

    public ParseException(Exception e)
    {
        super(e);
        fillLocation(null);
    }

    public ParseException(String s, Exception e)
    {
        super(s, e);
        fillLocation(null);
    }

    public ParseException(String message, Locator locator)
    {
        super(message);
        fillLocation(locator);
    }

    public ParseException(Exception e, Locator locator)
    {
        super(e);
        fillLocation(locator);
    }

    public ParseException(String s, Exception e, Locator locator)
    {
        super(s, e);
        fillLocation(locator);
    }

    public String getMessage()
    {
        StringBuffer message = new StringBuffer(String.valueOf(super.getMessage()));
        message.append(" [Location: Line=");
        message.append(line);
        message.append(" Column=");
        message.append(column);
        message.append("] ");
        return message.toString();
    }

    protected void fillLocation(Locator locator)
    {
        if(locator == null)
        {
            line = -1;
            column = -1;
        } else
        {
            line = locator.getLineNumber();
            column = locator.getColumnNumber();
        }
    }

    public int getLine()
    {
        return line;
    }

    public int getColumn()
    {
        return column;
    }

    public void printStackTrace(PrintStream stream)
    {
        super.printStackTrace(stream);
        if(getException() != null)
        {
            stream.println("ParentException: ");
            getException().printStackTrace(stream);
        }
    }

    public String toString()
    {
        return getClass().getName() + ": " + getMessage();
    }

    public void printStackTrace(PrintWriter writer)
    {
        super.printStackTrace(writer);
        if(getException() != null)
        {
            writer.println("ParentException: ");
            getException().printStackTrace(writer);
        }
    }

    private int line;
    private int column;
}
