// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropertyUtils.java

package org.yaml.snakeyaml.introspector;

import java.beans.*;
import java.lang.reflect.*;
import java.util.*;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.util.PlatformFeatureDetector;

// Referenced classes of package org.yaml.snakeyaml.introspector:
//            FieldProperty, MethodProperty, Property, MissingProperty, 
//            BeanAccess

public class PropertyUtils
{

    public PropertyUtils()
    {
        this(new PlatformFeatureDetector());
    }

    PropertyUtils(PlatformFeatureDetector platformFeatureDetector)
    {
        propertiesCache = new HashMap();
        readableProperties = new HashMap();
        beanAccess = BeanAccess.DEFAULT;
        allowReadOnlyProperties = false;
        skipMissingProperties = false;
        this.platformFeatureDetector = platformFeatureDetector;
        if(platformFeatureDetector.isRunningOnAndroid())
            beanAccess = BeanAccess.FIELD;
    }

    protected Map getPropertiesMap(Class type, BeanAccess bAccess)
    {
        if(propertiesCache.containsKey(type))
            return (Map)propertiesCache.get(type);
        Map properties = new LinkedHashMap();
        boolean inaccessableFieldsExist = false;
        if(bAccess == BeanAccess.FIELD)
        {
            for(Class c = type; c != null; c = c.getSuperclass())
            {
                Field afield[] = c.getDeclaredFields();
                int j = afield.length;
                for(int i1 = 0; i1 < j; i1++)
                {
                    Field field = afield[i1];
                    int modifiers = field.getModifiers();
                    if(!Modifier.isStatic(modifiers) && !Modifier.isTransient(modifiers) && !properties.containsKey(field.getName()))
                        properties.put(field.getName(), new FieldProperty(field));
                }

            }

        } else
        {
            try
            {
                PropertyDescriptor apropertydescriptor[] = Introspector.getBeanInfo(type).getPropertyDescriptors();
                int i = apropertydescriptor.length;
                for(int k = 0; k < i; k++)
                {
                    PropertyDescriptor property = apropertydescriptor[k];
                    Method readMethod = property.getReadMethod();
                    if((readMethod == null || !readMethod.getName().equals("getClass")) && !isTransient(property))
                        properties.put(property.getName(), new MethodProperty(property));
                }

            }
            catch(IntrospectionException e)
            {
                throw new YAMLException(e);
            }
            for(Class c = type; c != null; c = c.getSuperclass())
            {
                Field afield1[] = c.getDeclaredFields();
                int l = afield1.length;
                for(int j1 = 0; j1 < l; j1++)
                {
                    Field field = afield1[j1];
                    int modifiers = field.getModifiers();
                    if(Modifier.isStatic(modifiers) || Modifier.isTransient(modifiers))
                        continue;
                    if(Modifier.isPublic(modifiers))
                        properties.put(field.getName(), new FieldProperty(field));
                    else
                        inaccessableFieldsExist = true;
                }

            }

        }
        if(properties.isEmpty() && inaccessableFieldsExist)
        {
            throw new YAMLException((new StringBuilder()).append("No JavaBean properties found in ").append(type.getName()).toString());
        } else
        {
            propertiesCache.put(type, properties);
            return properties;
        }
    }

    private boolean isTransient(FeatureDescriptor fd)
    {
        return Boolean.TRUE.equals(fd.getValue("transient"));
    }

    public Set getProperties(Class type)
    {
        return getProperties(type, beanAccess);
    }

    public Set getProperties(Class type, BeanAccess bAccess)
    {
        if(readableProperties.containsKey(type))
        {
            return (Set)readableProperties.get(type);
        } else
        {
            Set properties = createPropertySet(type, bAccess);
            readableProperties.put(type, properties);
            return properties;
        }
    }

    protected Set createPropertySet(Class type, BeanAccess bAccess)
    {
        Set properties = new TreeSet();
        Collection props = getPropertiesMap(type, bAccess).values();
        Iterator iterator = props.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Property property = (Property)iterator.next();
            if(property.isReadable() && (allowReadOnlyProperties || property.isWritable()))
                properties.add(property);
        } while(true);
        return properties;
    }

    public Property getProperty(Class type, String name)
    {
        return getProperty(type, name, beanAccess);
    }

    public Property getProperty(Class type, String name, BeanAccess bAccess)
    {
        Map properties = getPropertiesMap(type, bAccess);
        Property property = (Property)properties.get(name);
        if(property == null && skipMissingProperties)
            property = new MissingProperty(name);
        if(property == null)
            throw new YAMLException((new StringBuilder()).append("Unable to find property '").append(name).append("' on class: ").append(type.getName()).toString());
        else
            return property;
    }

    public void setBeanAccess(BeanAccess beanAccess)
    {
        if(platformFeatureDetector.isRunningOnAndroid() && beanAccess != BeanAccess.FIELD)
            throw new IllegalArgumentException("JVM is Android - only BeanAccess.FIELD is available");
        if(this.beanAccess != beanAccess)
        {
            this.beanAccess = beanAccess;
            propertiesCache.clear();
            readableProperties.clear();
        }
    }

    public void setAllowReadOnlyProperties(boolean allowReadOnlyProperties)
    {
        if(this.allowReadOnlyProperties != allowReadOnlyProperties)
        {
            this.allowReadOnlyProperties = allowReadOnlyProperties;
            readableProperties.clear();
        }
    }

    public boolean isAllowReadOnlyProperties()
    {
        return allowReadOnlyProperties;
    }

    public void setSkipMissingProperties(boolean skipMissingProperties)
    {
        if(this.skipMissingProperties != skipMissingProperties)
        {
            this.skipMissingProperties = skipMissingProperties;
            readableProperties.clear();
        }
    }

    public boolean isSkipMissingProperties()
    {
        return skipMissingProperties;
    }

    private final Map propertiesCache;
    private final Map readableProperties;
    private BeanAccess beanAccess;
    private boolean allowReadOnlyProperties;
    private boolean skipMissingProperties;
    private final PlatformFeatureDetector platformFeatureDetector;
    private static final String TRANSIENT = "transient";
}
