// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjenesisHelper.java

package org.objenesis;

import java.io.Serializable;
import org.objenesis.instantiator.ObjectInstantiator;

// Referenced classes of package org.objenesis:
//            ObjenesisStd, ObjenesisSerializer, Objenesis

public final class ObjenesisHelper
{

    private ObjenesisHelper()
    {
    }

    public static Object newInstance(Class clazz)
    {
        return OBJENESIS_STD.newInstance(clazz);
    }

    public static Serializable newSerializableInstance(Class clazz)
    {
        return (Serializable)OBJENESIS_SERIALIZER.newInstance(clazz);
    }

    public static ObjectInstantiator getInstantiatorOf(Class clazz)
    {
        return OBJENESIS_STD.getInstantiatorOf(clazz);
    }

    public static ObjectInstantiator getSerializableObjectInstantiatorOf(Class clazz)
    {
        return OBJENESIS_SERIALIZER.getInstantiatorOf(clazz);
    }

    private static final Objenesis OBJENESIS_STD = new ObjenesisStd();
    private static final Objenesis OBJENESIS_SERIALIZER = new ObjenesisSerializer();

}
