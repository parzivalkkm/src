// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnsafeReflectionAccessor.java

package com.google.gson.internal.reflect;

import com.google.gson.JsonIOException;
import java.lang.reflect.*;

// Referenced classes of package com.google.gson.internal.reflect:
//            ReflectionAccessor

final class UnsafeReflectionAccessor extends ReflectionAccessor
{

    UnsafeReflectionAccessor()
    {
    }

    public void makeAccessible(AccessibleObject ao)
    {
        boolean success = makeAccessibleWithUnsafe(ao);
        if(!success)
            try
            {
                ao.setAccessible(true);
            }
            catch(SecurityException e)
            {
                throw new JsonIOException((new StringBuilder()).append("Gson couldn't modify fields for ").append(ao).append("\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.").toString(), e);
            }
    }

    boolean makeAccessibleWithUnsafe(AccessibleObject ao)
    {
        if(theUnsafe != null && overrideField != null)
            try
            {
                Method method = unsafeClass.getMethod("objectFieldOffset", new Class[] {
                    java/lang/reflect/Field
                });
                long overrideOffset = ((Long)method.invoke(theUnsafe, new Object[] {
                    overrideField
                })).longValue();
                Method putBooleanMethod = unsafeClass.getMethod("putBoolean", new Class[] {
                    java/lang/Object, Long.TYPE, Boolean.TYPE
                });
                putBooleanMethod.invoke(theUnsafe, new Object[] {
                    ao, Long.valueOf(overrideOffset), Boolean.valueOf(true)
                });
                return true;
            }
            catch(Exception exception) { }
        return false;
    }

    private static Object getUnsafeInstance()
    {
        try
        {
            unsafeClass = Class.forName("sun.misc.Unsafe");
            Field unsafeField = unsafeClass.getDeclaredField("theUnsafe");
            unsafeField.setAccessible(true);
            return unsafeField.get(null);
        }
        catch(Exception e)
        {
            return null;
        }
    }

    private static Field getOverrideField()
    {
        try
        {
            return java/lang/reflect/AccessibleObject.getDeclaredField("override");
        }
        catch(Exception e)
        {
            return null;
        }
    }

    private static Class unsafeClass;
    private final Object theUnsafe = getUnsafeInstance();
    private final Field overrideField = getOverrideField();
}
