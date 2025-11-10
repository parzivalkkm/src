// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MissingParameterException.java

package org.graphstream.algorithm;


public class MissingParameterException extends Exception
{

    public MissingParameterException()
    {
    }

    public transient MissingParameterException(String msg, Object args[])
    {
        super(String.format(msg, args));
    }

    private static final long serialVersionUID = 0xd0ba85a662f6d60aL;
}
