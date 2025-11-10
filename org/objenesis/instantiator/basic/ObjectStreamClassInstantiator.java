// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectStreamClassInstantiator.java

package org.objenesis.instantiator.basic;

import java.io.ObjectStreamClass;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class ObjectStreamClassInstantiator
    implements ObjectInstantiator
{

    private static void initialize()
    {
        if(newInstanceMethod != null)
            break MISSING_BLOCK_LABEL_40;
        try
        {
            newInstanceMethod = java/io/ObjectStreamClass.getDeclaredMethod("newInstance", new Class[0]);
            newInstanceMethod.setAccessible(true);
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    public ObjectStreamClassInstantiator(Class type)
    {
        initialize();
        objStreamClass = ObjectStreamClass.lookup(type);
    }

    public Object newInstance()
    {
        try
        {
            return newInstanceMethod.invoke(objStreamClass, new Object[0]);
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private static Method newInstanceMethod;
    private final ObjectStreamClass objStreamClass;
}
