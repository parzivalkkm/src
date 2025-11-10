// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeAllocator.java

package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.*;

public abstract class UnsafeAllocator
{

    public UnsafeAllocator()
    {
    }

    public abstract Object newInstance(Class class1)
        throws Exception;

    public static UnsafeAllocator create()
    {
        try
        {
            Class unsafeClass = Class.forName("sun.misc.Unsafe");
            Field f = unsafeClass.getDeclaredField("theUnsafe");
            f.setAccessible(true);
            final Object unsafe = f.get(null);
            final Method allocateInstance = unsafeClass.getMethod("allocateInstance", new Class[] {
                java/lang/Class
            });
            return new UnsafeAllocator() {

                public Object newInstance(Class c)
                    throws Exception
                {
                    assertInstantiable(c);
                    return allocateInstance.invoke(unsafe, new Object[] {
                        c
                    });
                }

                final Method val$allocateInstance;
                final Object val$unsafe;

            
            {
                allocateInstance = method;
                unsafe = obj;
                super();
            }
            }
;
        }
        catch(Exception exception) { }
        try
        {
            Method getConstructorId = java/io/ObjectStreamClass.getDeclaredMethod("getConstructorId", new Class[] {
                java/lang/Class
            });
            getConstructorId.setAccessible(true);
            final int constructorId = ((Integer)getConstructorId.invoke(null, new Object[] {
                java/lang/Object
            })).intValue();
            final Method newInstance = java/io/ObjectStreamClass.getDeclaredMethod("newInstance", new Class[] {
                java/lang/Class, Integer.TYPE
            });
            newInstance.setAccessible(true);
            return new UnsafeAllocator() {

                public Object newInstance(Class c)
                    throws Exception
                {
                    assertInstantiable(c);
                    return newInstance.invoke(null, new Object[] {
                        c, Integer.valueOf(constructorId)
                    });
                }

                final Method val$newInstance;
                final int val$constructorId;

            
            {
                newInstance = method;
                constructorId = i;
                super();
            }
            }
;
        }
        catch(Exception exception1) { }
        try
        {
            final Method newInstance = java/io/ObjectInputStream.getDeclaredMethod("newInstance", new Class[] {
                java/lang/Class, java/lang/Class
            });
            newInstance.setAccessible(true);
            return new UnsafeAllocator() {

                public Object newInstance(Class c)
                    throws Exception
                {
                    assertInstantiable(c);
                    return newInstance.invoke(null, new Object[] {
                        c, java/lang/Object
                    });
                }

                final Method val$newInstance;

            
            {
                newInstance = method;
                super();
            }
            }
;
        }
        catch(Exception exception2)
        {
            return new UnsafeAllocator() {

                public Object newInstance(Class c)
                {
                    throw new UnsupportedOperationException((new StringBuilder()).append("Cannot allocate ").append(c).toString());
                }

            }
;
        }
    }

    static void assertInstantiable(Class c)
    {
        int modifiers = c.getModifiers();
        if(Modifier.isInterface(modifiers))
            throw new UnsupportedOperationException((new StringBuilder()).append("Interface can't be instantiated! Interface name: ").append(c.getName()).toString());
        if(Modifier.isAbstract(modifiers))
            throw new UnsupportedOperationException((new StringBuilder()).append("Abstract class can't be instantiated! Class name: ").append(c.getName()).toString());
        else
            return;
    }
}
