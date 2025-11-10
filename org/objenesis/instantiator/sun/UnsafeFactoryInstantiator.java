// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeFactoryInstantiator.java

package org.objenesis.instantiator.sun;

import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.util.UnsafeUtils;
import sun.misc.Unsafe;

public class UnsafeFactoryInstantiator
    implements ObjectInstantiator
{

    public UnsafeFactoryInstantiator(Class type)
    {
        this.type = type;
    }

    public Object newInstance()
    {
        try
        {
            return type.cast(unsafe.allocateInstance(type));
        }
        catch(InstantiationException e)
        {
            throw new ObjenesisException(e);
        }
    }

    private final Unsafe unsafe = UnsafeUtils.getUnsafe();
    private final Class type;
}
