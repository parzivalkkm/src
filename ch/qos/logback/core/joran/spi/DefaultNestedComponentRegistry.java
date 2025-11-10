// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultNestedComponentRegistry.java

package ch.qos.logback.core.joran.spi;

import java.util.HashMap;
import java.util.Map;

// Referenced classes of package ch.qos.logback.core.joran.spi:
//            HostClassAndPropertyDouble

public class DefaultNestedComponentRegistry
{

    public DefaultNestedComponentRegistry()
    {
        defaultComponentMap = new HashMap();
        tagToClassMap = new HashMap();
    }

    public void duplicate(DefaultNestedComponentRegistry other)
    {
        defaultComponentMap.putAll(other.defaultComponentMap);
        tagToClassMap.putAll(other.tagToClassMap);
    }

    public void add(Class hostClass, String propertyName, Class componentClass)
    {
        HostClassAndPropertyDouble hpDouble = new HostClassAndPropertyDouble(hostClass, propertyName.toLowerCase());
        defaultComponentMap.put(hpDouble, componentClass);
        tagToClassMap.put(propertyName, componentClass);
    }

    public String findDefaultComponentTypeByTag(String tagName)
    {
        Class defaultClass = (Class)tagToClassMap.get(tagName);
        if(defaultClass == null)
            return null;
        else
            return defaultClass.getCanonicalName();
    }

    public Class findDefaultComponentType(Class hostClass, String propertyName)
    {
        propertyName = propertyName.toLowerCase();
        for(; hostClass != null; hostClass = hostClass.getSuperclass())
        {
            Class componentClass = oneShotFind(hostClass, propertyName);
            if(componentClass != null)
                return componentClass;
        }

        return null;
    }

    private Class oneShotFind(Class hostClass, String propertyName)
    {
        HostClassAndPropertyDouble hpDouble = new HostClassAndPropertyDouble(hostClass, propertyName);
        return (Class)defaultComponentMap.get(hpDouble);
    }

    Map defaultComponentMap;
    Map tagToClassMap;
}
