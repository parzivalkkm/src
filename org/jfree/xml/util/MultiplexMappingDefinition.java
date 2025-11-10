// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiplexMappingDefinition.java

package org.jfree.xml.util;

import java.util.HashMap;

// Referenced classes of package org.jfree.xml.util:
//            MultiplexMappingEntry

public class MultiplexMappingDefinition
{

    public MultiplexMappingDefinition(Class baseClass, String attributeName, MultiplexMappingEntry entries[])
    {
        this.attributeName = attributeName;
        this.baseClass = baseClass;
        forwardMappings = new HashMap();
        reverseMappings = new HashMap();
        for(int i = 0; i < entries.length; i++)
        {
            MultiplexMappingEntry entry = entries[i];
            forwardMappings.put(entry.getAttributeValue(), entry);
            reverseMappings.put(entry.getTargetClass(), entry);
        }

    }

    public String getAttributeName()
    {
        return attributeName;
    }

    public Class getBaseClass()
    {
        return baseClass;
    }

    public MultiplexMappingEntry getEntryForType(String type)
    {
        return (MultiplexMappingEntry)forwardMappings.get(type);
    }

    public MultiplexMappingEntry getEntryForClass(String clazz)
    {
        return (MultiplexMappingEntry)reverseMappings.get(clazz);
    }

    private Class baseClass;
    private String attributeName;
    private HashMap forwardMappings;
    private HashMap reverseMappings;
}
