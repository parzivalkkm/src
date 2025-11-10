// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TxwException.java

package com.sun.xml.txw2;


public class TxwException extends RuntimeException
{

    public TxwException(String message)
    {
        super(message);
    }

    public TxwException(Throwable cause)
    {
        super(cause);
    }

    public TxwException(String message, Throwable cause)
    {
        super(message, cause);
    }

    private static final long serialVersionUID = 1L;
}
