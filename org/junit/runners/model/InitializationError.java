// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitializationError.java

package org.junit.runners.model;

import java.util.Arrays;
import java.util.List;

public class InitializationError extends Exception
{

    public InitializationError(List errors)
    {
        fErrors = errors;
    }

    public InitializationError(Throwable error)
    {
        this(Arrays.asList(new Throwable[] {
            error
        }));
    }

    public InitializationError(String string)
    {
        this(((Throwable) (new Exception(string))));
    }

    public List getCauses()
    {
        return fErrors;
    }

    private static final long serialVersionUID = 1L;
    private final List fErrors;
}
