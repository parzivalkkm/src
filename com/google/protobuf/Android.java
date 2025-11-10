// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Android.java

package com.google.protobuf;


final class Android
{

    private Android()
    {
    }

    static boolean isOnAndroidDevice()
    {
        return ASSUME_ANDROID || MEMORY_CLASS != null && !IS_ROBOLECTRIC;
    }

    static Class getMemoryClass()
    {
        return MEMORY_CLASS;
    }

    private static Class getClassForName(String name)
    {
        try
        {
            return Class.forName(name);
        }
        catch(Throwable e)
        {
            return null;
        }
    }

    private static boolean ASSUME_ANDROID;
    private static final Class MEMORY_CLASS = getClassForName("libcore.io.Memory");
    private static final boolean IS_ROBOLECTRIC;

    static 
    {
        IS_ROBOLECTRIC = !ASSUME_ANDROID && getClassForName("org.robolectric.Robolectric") != null;
    }
}
