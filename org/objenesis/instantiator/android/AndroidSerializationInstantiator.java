// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AndroidSerializationInstantiator.java

package org.objenesis.instantiator.android;

import java.io.ObjectStreamClass;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class AndroidSerializationInstantiator
    implements ObjectInstantiator
{

    public AndroidSerializationInstantiator(Class type)
    {
        Method m;
        this.type = type;
        newInstanceMethod = getNewInstanceMethod();
        try
        {
            m = java/io/ObjectStreamClass.getMethod("lookupAny", new Class[] {
                java/lang/Class
            });
        }
        catch(NoSuchMethodException e)
        {
            throw new ObjenesisException(e);
        }
        try
        {
            objectStreamClass = (ObjectStreamClass)m.invoke(null, new Object[] {
                type
            });
        }
        catch(ReflectiveOperationException e)
        {
            throw new ObjenesisException(e);
        }
        return;
    }

    public Object newInstance()
    {
        try
        {
            return type.cast(newInstanceMethod.invoke(objectStreamClass, new Object[] {
                type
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
                java/lang/Class
            });
            newInstanceMethod.setAccessible(true);
            return newInstanceMethod;
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private final Class type;
    private final ObjectStreamClass objectStreamClass;
    private final Method newInstanceMethod;
}
