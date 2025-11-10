// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SunReflectionFactoryHelper.java

package org.objenesis.instantiator.sun;

import java.lang.reflect.*;
import org.objenesis.ObjenesisException;

class SunReflectionFactoryHelper
{

    SunReflectionFactoryHelper()
    {
    }

    public static Constructor newConstructorForSerialization(Class type, Constructor constructor)
    {
        Object reflectionFactory;
        Method newConstructorForSerializationMethod;
        Class reflectionFactoryClass = getReflectionFactoryClass();
        reflectionFactory = createReflectionFactory(reflectionFactoryClass);
        newConstructorForSerializationMethod = getNewConstructorForSerializationMethod(reflectionFactoryClass);
        try
        {
            return (Constructor)newConstructorForSerializationMethod.invoke(reflectionFactory, new Object[] {
                type, constructor
            });
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private static Class getReflectionFactoryClass()
    {
        try
        {
            return Class.forName("sun.reflect.ReflectionFactory");
        }
        catch(ClassNotFoundException e)
        {
            throw new ObjenesisException(e);
        }
    }

    private static Object createReflectionFactory(Class reflectionFactoryClass)
    {
        try
        {
            Method method = reflectionFactoryClass.getDeclaredMethod("getReflectionFactory", new Class[0]);
            return method.invoke(null, new Object[0]);
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private static Method getNewConstructorForSerializationMethod(Class reflectionFactoryClass)
    {
        try
        {
            return reflectionFactoryClass.getDeclaredMethod("newConstructorForSerialization", new Class[] {
                java/lang/Class, java/lang/reflect/Constructor
            });
        }
        catch(NoSuchMethodException e)
        {
            throw new ObjenesisException(e);
        }
    }
}
