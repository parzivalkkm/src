// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RolloverFailure.java

package ch.qos.logback.core.rolling;

import ch.qos.logback.core.LogbackException;

public class RolloverFailure extends LogbackException
{

    public RolloverFailure(String msg)
    {
        super(msg);
    }

    public RolloverFailure(String message, Throwable cause)
    {
        super(message, cause);
    }

    private static final long serialVersionUID = 0xc2d54b6c864076deL;
}
