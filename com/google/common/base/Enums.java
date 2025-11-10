// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Enums.java

package com.google.common.base;

import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.*;

// Referenced classes of package com.google.common.base:
//            Preconditions, Platform, Optional, Converter

public final class Enums
{
    private static final class StringConverter extends Converter
        implements Serializable
    {

        protected Enum doForward(String value)
        {
            return Enum.valueOf(enumClass, value);
        }

        protected String doBackward(Enum enumValue)
        {
            return enumValue.name();
        }

        public boolean equals(Object object)
        {
            if(object instanceof StringConverter)
            {
                StringConverter that = (StringConverter)object;
                return enumClass.equals(that.enumClass);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return enumClass.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("Enums.stringConverter(").append(enumClass.getName()).append(".class)").toString();
        }

        protected volatile Object doBackward(Object obj)
        {
            return doBackward((Enum)obj);
        }

        protected volatile Object doForward(Object obj)
        {
            return doForward((String)obj);
        }

        private final Class enumClass;
        private static final long serialVersionUID = 0L;

        StringConverter(Class enumClass)
        {
            this.enumClass = (Class)Preconditions.checkNotNull(enumClass);
        }
    }


    private Enums()
    {
    }

    public static Field getField(Enum enumValue)
    {
        Class clazz = enumValue.getDeclaringClass();
        try
        {
            return clazz.getDeclaredField(enumValue.name());
        }
        catch(NoSuchFieldException impossible)
        {
            throw new AssertionError(impossible);
        }
    }

    public static Optional getIfPresent(Class enumClass, String value)
    {
        Preconditions.checkNotNull(enumClass);
        Preconditions.checkNotNull(value);
        return Platform.getEnumIfPresent(enumClass, value);
    }

    private static Map populateCache(Class enumClass)
    {
        Map result = new HashMap();
        Enum enumInstance;
        for(Iterator iterator = EnumSet.allOf(enumClass).iterator(); iterator.hasNext(); result.put(enumInstance.name(), new WeakReference(enumInstance)))
            enumInstance = (Enum)iterator.next();

        enumConstantCache.put(enumClass, result);
        return result;
    }

    static Map getEnumConstants(Class enumClass)
    {
        Map map = enumConstantCache;
        JVM INSTR monitorenter ;
        Map constants = (Map)enumConstantCache.get(enumClass);
        if(constants == null)
            constants = populateCache(enumClass);
        return constants;
        Exception exception;
        exception;
        throw exception;
    }

    public static Converter stringConverter(Class enumClass)
    {
        return new StringConverter(enumClass);
    }

    private static final Map enumConstantCache = new WeakHashMap();

}
