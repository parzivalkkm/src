// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DataBindingException.java

package javax.xml.bind;


public class DataBindingException extends RuntimeException
{

    public DataBindingException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public DataBindingException(Throwable cause)
    {
        super(cause);
    }
}
