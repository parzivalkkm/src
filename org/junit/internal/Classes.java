// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Classes.java

package org.junit.internal;


public class Classes
{

    public Classes()
    {
    }

    public static Class getClass(String className)
        throws ClassNotFoundException
    {
        return Class.forName(className, true, Thread.currentThread().getContextClassLoader());
    }
}
