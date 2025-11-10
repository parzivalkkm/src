// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeUtils.java

package org.objenesis.instantiator.util;

import java.lang.reflect.Field;
import org.objenesis.ObjenesisException;
import sun.misc.Unsafe;

public final class UnsafeUtils
{

    private UnsafeUtils()
    {
    }

    public static Unsafe getUnsafe()
    {
        return unsafe;
    }

    private static final Unsafe unsafe;

    static 
    {
        Field f;
        try
        {
            f = sun/misc/Unsafe.getDeclaredField("theUnsafe");
        }
        catch(NoSuchFieldException e)
        {
            throw new ObjenesisException(e);
        }
        f.setAccessible(true);
        try
        {
            unsafe = (Unsafe)f.get(null);
        }
        catch(IllegalAccessException e)
        {
            throw new ObjenesisException(e);
        }
    }
}
