// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.xml.sax;


public class SAXException extends Exception
{

    public SAXException()
    {
        exception = null;
    }

    public SAXException(String s)
    {
        super(s);
        exception = null;
    }

    public SAXException(Exception exception1)
    {
        exception = exception1;
    }

    public SAXException(String s, Exception exception1)
    {
        super(s);
        exception = exception1;
    }

    public String getMessage()
    {
        String s = super.getMessage();
        if(s == null && exception != null)
            return exception.getMessage();
        else
            return s;
    }

    public Exception getException()
    {
        return exception;
    }

    public String toString()
    {
        if(exception != null)
            return exception.toString();
        else
            return super.toString();
    }

    private Exception exception;
    static final long serialVersionUID = 0x818172d57a7fe20L;
}
