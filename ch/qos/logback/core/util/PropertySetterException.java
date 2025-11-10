// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertySetterException.java

package ch.qos.logback.core.util;


public class PropertySetterException extends Exception
{

    public PropertySetterException(String msg)
    {
        super(msg);
    }

    public PropertySetterException(Throwable rootCause)
    {
        super(rootCause);
    }

    public PropertySetterException(String message, Throwable cause)
    {
        super(message, cause);
    }

    private static final long serialVersionUID = 0xd98b27739896d633L;
}
