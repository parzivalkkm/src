// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidPlatformException.java

package soot;


public class AndroidPlatformException extends RuntimeException
{

    public AndroidPlatformException()
    {
    }

    public AndroidPlatformException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
    {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public AndroidPlatformException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public AndroidPlatformException(String message)
    {
        super(message);
    }

    public AndroidPlatformException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0x4d793c522845190bL;
}
