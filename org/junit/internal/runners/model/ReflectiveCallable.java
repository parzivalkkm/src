// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReflectiveCallable.java

package org.junit.internal.runners.model;

import java.lang.reflect.InvocationTargetException;

public abstract class ReflectiveCallable
{

    public ReflectiveCallable()
    {
    }

    public Object run()
        throws Throwable
    {
        try
        {
            return runReflectiveCall();
        }
        catch(InvocationTargetException e)
        {
            throw e.getTargetException();
        }
    }

    protected abstract Object runReflectiveCall()
        throws Throwable;
}
