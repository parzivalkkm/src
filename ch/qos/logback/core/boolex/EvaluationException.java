// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EvaluationException.java

package ch.qos.logback.core.boolex;


public class EvaluationException extends Exception
{

    public EvaluationException(String msg)
    {
        super(msg);
    }

    public EvaluationException(String msg, Throwable cause)
    {
        super(msg, cause);
    }

    public EvaluationException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 1L;
}
