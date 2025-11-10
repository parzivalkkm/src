// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Primitives.java

package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.util.*;

public final class Primitives
{

    private Primitives()
    {
    }

    private static void add(Map forward, Map backward, Class key, Class value)
    {
        forward.put(key, value);
        backward.put(value, key);
    }

    public static Set allPrimitiveTypes()
    {
        return PRIMITIVE_TO_WRAPPER_TYPE.keySet();
    }

    public static Set allWrapperTypes()
    {
        return WRAPPER_TO_PRIMITIVE_TYPE.keySet();
    }

    public static boolean isWrapperType(Class type)
    {
        return WRAPPER_TO_PRIMITIVE_TYPE.containsKey(Preconditions.checkNotNull(type));
    }

    public static Class wrap(Class type)
    {
        Preconditions.checkNotNull(type);
        Class wrapped = (Class)PRIMITIVE_TO_WRAPPER_TYPE.get(type);
        return wrapped != null ? wrapped : type;
    }

    public static Class unwrap(Class type)
    {
        Preconditions.checkNotNull(type);
        Class unwrapped = (Class)WRAPPER_TO_PRIMITIVE_TYPE.get(type);
        return unwrapped != null ? unwrapped : type;
    }

    private static final Map PRIMITIVE_TO_WRAPPER_TYPE;
    private static final Map WRAPPER_TO_PRIMITIVE_TYPE;

    static 
    {
        Map primToWrap = new LinkedHashMap(16);
        Map wrapToPrim = new LinkedHashMap(16);
        add(primToWrap, wrapToPrim, Boolean.TYPE, java/lang/Boolean);
        add(primToWrap, wrapToPrim, Byte.TYPE, java/lang/Byte);
        add(primToWrap, wrapToPrim, Character.TYPE, java/lang/Character);
        add(primToWrap, wrapToPrim, Double.TYPE, java/lang/Double);
        add(primToWrap, wrapToPrim, Float.TYPE, java/lang/Float);
        add(primToWrap, wrapToPrim, Integer.TYPE, java/lang/Integer);
        add(primToWrap, wrapToPrim, Long.TYPE, java/lang/Long);
        add(primToWrap, wrapToPrim, Short.TYPE, java/lang/Short);
        add(primToWrap, wrapToPrim, Void.TYPE, java/lang/Void);
        PRIMITIVE_TO_WRAPPER_TYPE = Collections.unmodifiableMap(primToWrap);
        WRAPPER_TO_PRIMITIVE_TYPE = Collections.unmodifiableMap(wrapToPrim);
    }
}
