// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBException.java

package javax.xml.bind;

import java.io.PrintStream;
import java.io.PrintWriter;

public class JAXBException extends Exception
{

    public JAXBException(String message)
    {
        this(message, null, null);
    }

    public JAXBException(String message, String errorCode)
    {
        this(message, errorCode, null);
    }

    public JAXBException(Throwable exception)
    {
        this(null, null, exception);
    }

    public JAXBException(String message, Throwable exception)
    {
        this(message, null, exception);
    }

    public JAXBException(String message, String errorCode, Throwable exception)
    {
        super(message);
        this.errorCode = errorCode;
        linkedException = exception;
    }

    public String getErrorCode()
    {
        return errorCode;
    }

    public Throwable getLinkedException()
    {
        return linkedException;
    }

    public void setLinkedException(Throwable exception)
    {
        linkedException = exception;
    }

    public String toString()
    {
        return linkedException != null ? (new StringBuilder()).append(super.toString()).append("\n - with linked exception:\n[").append(linkedException.toString()).append("]").toString() : super.toString();
    }

    public void printStackTrace(PrintStream s)
    {
        super.printStackTrace(s);
    }

    public void printStackTrace()
    {
        super.printStackTrace();
    }

    public void printStackTrace(PrintWriter s)
    {
        super.printStackTrace(s);
    }

    public Throwable getCause()
    {
        return linkedException;
    }

    private String errorCode;
    private volatile Throwable linkedException;
    static final long serialVersionUID = 0xb1fcd4715dd94775L;
}
