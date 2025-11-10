// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SunReflectionFactoryInstantiator.java

package org.objenesis.instantiator.sun;

import java.lang.reflect.Constructor;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

// Referenced classes of package org.objenesis.instantiator.sun:
//            SunReflectionFactoryHelper

public class SunReflectionFactoryInstantiator
    implements ObjectInstantiator
{

    public SunReflectionFactoryInstantiator(Class type)
    {
        Constructor javaLangObjectConstructor = getJavaLangObjectConstructor();
        mungedConstructor = SunReflectionFactoryHelper.newConstructorForSerialization(type, javaLangObjectConstructor);
        mungedConstructor.setAccessible(true);
    }

    public Object newInstance()
    {
        try
        {
            return mungedConstructor.newInstance((Object[])null);
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private static Constructor getJavaLangObjectConstructor()
    {
        try
        {
            return java/lang/Object.getConstructor((Class[])null);
        }
        catch(NoSuchMethodException e)
        {
            throw new ObjenesisException(e);
        }
    }

    private final Constructor mungedConstructor;
}
