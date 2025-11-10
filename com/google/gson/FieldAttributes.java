// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldAttributes.java

package com.google.gson;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

public final class FieldAttributes
{

    public FieldAttributes(Field f)
    {
        com.google.gson.internal..Gson.Preconditions.checkNotNull(f);
        field = f;
    }

    public Class getDeclaringClass()
    {
        return field.getDeclaringClass();
    }

    public String getName()
    {
        return field.getName();
    }

    public Type getDeclaredType()
    {
        return field.getGenericType();
    }

    public Class getDeclaredClass()
    {
        return field.getType();
    }

    public Annotation getAnnotation(Class annotation)
    {
        return field.getAnnotation(annotation);
    }

    public Collection getAnnotations()
    {
        return Arrays.asList(field.getAnnotations());
    }

    public boolean hasModifier(int modifier)
    {
        return (field.getModifiers() & modifier) != 0;
    }

    Object get(Object instance)
        throws IllegalAccessException
    {
        return field.get(instance);
    }

    boolean isSynthetic()
    {
        return field.isSynthetic();
    }

    private final Field field;
}
