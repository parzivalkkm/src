// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleObjectFactory.java

package org.jfree.xml.util;

import java.util.HashMap;

// Referenced classes of package org.jfree.xml.util:
//            GenericObjectFactory, ManualMappingDefinition, MultiplexMappingDefinition, ObjectFactory

public class SimpleObjectFactory
    implements ObjectFactory
{

    public SimpleObjectFactory()
    {
        objectMappings = new HashMap();
        manualMappings = new HashMap();
        multiplexMappings = new HashMap();
    }

    public void addManualMapping(ManualMappingDefinition mapping)
    {
        manualMappings.put(mapping.getBaseClass(), mapping);
    }

    public void addGenericHandler(GenericObjectFactory handler)
    {
        objectMappings.put(handler.getBaseClass(), handler);
    }

    public void addMultiplexMapping(MultiplexMappingDefinition mplex)
    {
        multiplexMappings.put(mplex.getBaseClass(), mplex);
    }

    public void clear()
    {
        objectMappings.clear();
        manualMappings.clear();
        multiplexMappings.clear();
    }

    public GenericObjectFactory getFactoryForClass(Class c)
    {
        GenericObjectFactory factory = (GenericObjectFactory)objectMappings.get(c);
        if(factory == null)
            return null;
        else
            return factory.getInstance();
    }

    public ManualMappingDefinition getManualMappingDefinition(Class c)
    {
        return (ManualMappingDefinition)manualMappings.get(c);
    }

    public MultiplexMappingDefinition getMultiplexDefinition(Class c)
    {
        MultiplexMappingDefinition definition = (MultiplexMappingDefinition)multiplexMappings.get(c);
        return definition;
    }

    public boolean isGenericHandler(Class c)
    {
        return objectMappings.containsKey(c);
    }

    private HashMap objectMappings;
    private HashMap manualMappings;
    private HashMap multiplexMappings;
}
