// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeConstraintException.java

package javax.xml.bind;

import java.io.PrintStream;

public class TypeConstraintException extends RuntimeException
{

    public TypeConstraintException(String message)
    {
        this(message, null, null);
    }

    public TypeConstraintException(String message, String errorCode)
    {
        this(message, errorCode, null);
    }

    public TypeConstraintException(Throwable exception)
    {
        this(null, null, exception);
    }

    public TypeConstraintException(String message, Throwable exception)
    {
        this(message, null, exception);
    }

    public TypeConstraintException(String message, String errorCode, Throwable exception)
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
        if(linkedException != null)
        {
            linkedException.printStackTrace(s);
            s.println("--------------- linked to ------------------");
        }
        super.printStackTrace(s);
    }

    public void printStackTrace()
    {
        printStackTrace(System.err);
    }

    private String errorCode;
    private volatile Throwable linkedException;
    static final long serialVersionUID = 0xd589686288371f18L;
}
