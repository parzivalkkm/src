// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Platform.java

package com.google.common.util.concurrent;


final class Platform
{

    static boolean isInstanceOfThrowableClass(Throwable t, Class expectedClass)
    {
        return expectedClass.isInstance(t);
    }

    private Platform()
    {
    }
}
