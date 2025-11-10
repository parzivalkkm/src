// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsupportedSourceSinkFormatException.java

package soot.jimple.infoflow.android.source;


public class UnsupportedSourceSinkFormatException extends RuntimeException
{

    public UnsupportedSourceSinkFormatException()
    {
    }

    public UnsupportedSourceSinkFormatException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
    {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public UnsupportedSourceSinkFormatException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public UnsupportedSourceSinkFormatException(String message)
    {
        super(message);
    }

    public UnsupportedSourceSinkFormatException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0x8ab3c62e7358890eL;
}
