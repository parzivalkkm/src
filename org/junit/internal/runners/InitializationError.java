// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitializationError.java

package org.junit.internal.runners;

import java.util.Arrays;
import java.util.List;

/**
 * @deprecated Class InitializationError is deprecated
 */

public class InitializationError extends Exception
{

    public InitializationError(List errors)
    {
        fErrors = errors;
    }

    public transient InitializationError(Throwable errors[])
    {
        this(Arrays.asList(errors));
    }

    public InitializationError(String string)
    {
        this(new Throwable[] {
            new Exception(string)
        });
    }

    public List getCauses()
    {
        return fErrors;
    }

    private static final long serialVersionUID = 1L;
    private final List fErrors;
}
