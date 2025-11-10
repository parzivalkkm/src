// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ScanException.java

package ch.qos.logback.core.spi;


public class ScanException extends Exception
{

    public ScanException(String msg)
    {
        super(msg);
    }

    public ScanException(String msg, Throwable rootCause)
    {
        super(msg);
        cause = rootCause;
    }

    public Throwable getCause()
    {
        return cause;
    }

    private static final long serialVersionUID = 0xd488c1d661c8aff6L;
    Throwable cause;
}
