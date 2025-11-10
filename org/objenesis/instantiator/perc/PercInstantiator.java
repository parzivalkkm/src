// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PercInstantiator.java

package org.objenesis.instantiator.perc;

import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class PercInstantiator
    implements ObjectInstantiator
{

    public PercInstantiator(Class type)
    {
        typeArgs = (new Object[] {
            null, Boolean.FALSE
        });
        typeArgs[0] = type;
        try
        {
            newInstanceMethod = java/io/ObjectInputStream.getDeclaredMethod("newInstance", new Class[] {
                java/lang/Class, Boolean.TYPE
            });
            newInstanceMethod.setAccessible(true);
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
        return;
    }

    public Object newInstance()
    {
        try
        {
            return newInstanceMethod.invoke(null, typeArgs);
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private final Method newInstanceMethod;
    private final Object typeArgs[];
}
