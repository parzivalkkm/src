// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorInstantiator.java

package org.objenesis.instantiator.basic;

import java.lang.reflect.Constructor;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public class ConstructorInstantiator
    implements ObjectInstantiator
{

    public ConstructorInstantiator(Class type)
    {
        try
        {
            constructor = type.getDeclaredConstructor((Class[])null);
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    public Object newInstance()
    {
        try
        {
            return constructor.newInstance((Object[])null);
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    protected Constructor constructor;
}
