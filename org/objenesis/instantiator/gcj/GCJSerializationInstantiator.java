// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GCJSerializationInstantiator.java

package org.objenesis.instantiator.gcj;

import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.SerializationInstantiatorHelper;

// Referenced classes of package org.objenesis.instantiator.gcj:
//            GCJInstantiatorBase

public class GCJSerializationInstantiator extends GCJInstantiatorBase
{

    public GCJSerializationInstantiator(Class type)
    {
        super(type);
        superType = SerializationInstantiatorHelper.getNonSerializableSuperClass(type);
    }

    public Object newInstance()
    {
        try
        {
            return type.cast(newObjectMethod.invoke(dummyStream, new Object[] {
                type, superType
            }));
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    private final Class superType;
}
