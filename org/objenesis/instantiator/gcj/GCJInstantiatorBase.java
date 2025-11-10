// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GCJInstantiatorBase.java

package org.objenesis.instantiator.gcj;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;

public abstract class GCJInstantiatorBase
    implements ObjectInstantiator
{
    private static class DummyStream extends ObjectInputStream
    {

        public DummyStream()
            throws IOException
        {
        }
    }


    private static void initialize()
    {
        if(newObjectMethod != null)
            break MISSING_BLOCK_LABEL_60;
        try
        {
            newObjectMethod = java/io/ObjectInputStream.getDeclaredMethod("newObject", new Class[] {
                java/lang/Class, java/lang/Class
            });
            newObjectMethod.setAccessible(true);
            dummyStream = new DummyStream();
        }
        catch(Exception e)
        {
            throw new ObjenesisException(e);
        }
    }

    public GCJInstantiatorBase(Class type)
    {
        this.type = type;
        initialize();
    }

    public abstract Object newInstance();

    static Method newObjectMethod = null;
    static ObjectInputStream dummyStream;
    protected final Class type;

}
