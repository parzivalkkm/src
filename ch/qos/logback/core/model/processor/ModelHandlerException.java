// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelHandlerException.java

package ch.qos.logback.core.model.processor;


public class ModelHandlerException extends Exception
{

    public ModelHandlerException()
    {
    }

    public ModelHandlerException(Throwable rootCause)
    {
        super(rootCause);
    }

    private static final long serialVersionUID = 0xa5fc3866c480452cL;
}
