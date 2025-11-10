// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectFactoryLoader.java

package org.jfree.xml.util;

import java.net.URL;
import java.util.*;
import org.jfree.util.Log;
import org.jfree.xml.attributehandlers.AttributeHandler;

// Referenced classes of package org.jfree.xml.util:
//            AbstractModelReader, GenericObjectFactory, PropertyDefinition, LookupDefinition, 
//            AttributeDefinition, ConstructorDefinition, ManualMappingDefinition, MultiplexMappingEntry, 
//            MultiplexMappingDefinition, ObjectDescriptionException, ObjectFactory

public class ObjectFactoryLoader extends AbstractModelReader
    implements ObjectFactory
{

    public ObjectFactoryLoader(URL resourceName)
        throws ObjectDescriptionException
    {
        objectMappings = new HashMap();
        manualMappings = new HashMap();
        multiplexMappings = new HashMap();
        parseXml(resourceName);
        rebuildSuperClasses();
    }

    private void rebuildSuperClasses()
        throws ObjectDescriptionException
    {
        propertyDefinition = new ArrayList();
        attributeDefinition = new ArrayList();
        constructorDefinition = new ArrayList();
        lookupDefinitions = new ArrayList();
        orderedNames = new ArrayList();
        HashMap newObjectDescriptions = new HashMap();
        for(Iterator it = objectMappings.keySet().iterator(); it.hasNext(); orderedNames.clear())
        {
            Object key = it.next();
            GenericObjectFactory gef = (GenericObjectFactory)objectMappings.get(key);
            performSuperClassUpdate(gef);
            PropertyDefinition propertyDefs[] = (PropertyDefinition[])(PropertyDefinition[])propertyDefinition.toArray(new PropertyDefinition[0]);
            LookupDefinition lookupDefs[] = (LookupDefinition[])(LookupDefinition[])lookupDefinitions.toArray(new LookupDefinition[0]);
            AttributeDefinition attribDefs[] = (AttributeDefinition[])(AttributeDefinition[])attributeDefinition.toArray(new AttributeDefinition[0]);
            ConstructorDefinition constructorDefs[] = (ConstructorDefinition[])(ConstructorDefinition[])constructorDefinition.toArray(new ConstructorDefinition[0]);
            String orderedNamesDefs[] = (String[])(String[])orderedNames.toArray(new String[0]);
            GenericObjectFactory objectFactory = new GenericObjectFactory(gef.getBaseClass(), gef.getRegisterName(), constructorDefs, propertyDefs, lookupDefs, attribDefs, orderedNamesDefs);
            newObjectDescriptions.put(key, objectFactory);
            propertyDefinition.clear();
            attributeDefinition.clear();
            constructorDefinition.clear();
            lookupDefinitions.clear();
        }

        objectMappings.clear();
        objectMappings = newObjectDescriptions;
        propertyDefinition = null;
        attributeDefinition = null;
        constructorDefinition = null;
        lookupDefinitions = null;
        orderedNames = null;
    }

    private void performSuperClassUpdate(GenericObjectFactory gef)
    {
        Class superClass = gef.getBaseClass().getSuperclass();
        if(superClass != null && !superClass.equals(java.lang.Object.class))
        {
            GenericObjectFactory superGef = (GenericObjectFactory)objectMappings.get(superClass);
            if(superGef != null)
                performSuperClassUpdate(superGef);
        }
        propertyDefinition.addAll(Arrays.asList(gef.getPropertyDefinitions()));
        attributeDefinition.addAll(Arrays.asList(gef.getAttributeDefinitions()));
        constructorDefinition.addAll(Arrays.asList(gef.getConstructorDefinitions()));
        lookupDefinitions.addAll(Arrays.asList(gef.getLookupDefinitions()));
        orderedNames.addAll(Arrays.asList(gef.getOrderedPropertyNames()));
    }

    protected boolean startObjectDefinition(String className, String register, boolean ignore)
        throws ObjectDescriptionException
    {
        if(ignore)
            return false;
        target = loadClass(className);
        if(target == null)
        {
            Log.warn(new org.jfree.util.Log.SimpleMessage("Failed to load class ", className));
            return false;
        } else
        {
            registerName = register;
            propertyDefinition = new ArrayList();
            attributeDefinition = new ArrayList();
            constructorDefinition = new ArrayList();
            lookupDefinitions = new ArrayList();
            orderedNames = new ArrayList();
            return true;
        }
    }

    protected void handleAttributeDefinition(String name, String attribName, String handlerClass)
        throws ObjectDescriptionException
    {
        AttributeHandler handler = loadAttributeHandler(handlerClass);
        orderedNames.add(name);
        attributeDefinition.add(new AttributeDefinition(name, attribName, handler));
    }

    protected void handleElementDefinition(String name, String element)
        throws ObjectDescriptionException
    {
        orderedNames.add(name);
        propertyDefinition.add(new PropertyDefinition(name, element));
    }

    protected void handleLookupDefinition(String name, String lookupKey)
        throws ObjectDescriptionException
    {
        LookupDefinition ldef = new LookupDefinition(name, lookupKey);
        orderedNames.add(name);
        lookupDefinitions.add(ldef);
    }

    protected void endObjectDefinition()
        throws ObjectDescriptionException
    {
        PropertyDefinition propertyDefs[] = (PropertyDefinition[])(PropertyDefinition[])propertyDefinition.toArray(new PropertyDefinition[0]);
        LookupDefinition lookupDefs[] = (LookupDefinition[])(LookupDefinition[])lookupDefinitions.toArray(new LookupDefinition[0]);
        AttributeDefinition attribDefs[] = (AttributeDefinition[])(AttributeDefinition[])attributeDefinition.toArray(new AttributeDefinition[0]);
        ConstructorDefinition constructorDefs[] = (ConstructorDefinition[])(ConstructorDefinition[])constructorDefinition.toArray(new ConstructorDefinition[0]);
        String orderedNamesDefs[] = (String[])(String[])orderedNames.toArray(new String[0]);
        GenericObjectFactory objectFactory = new GenericObjectFactory(target, registerName, constructorDefs, propertyDefs, lookupDefs, attribDefs, orderedNamesDefs);
        objectMappings.put(target, objectFactory);
    }

    protected void handleConstructorDefinition(String propertyName, String parameterClass)
    {
        Class c = loadClass(parameterClass);
        orderedNames.add(propertyName);
        constructorDefinition.add(new ConstructorDefinition(propertyName, c));
    }

    protected boolean handleManualMapping(String className, String readHandler, String writeHandler)
        throws ObjectDescriptionException
    {
        if(!manualMappings.containsKey(className))
        {
            Class loadedClass = loadClass(className);
            manualMappings.put(loadedClass, new ManualMappingDefinition(loadedClass, readHandler, writeHandler));
            return true;
        } else
        {
            return false;
        }
    }

    protected void startMultiplexMapping(String className, String typeAttr)
    {
        baseClass = className;
        attributeName = typeAttr;
        multiplexEntries = new ArrayList();
    }

    protected void handleMultiplexMapping(String typeName, String className)
        throws ObjectDescriptionException
    {
        multiplexEntries.add(new MultiplexMappingEntry(typeName, className));
    }

    protected void endMultiplexMapping()
        throws ObjectDescriptionException
    {
        MultiplexMappingEntry mappings[] = (MultiplexMappingEntry[])(MultiplexMappingEntry[])multiplexEntries.toArray(new MultiplexMappingEntry[0]);
        Class c = loadClass(baseClass);
        multiplexMappings.put(c, new MultiplexMappingDefinition(c, attributeName, mappings));
        multiplexEntries = null;
    }

    private AttributeHandler loadAttributeHandler(String attribute)
        throws ObjectDescriptionException
    {
        Class c = loadClass(attribute);
        return (AttributeHandler)c.newInstance();
        Exception e;
        e;
        throw new ObjectDescriptionException("Invalid attribute handler specified: " + attribute);
    }

    public boolean isGenericHandler(Class c)
    {
        return objectMappings.containsKey(c);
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

    private HashMap objectMappings;
    private HashMap manualMappings;
    private HashMap multiplexMappings;
    private Class target;
    private String registerName;
    private ArrayList propertyDefinition;
    private ArrayList attributeDefinition;
    private ArrayList constructorDefinition;
    private ArrayList lookupDefinitions;
    private ArrayList orderedNames;
    private String baseClass;
    private String attributeName;
    private ArrayList multiplexEntries;
}
