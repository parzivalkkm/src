// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericObjectFactory.java

package org.jfree.xml.util;

import java.beans.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;

// Referenced classes of package org.jfree.xml.util:
//            ObjectDescriptionException, PropertyDefinition, ConstructorDefinition, BasicTypeSupport, 
//            LookupDefinition, AttributeDefinition

public final class GenericObjectFactory
{

    public GenericObjectFactory(Class c, String registerName, ConstructorDefinition constructors[], PropertyDefinition propertyDefinitions[], LookupDefinition lookupDefinitions[], AttributeDefinition attributeDefinitions[], String orderedPropertyNames[])
        throws ObjectDescriptionException
    {
        if(c == null)
            throw new NullPointerException("BaseClass cannot be null.");
        baseClass = c;
        this.registerName = registerName;
        propertyInfos = new HashMap();
        propertyValues = new HashMap();
        constructorDefinitions = constructors;
        this.propertyDefinitions = propertyDefinitions;
        this.lookupDefinitions = lookupDefinitions;
        this.attributeDefinitions = attributeDefinitions;
        this.orderedPropertyNames = orderedPropertyNames;
        try
        {
            BeanInfo chartBeaninfo = Introspector.getBeanInfo(c, java.lang.Object.class);
            PropertyDescriptor pd[] = chartBeaninfo.getPropertyDescriptors();
            for(int i = 0; i < pd.length; i++)
                propertyInfos.put(pd[i].getName(), pd[i]);

        }
        catch(IntrospectionException ioe)
        {
            throw new ObjectDescriptionException("This is an ugly solution right now ... dirty hack attack");
        }
    }

    private GenericObjectFactory(GenericObjectFactory factory)
    {
        baseClass = factory.baseClass;
        propertyValues = new HashMap();
        orderedPropertyNames = factory.orderedPropertyNames;
        constructorDefinitions = factory.constructorDefinitions;
        propertyDefinitions = factory.propertyDefinitions;
        attributeDefinitions = factory.attributeDefinitions;
        propertyInfos = factory.propertyInfos;
        registerName = factory.registerName;
        lookupDefinitions = factory.lookupDefinitions;
    }

    public GenericObjectFactory getInstance()
    {
        return new GenericObjectFactory(this);
    }

    public String getRegisterName()
    {
        return registerName;
    }

    private PropertyDescriptor getPropertyDescriptor(String propertyName)
    {
        return (PropertyDescriptor)propertyInfos.get(propertyName);
    }

    public Class getTypeForTagName(String tagName)
        throws ObjectDescriptionException
    {
        PropertyDefinition pdef = getPropertyDefinitionByTagName(tagName);
        PropertyDescriptor pdescr = getPropertyDescriptor(pdef.getPropertyName());
        if(pdescr == null)
            throw new ObjectDescriptionException("Invalid Definition: " + pdef.getPropertyName());
        else
            return pdescr.getPropertyType();
    }

    public boolean isPropertyDefinition(String propertyName)
    {
        for(int i = 0; i < propertyDefinitions.length; i++)
        {
            PropertyDefinition pdef = propertyDefinitions[i];
            if(pdef.getPropertyName().equals(propertyName))
                return true;
        }

        return false;
    }

    public PropertyDefinition getPropertyDefinitionByPropertyName(String propertyName)
        throws ObjectDescriptionException
    {
        for(int i = 0; i < propertyDefinitions.length; i++)
        {
            PropertyDefinition pdef = propertyDefinitions[i];
            if(pdef.getPropertyName().equals(propertyName))
                return pdef;
        }

        throw new ObjectDescriptionException("This property is not defined for this kind of object. : " + propertyName);
    }

    public PropertyDefinition getPropertyDefinitionByTagName(String tagName)
        throws ObjectDescriptionException
    {
        for(int i = 0; i < propertyDefinitions.length; i++)
        {
            PropertyDefinition pdef = propertyDefinitions[i];
            if(pdef.getElementName().equals(tagName))
                return pdef;
        }

        throw new ObjectDescriptionException("This tag is not defined for this kind of object. : " + tagName);
    }

    public ConstructorDefinition[] getConstructorDefinitions()
    {
        return constructorDefinitions;
    }

    public AttributeDefinition[] getAttributeDefinitions()
    {
        return attributeDefinitions;
    }

    public PropertyDefinition[] getPropertyDefinitions()
    {
        return propertyDefinitions;
    }

    public String[] getOrderedPropertyNames()
    {
        return orderedPropertyNames;
    }

    public LookupDefinition[] getLookupDefinitions()
    {
        return lookupDefinitions;
    }

    public Object getProperty(String name)
    {
        return propertyValues.get(name);
    }

    public Object createObject()
        throws ObjectDescriptionException
    {
        Class cArgs[];
        Object oArgs[];
        cArgs = new Class[constructorDefinitions.length];
        oArgs = new Object[constructorDefinitions.length];
        for(int i = 0; i < cArgs.length; i++)
        {
            ConstructorDefinition cDef = constructorDefinitions[i];
            cArgs[i] = cDef.getType();
            if(cDef.isNull())
                oArgs[i] = null;
            else
                oArgs[i] = getProperty(cDef.getPropertyName());
        }

        Object o;
        Constructor constr = baseClass.getConstructor(cArgs);
        o = constr.newInstance(oArgs);
        return o;
        Exception e;
        e;
        throw new ObjectDescriptionException("Ugh! Constructor made a buuuh!", e);
    }

    public void setProperty(String propertyName, Object value)
        throws ObjectDescriptionException
    {
        PropertyDescriptor pdesc = getPropertyDescriptor(propertyName);
        if(pdesc == null)
            throw new ObjectDescriptionException("Unknown property " + propertyName);
        if(!isAssignableOrPrimitive(pdesc.getPropertyType(), value.getClass()))
        {
            throw new ObjectDescriptionException("Invalid value: " + pdesc.getPropertyType() + " vs. " + value.getClass());
        } else
        {
            propertyValues.put(propertyName, value);
            return;
        }
    }

    private boolean isAssignableOrPrimitive(Class baseType, Class valueType)
    {
        if(BasicTypeSupport.isBasicDataType(baseType))
            return true;
        else
            return baseType.isAssignableFrom(valueType);
    }

    private boolean isConstructorProperty(String propertyName)
    {
        for(int i = 0; i < constructorDefinitions.length; i++)
        {
            ConstructorDefinition cDef = constructorDefinitions[i];
            if(propertyName.equals(cDef.getPropertyName()))
                return true;
        }

        return false;
    }

    public void writeObjectProperties(Object object)
        throws ObjectDescriptionException
    {
        int i = 0;
_L3:
        if(i >= orderedPropertyNames.length) goto _L2; else goto _L1
_L1:
        String name;
        Object value;
        try
        {
            name = orderedPropertyNames[i];
            if(isConstructorProperty(name))
                continue; /* Loop/switch isn't completed */
        }
        catch(Exception e)
        {
            throw new ObjectDescriptionException("Failed to set properties." + getBaseClass(), e);
        }
        value = getProperty(name);
        if(value == null)
            continue; /* Loop/switch isn't completed */
        PropertyDescriptor pdescr = getPropertyDescriptor(name);
        Method setter = pdescr.getWriteMethod();
        setter.invoke(object, new Object[] {
            value
        });
        i++;
          goto _L3
_L2:
    }

    public void readProperties(Object object)
        throws ObjectDescriptionException
    {
        int i = 0;
_L3:
        if(i >= orderedPropertyNames.length) goto _L2; else goto _L1
_L1:
        String name;
        Object value;
        try
        {
            name = orderedPropertyNames[i];
            PropertyDescriptor pdescr = getPropertyDescriptor(name);
            if(pdescr == null)
                throw new IllegalStateException("No property defined: " + name);
            Method setter = pdescr.getReadMethod();
            value = setter.invoke(object, new Object[0]);
            if(value == null)
                continue; /* Loop/switch isn't completed */
        }
        catch(Exception e)
        {
            throw new ObjectDescriptionException("Failed to set properties.", e);
        }
        setProperty(name, value);
        i++;
          goto _L3
_L2:
    }

    public Class getBaseClass()
    {
        return baseClass;
    }

    private final ConstructorDefinition constructorDefinitions[];
    private final PropertyDefinition propertyDefinitions[];
    private final LookupDefinition lookupDefinitions[];
    private final AttributeDefinition attributeDefinitions[];
    private final String orderedPropertyNames[];
    private final HashMap propertyInfos;
    private final HashMap propertyValues;
    private final Class baseClass;
    private final String registerName;
}
