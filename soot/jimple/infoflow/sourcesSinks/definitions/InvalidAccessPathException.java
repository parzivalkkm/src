// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvalidAccessPathException.java

package soot.jimple.infoflow.sourcesSinks.definitions;


public class InvalidAccessPathException extends RuntimeException
{

    public InvalidAccessPathException()
    {
    }

    public InvalidAccessPathException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
    {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public InvalidAccessPathException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public InvalidAccessPathException(String message)
    {
        super(message);
    }

    public InvalidAccessPathException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0xbaa7d6618e2fc4d0L;
}
