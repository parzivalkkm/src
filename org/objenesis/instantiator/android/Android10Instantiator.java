// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Android10Instantiator.java

package org.objenesis.instantiator.android;

import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class Android10Instantiator
    implements ObjectInstantiator
{

    public Android10Instantiator(Class type)
    {
        this.type = type;
    }

    public Object newInstance()
    {
        try
        {
            return type.cast(newStaticMethod.invoke(null, new Object[] {
                type, java/lang/Object
            }));
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private static Method getNewStaticMethod()
    {
        try
        {
            Method newStaticMethod = java/io/ObjectInputStream.getDeclaredMethod("newInstance", new Class[] {
                java/lang/Class, java/lang/Class
            });
            newStaticMethod.setAccessible(true);
            return newStaticMethod;
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private final Class type;
    private final Method newStaticMethod = getNewStaticMethod();
}
