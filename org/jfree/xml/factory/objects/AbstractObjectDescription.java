// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractObjectDescription.java

package org.jfree.xml.factory.objects;

import java.util.*;
import org.jfree.util.*;

// Referenced classes of package org.jfree.xml.factory.objects:
//            ObjectDescription

public abstract class AbstractObjectDescription
    implements ObjectDescription, Cloneable
{

    public AbstractObjectDescription(Class className)
    {
        this.className = className;
        parameters = new HashMap();
        parameterDefs = new HashMap();
    }

    public Class getParameterDefinition(String name)
    {
        return (Class)parameterDefs.get(name);
    }

    public void setParameterDefinition(String name, Class obj)
    {
        if(obj == null)
            parameterDefs.remove(name);
        else
            parameterDefs.put(name, obj);
    }

    public static Class convertPrimitiveClass(Class obj)
    {
        if(!obj.isPrimitive())
            return obj;
        if(obj == Boolean.TYPE)
            return java.lang.Boolean.class;
        if(obj == Byte.TYPE)
            return java.lang.Byte.class;
        if(obj == Character.TYPE)
            return java.lang.Character.class;
        if(obj == Short.TYPE)
            return java.lang.Short.class;
        if(obj == Integer.TYPE)
            return java.lang.Integer.class;
        if(obj == Long.TYPE)
            return java.lang.Long.class;
        if(obj == Float.TYPE)
            return java.lang.Float.class;
        if(obj == Double.TYPE)
            return java.lang.Double.class;
        else
            throw new IllegalArgumentException("Class 'void' is not allowed here");
    }

    public void setParameter(String name, Object value)
    {
        if(getParameterDefinition(name) == null)
            throw new IllegalArgumentException("No such Parameter defined: " + name + " in class " + getObjectClass());
        Class parameterClass = convertPrimitiveClass(getParameterDefinition(name));
        if(!parameterClass.isAssignableFrom(value.getClass()))
        {
            throw new ClassCastException("In Object " + getObjectClass() + ": Value is not assignable: " + value.getClass() + " is not assignable from " + parameterClass);
        } else
        {
            parameters.put(name, value);
            return;
        }
    }

    public synchronized Iterator getParameterNames()
    {
        ArrayList parameterNames = new ArrayList(parameterDefs.keySet());
        Collections.sort(parameterNames);
        return new ReadOnlyIterator(parameterNames.iterator());
    }

    protected Iterator getDefinedParameterNames()
    {
        return new ReadOnlyIterator(parameters.keySet().iterator());
    }

    public Object getParameter(String name)
    {
        return parameters.get(name);
    }

    public Class getObjectClass()
    {
        return className;
    }

    public ObjectDescription getInstance()
    {
        AbstractObjectDescription c;
        c = (AbstractObjectDescription)super.clone();
        c.parameters = (HashMap)parameters.clone();
        return c;
        Exception e;
        e;
        Log.error("Should not happen: Clone Error: ", e);
        return null;
    }

    public ObjectDescription getUnconfiguredInstance()
    {
        AbstractObjectDescription c;
        c = (AbstractObjectDescription)super.clone();
        c.parameters = (HashMap)parameters.clone();
        c.config = null;
        return c;
        Exception e;
        e;
        Log.error("Should not happen: Clone Error: ", e);
        return null;
    }

    public void configure(Configuration config)
    {
        if(config == null)
        {
            throw new NullPointerException("The given configuration is null");
        } else
        {
            this.config = config;
            return;
        }
    }

    public Configuration getConfig()
    {
        return config;
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof AbstractObjectDescription))
            return false;
        AbstractObjectDescription abstractObjectDescription = (AbstractObjectDescription)o;
        return className.equals(abstractObjectDescription.className);
    }

    public int hashCode()
    {
        return className.hashCode();
    }

    private Class className;
    private HashMap parameters;
    private HashMap parameterDefs;
    private Configuration config;
}
