// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BeanDescription.java

package ch.qos.logback.core.joran.util.beans;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Map;

public class BeanDescription
{

    protected BeanDescription(Class clazz, Map propertyNameToGetter, Map propertyNameToSetter, Map propertyNameToAdder)
    {
        this.clazz = clazz;
        this.propertyNameToGetter = Collections.unmodifiableMap(propertyNameToGetter);
        this.propertyNameToSetter = Collections.unmodifiableMap(propertyNameToSetter);
        this.propertyNameToAdder = Collections.unmodifiableMap(propertyNameToAdder);
    }

    public Class getClazz()
    {
        return clazz;
    }

    public Map getPropertyNameToGetter()
    {
        return propertyNameToGetter;
    }

    public Map getPropertyNameToSetter()
    {
        return propertyNameToSetter;
    }

    public Method getGetter(String propertyName)
    {
        return (Method)propertyNameToGetter.get(propertyName);
    }

    public Method getSetter(String propertyName)
    {
        return (Method)propertyNameToSetter.get(propertyName);
    }

    public Map getPropertyNameToAdder()
    {
        return propertyNameToAdder;
    }

    public Method getAdder(String propertyName)
    {
        return (Method)propertyNameToAdder.get(propertyName);
    }

    private final Class clazz;
    private final Map propertyNameToGetter;
    private final Map propertyNameToSetter;
    private final Map propertyNameToAdder;
}
