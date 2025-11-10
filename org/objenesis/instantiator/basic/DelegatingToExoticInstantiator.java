// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DelegatingToExoticInstantiator.java

package org.objenesis.instantiator.basic;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public abstract class DelegatingToExoticInstantiator
    implements ObjectInstantiator
{

    protected DelegatingToExoticInstantiator(String className, Class type)
    {
        Class clazz = instantiatorClass(className);
        Constructor constructor = instantiatorConstructor(className, clazz);
        wrapped = instantiator(className, type, constructor);
    }

    private ObjectInstantiator instantiator(String className, Class type, Constructor constructor)
    {
        try
        {
            return (ObjectInstantiator)constructor.newInstance(new Object[] {
                type
            });
        }
        catch(ReflectiveOperationException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Failed to call constructor of ").append(className).toString(), e);
        }
    }

    private Class instantiatorClass(String className)
    {
        try
        {
            Class clazz = Class.forName(className);
            return clazz;
        }
        catch(ClassNotFoundException e)
        {
            throw new ObjenesisException((new StringBuilder()).append(getClass().getSimpleName()).append(" now requires objenesis-exotic to be in the classpath").toString(), e);
        }
    }

    private Constructor instantiatorConstructor(String className, Class clazz)
    {
        try
        {
            return clazz.getConstructor(new Class[] {
                java/lang/Class
            });
        }
        catch(NoSuchMethodException e)
        {
            throw new ObjenesisException((new StringBuilder()).append("Try to find constructor taking a Class<T> in parameter on ").append(className).append(" but can't find it").toString(), e);
        }
    }

    public Object newInstance()
    {
        return wrapped.newInstance();
    }

    private final ObjectInstantiator wrapped;
}
