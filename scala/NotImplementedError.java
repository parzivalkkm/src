// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NotImplementedError.scala

package scala;


public final class NotImplementedError extends Error
{

    public NotImplementedError(String msg)
    {
        super(msg);
    }

    public NotImplementedError()
    {
        this("an implementation is missing");
    }
}
