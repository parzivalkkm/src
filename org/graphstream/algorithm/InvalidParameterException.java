// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvalidParameterException.java

package org.graphstream.algorithm;


public class InvalidParameterException extends Exception
{

    public InvalidParameterException()
    {
    }

    public transient InvalidParameterException(String msg, Object args[])
    {
        super(String.format(msg, args));
    }

    private static final long serialVersionUID = 0x6343f0cab7f43313L;
}
