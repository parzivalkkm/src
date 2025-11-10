// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InvalidPathBuilderStateException.java

package soot.jimple.infoflow.methodSummary.postProcessor;


public class InvalidPathBuilderStateException extends RuntimeException
{

    public InvalidPathBuilderStateException()
    {
    }

    public InvalidPathBuilderStateException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace)
    {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public InvalidPathBuilderStateException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public InvalidPathBuilderStateException(String message)
    {
        super(message);
    }

    public InvalidPathBuilderStateException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0xb6dd34f3345abee3L;
}
