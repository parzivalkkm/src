// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SunReflectionFactorySerializationInstantiator.java

package org.objenesis.instantiator.sun;

import java.io.NotSerializableException;
import java.lang.reflect.Constructor;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.SerializationInstantiatorHelper;

// Referenced classes of package org.objenesis.instantiator.sun:
//            SunReflectionFactoryHelper

public class SunReflectionFactorySerializationInstantiator
    implements ObjectInstantiator
{

    public SunReflectionFactorySerializationInstantiator(Class type)
    {
        Class nonSerializableAncestor = SerializationInstantiatorHelper.getNonSerializableSuperClass(type);
        Constructor nonSerializableAncestorConstructor;
        try
        {
            nonSerializableAncestorConstructor = nonSerializableAncestor.getDeclaredConstructor((Class[])null);
        }
        catch(NoSuchMethodException e)
        {
            throw new ObjenesisException(new NotSerializableException((new StringBuilder()).append(type).append(" has no suitable superclass constructor").toString()));
        }
        mungedConstructor = SunReflectionFactoryHelper.newConstructorForSerialization(type, nonSerializableAncestorConstructor);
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

    private final Constructor mungedConstructor;
}
