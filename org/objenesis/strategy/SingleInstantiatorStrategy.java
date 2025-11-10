// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleInstantiatorStrategy.java

package org.objenesis.strategy;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

// Referenced classes of package org.objenesis.strategy:
//            InstantiatorStrategy

public class SingleInstantiatorStrategy
    implements InstantiatorStrategy
{

    public SingleInstantiatorStrategy(Class instantiator)
    {
        try
        {
            constructor = instantiator.getConstructor(new Class[] {
                java/lang/Class
            });
        }
        catch(NoSuchMethodException e)
        {
            throw new ObjenesisException(e);
        }
    }

    public ObjectInstantiator newInstantiatorOf(Class type)
    {
        try
        {
            return (ObjectInstantiator)constructor.newInstance(new Object[] {
                type
            });
        }
        catch(ReflectiveOperationException e)
        {
            throw new ObjenesisException(e);
        }
    }

    private final Constructor constructor;
}
