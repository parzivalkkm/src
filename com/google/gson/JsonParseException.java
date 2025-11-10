// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JsonParseException.java

package com.google.gson;


public class JsonParseException extends RuntimeException
{

    public JsonParseException(String msg)
    {
        super(msg);
    }

    public JsonParseException(String msg, Throwable cause)
    {
        super(msg, cause);
    }

    public JsonParseException(Throwable cause)
    {
        super(cause);
    }

    static final long serialVersionUID = 0xc74904bdb8787122L;
}
