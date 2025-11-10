// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcessorException.java

package ch.qos.logback.core.model.processor;


public class ProcessorException extends Exception
{

    public ProcessorException()
    {
    }

    public ProcessorException(Throwable rootCause)
    {
        super(rootCause);
    }

    private static final long serialVersionUID = 0x1f28b441f02e93b0L;
}
