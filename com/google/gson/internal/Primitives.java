// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Primitives.java

package com.google.gson.internal;

import java.lang.reflect.Type;

public final class Primitives
{

    private Primitives()
    {
    }

    public static boolean isPrimitive(Type type)
    {
        return (type instanceof Class) && ((Class)type).isPrimitive();
    }

    public static boolean isWrapperType(Type type)
    {
        return type == java/lang/Integer || type == java/lang/Float || type == java/lang/Byte || type == java/lang/Double || type == java/lang/Long || type == java/lang/Character || type == java/lang/Boolean || type == java/lang/Short || type == java/lang/Void;
    }

    public static Class wrap(Class type)
    {
        if(type == Integer.TYPE)
            return java/lang/Integer;
        if(type == Float.TYPE)
            return java/lang/Float;
        if(type == Byte.TYPE)
            return java/lang/Byte;
        if(type == Double.TYPE)
            return java/lang/Double;
        if(type == Long.TYPE)
            return java/lang/Long;
        if(type == Character.TYPE)
            return java/lang/Character;
        if(type == Boolean.TYPE)
            return java/lang/Boolean;
        if(type == Short.TYPE)
            return java/lang/Short;
        if(type == Void.TYPE)
            return java/lang/Void;
        else
            return type;
    }

    public static Class unwrap(Class type)
    {
        if(type == java/lang/Integer)
            return Integer.TYPE;
        if(type == java/lang/Float)
            return Float.TYPE;
        if(type == java/lang/Byte)
            return Byte.TYPE;
        if(type == java/lang/Double)
            return Double.TYPE;
        if(type == java/lang/Long)
            return Long.TYPE;
        if(type == java/lang/Character)
            return Character.TYPE;
        if(type == java/lang/Boolean)
            return Boolean.TYPE;
        if(type == java/lang/Short)
            return Short.TYPE;
        if(type == java/lang/Void)
            return Void.TYPE;
        else
            return type;
    }
}
