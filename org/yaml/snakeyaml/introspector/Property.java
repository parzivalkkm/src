// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Property.java

package org.yaml.snakeyaml.introspector;

import java.lang.annotation.Annotation;
import java.util.List;

public abstract class Property
    implements Comparable
{

    public Property(String name, Class type)
    {
        this.name = name;
        this.type = type;
    }

    public Class getType()
    {
        return type;
    }

    public abstract Class[] getActualTypeArguments();

    public String getName()
    {
        return name;
    }

    public String toString()
    {
        return (new StringBuilder()).append(getName()).append(" of ").append(getType()).toString();
    }

    public int compareTo(Property o)
    {
        return getName().compareTo(o.getName());
    }

    public boolean isWritable()
    {
        return true;
    }

    public boolean isReadable()
    {
        return true;
    }

    public abstract void set(Object obj, Object obj1)
        throws Exception;

    public abstract Object get(Object obj);

    public abstract List getAnnotations();

    public abstract Annotation getAnnotation(Class class1);

    public int hashCode()
    {
        return getName().hashCode() + getType().hashCode();
    }

    public boolean equals(Object other)
    {
        if(other instanceof Property)
        {
            Property p = (Property)other;
            return getName().equals(p.getName()) && getType().equals(p.getType());
        } else
        {
            return false;
        }
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((Property)obj);
    }

    private final String name;
    private final Class type;
}
