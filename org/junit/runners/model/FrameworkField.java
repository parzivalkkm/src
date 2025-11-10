// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FrameworkField.java

package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

// Referenced classes of package org.junit.runners.model:
//            FrameworkMember

public class FrameworkField extends FrameworkMember
{

    FrameworkField(Field field)
    {
        if(field == null)
        {
            throw new NullPointerException("FrameworkField cannot be created without an underlying field.");
        } else
        {
            this.field = field;
            return;
        }
    }

    public String getName()
    {
        return getField().getName();
    }

    public Annotation[] getAnnotations()
    {
        return field.getAnnotations();
    }

    public Annotation getAnnotation(Class annotationType)
    {
        return field.getAnnotation(annotationType);
    }

    public boolean isShadowedBy(FrameworkField otherMember)
    {
        return otherMember.getName().equals(getName());
    }

    protected int getModifiers()
    {
        return field.getModifiers();
    }

    public Field getField()
    {
        return field;
    }

    public Class getType()
    {
        return field.getType();
    }

    public Class getDeclaringClass()
    {
        return field.getDeclaringClass();
    }

    public Object get(Object target)
        throws IllegalArgumentException, IllegalAccessException
    {
        return field.get(target);
    }

    public String toString()
    {
        return field.toString();
    }

    public volatile boolean isShadowedBy(FrameworkMember x0)
    {
        return isShadowedBy((FrameworkField)x0);
    }

    private final Field field;
}
