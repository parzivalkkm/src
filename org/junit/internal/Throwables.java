// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Throwables.java

package org.junit.internal;


public final class Throwables
{

    private Throwables()
    {
    }

    public static Exception rethrowAsException(Throwable e)
        throws Exception
    {
        rethrow(e);
        return null;
    }

    private static void rethrow(Throwable e)
        throws Throwable
    {
        throw e;
    }
}
