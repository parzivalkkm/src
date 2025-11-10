// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AssertionFailedError.java

package junit.framework;


public class AssertionFailedError extends AssertionError
{

    public AssertionFailedError()
    {
    }

    public AssertionFailedError(String message)
    {
        super(defaultString(message));
    }

    private static String defaultString(String message)
    {
        return message != null ? message : "";
    }

    private static final long serialVersionUID = 1L;
}
