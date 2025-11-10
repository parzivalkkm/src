// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Defaults.java

package com.google.common.base;


// Referenced classes of package com.google.common.base:
//            Preconditions

public final class Defaults
{

    private Defaults()
    {
    }

    public static Object defaultValue(Class type)
    {
        Preconditions.checkNotNull(type);
        if(type == Boolean.TYPE)
            return Boolean.FALSE;
        if(type == Character.TYPE)
            return Character.valueOf('\0');
        if(type == Byte.TYPE)
            return Byte.valueOf((byte)0);
        if(type == Short.TYPE)
            return Short.valueOf((short)0);
        if(type == Integer.TYPE)
            return Integer.valueOf(0);
        if(type == Long.TYPE)
            return Long.valueOf(0L);
        if(type == Float.TYPE)
            return FLOAT_DEFAULT;
        if(type == Double.TYPE)
            return DOUBLE_DEFAULT;
        else
            return null;
    }

    private static final Double DOUBLE_DEFAULT = Double.valueOf(0.0D);
    private static final Float FLOAT_DEFAULT = Float.valueOf(0.0F);

}
