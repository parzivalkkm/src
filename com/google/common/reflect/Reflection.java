// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Reflection.java

package com.google.common.reflect;

import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

public final class Reflection
{

    public static String getPackageName(Class clazz)
    {
        return getPackageName(clazz.getName());
    }

    public static String getPackageName(String classFullName)
    {
        int lastDot = classFullName.lastIndexOf('.');
        return lastDot >= 0 ? classFullName.substring(0, lastDot) : "";
    }

    public static transient void initialize(Class classes[])
    {
        Class aclass[] = classes;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class clazz = aclass[j];
            try
            {
                Class.forName(clazz.getName(), true, clazz.getClassLoader());
            }
            catch(ClassNotFoundException e)
            {
                throw new AssertionError(e);
            }
        }

    }

    public static Object newProxy(Class interfaceType, InvocationHandler handler)
    {
        Preconditions.checkNotNull(handler);
        Preconditions.checkArgument(interfaceType.isInterface(), "%s is not an interface", interfaceType);
        Object object = Proxy.newProxyInstance(interfaceType.getClassLoader(), new Class[] {
            interfaceType
        }, handler);
        return interfaceType.cast(object);
    }

    private Reflection()
    {
    }
}
