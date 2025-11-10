// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Android17Instantiator.java

package org.objenesis.instantiator.android;

import java.io.ObjectStreamClass;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class Android17Instantiator
    implements ObjectInstantiator
{

    public Android17Instantiator(Class type)
    {
        this.type = type;
    }

    public Object newInstance()
    {
        try
        {
            return type.cast(newInstanceMethod.invoke(null, new Object[] {
                type, objectConstructorId
            }));
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private static Method getNewInstanceMethod()
    {
        try
        {
            Method newInstanceMethod = java/io/ObjectStreamClass.getDeclaredMethod("newInstance", new Class[] {
                java/lang/Class, Integer.TYPE
            });
            newInstanceMethod.setAccessible(true);
            return newInstanceMethod;
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private static Integer findConstructorIdForJavaLangObjectConstructor()
    {
        try
        {
            Method newInstanceMethod = java/io/ObjectStreamClass.getDeclaredMethod("getConstructorId", new Class[] {
                java/lang/Class
            });
            newInstanceMethod.setAccessible(true);
            return (Integer)newInstanceMethod.invoke(null, new Object[] {
                java/lang/Object
            });
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private final Class type;
    private final Method newInstanceMethod = getNewInstanceMethod();
    private final Integer objectConstructorId = findConstructorIdForJavaLangObjectConstructor();
}
