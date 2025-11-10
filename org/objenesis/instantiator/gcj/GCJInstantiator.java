// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GCJInstantiator.java

package org.objenesis.instantiator.gcj;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;

// Referenced classes of package org.objenesis.instantiator.gcj:
//            GCJInstantiatorBase

public class GCJInstantiator extends GCJInstantiatorBase
{

    public GCJInstantiator(Class type)
    {
        super(type);
    }

    public Object newInstance()
    {
        try
        {
            return type.cast(newObjectMethod.invoke(dummyStream, new Object[] {
                type, java/lang/Object
            }));
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }
}
