// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassUtils.java

package org.objenesis.instantiator.util;

import org.objenesis.ObjenesisException;

public final class ClassUtils
{

    private ClassUtils()
    {
    }

    public static String classNameToInternalClassName(String className)
    {
        return className.replace('.', '/');
    }

    public static String classNameToResource(String className)
    {
        return (new StringBuilder()).append(classNameToInternalClassName(className)).append(".class").toString();
    }

    public static Class getExistingClass(ClassLoader classLoader, String className)
    {
        try
        {
            return Class.forName(className, true, classLoader);
        }
        catch(ClassNotFoundException e)
        {
            return null;
        }
    }

    public static Object newInstance(Class clazz)
    {
        try
        {
            return clazz.newInstance();
        }
        catch(ReflectiveOperationException e)
        {
            throw new ObjenesisException(e);
        }
    }
}
