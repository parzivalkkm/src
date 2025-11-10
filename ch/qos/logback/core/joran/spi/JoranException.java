// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JoranException.java

package ch.qos.logback.core.joran.spi;


public class JoranException extends Exception
{

    public JoranException(String msg)
    {
        super(msg);
    }

    public JoranException(String msg, Throwable cause)
    {
        super(msg, cause);
    }

    private static final long serialVersionUID = 0xf705ed1f0087385L;
}
