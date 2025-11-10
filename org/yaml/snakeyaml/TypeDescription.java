// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypeDescription.java

package org.yaml.snakeyaml;

import java.lang.reflect.Constructor;
import java.util.*;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.internal.Logger;
import org.yaml.snakeyaml.introspector.BeanAccess;
import org.yaml.snakeyaml.introspector.Property;
import org.yaml.snakeyaml.introspector.PropertySubstitute;
import org.yaml.snakeyaml.introspector.PropertyUtils;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;

public class TypeDescription
{

    public TypeDescription(Class clazz, Tag tag)
    {
        this(clazz, tag, null);
    }

    public TypeDescription(Class clazz, Tag tag, Class impl)
    {
        properties = Collections.emptyMap();
        excludes = Collections.emptySet();
        includes = null;
        type = clazz;
        this.tag = tag;
        this.impl = impl;
        beanAccess = null;
    }

    public TypeDescription(Class clazz, String tag)
    {
        this(clazz, new Tag(tag), null);
    }

    public TypeDescription(Class clazz)
    {
        this(clazz, new Tag(clazz), null);
    }

    public TypeDescription(Class clazz, Class impl)
    {
        this(clazz, new Tag(clazz), impl);
    }

    public Tag getTag()
    {
        return tag;
    }

    public Class getType()
    {
        return type;
    }

    /**
     * @deprecated Method putListPropertyType is deprecated
     */

    public void putListPropertyType(String property, Class type)
    {
        addPropertyParameters(property, new Class[] {
            type
        });
    }

    /**
     * @deprecated Method putMapPropertyType is deprecated
     */

    public void putMapPropertyType(String property, Class key, Class value)
    {
        addPropertyParameters(property, new Class[] {
            key, value
        });
    }

    public transient void addPropertyParameters(String pName, Class classes[])
    {
        if(!properties.containsKey(pName))
        {
            substituteProperty(pName, null, null, null, classes);
        } else
        {
            PropertySubstitute pr = (PropertySubstitute)properties.get(pName);
            pr.setActualTypeArguments(classes);
        }
    }

    public String toString()
    {
        return (new StringBuilder()).append("TypeDescription for ").append(getType()).append(" (tag='").append(getTag()).append("')").toString();
    }

    private void checkDelegates()
    {
        Collection values = properties.values();
        for(Iterator iterator = values.iterator(); iterator.hasNext();)
        {
            PropertySubstitute p = (PropertySubstitute)iterator.next();
            try
            {
                p.setDelegate(discoverProperty(p.getName()));
            }
            catch(YAMLException yamlexception) { }
        }

        delegatesChecked = true;
    }

    private Property discoverProperty(String name)
    {
        if(propertyUtils != null)
        {
            if(beanAccess == null)
                return propertyUtils.getProperty(type, name);
            else
                return propertyUtils.getProperty(type, name, beanAccess);
        } else
        {
            return null;
        }
    }

    public Property getProperty(String name)
    {
        if(!delegatesChecked)
            checkDelegates();
        return properties.containsKey(name) ? (Property)properties.get(name) : discoverProperty(name);
    }

    public transient void substituteProperty(String pName, Class pType, String getter, String setter, Class argParams[])
    {
        substituteProperty(new PropertySubstitute(pName, pType, getter, setter, argParams));
    }

    public void substituteProperty(PropertySubstitute substitute)
    {
        if(Collections.EMPTY_MAP == properties)
            properties = new LinkedHashMap();
        substitute.setTargetType(type);
        properties.put(substitute.getName(), substitute);
    }

    public void setPropertyUtils(PropertyUtils propertyUtils)
    {
        this.propertyUtils = propertyUtils;
    }

    public transient void setIncludes(String propNames[])
    {
        includes = propNames == null || propNames.length <= 0 ? null : propNames;
    }

    public transient void setExcludes(String propNames[])
    {
        if(propNames != null && propNames.length > 0)
        {
            excludes = new HashSet();
            Collections.addAll(excludes, propNames);
        } else
        {
            excludes = Collections.emptySet();
        }
    }

    public Set getProperties()
    {
        if(dumpProperties != null)
            return dumpProperties;
        if(propertyUtils != null)
        {
            if(includes != null)
            {
                dumpProperties = new LinkedHashSet();
                String as[] = includes;
                int i = as.length;
                for(int j = 0; j < i; j++)
                {
                    String propertyName = as[j];
                    if(!excludes.contains(propertyName))
                        dumpProperties.add(getProperty(propertyName));
                }

                return dumpProperties;
            }
            Set readableProps = beanAccess != null ? propertyUtils.getProperties(type, beanAccess) : propertyUtils.getProperties(type);
            if(properties.isEmpty())
            {
                if(excludes.isEmpty())
                    return dumpProperties = readableProps;
                dumpProperties = new LinkedHashSet();
                Iterator iterator = readableProps.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Property property = (Property)iterator.next();
                    if(!excludes.contains(property.getName()))
                        dumpProperties.add(property);
                } while(true);
                return dumpProperties;
            }
            if(!delegatesChecked)
                checkDelegates();
            dumpProperties = new LinkedHashSet();
            Iterator iterator1 = properties.values().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Property property = (Property)iterator1.next();
                if(!excludes.contains(property.getName()) && property.isReadable())
                    dumpProperties.add(property);
            } while(true);
            iterator1 = readableProps.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                Property property = (Property)iterator1.next();
                if(!excludes.contains(property.getName()))
                    dumpProperties.add(property);
            } while(true);
            return dumpProperties;
        } else
        {
            return null;
        }
    }

    public boolean setupPropertyType(String key, Node valueNode)
    {
        return false;
    }

    public boolean setProperty(Object targetBean, String propertyName, Object value)
        throws Exception
    {
        return false;
    }

    public Object newInstance(Node node)
    {
        if(impl != null)
        {
            try
            {
                Constructor c = impl.getDeclaredConstructor(new Class[0]);
                c.setAccessible(true);
                return c.newInstance(new Object[0]);
            }
            catch(Exception e)
            {
                log.warn(e.getLocalizedMessage());
            }
            impl = null;
        }
        return null;
    }

    public Object newInstance(String propertyName, Node node)
    {
        return null;
    }

    public Object finalizeConstruction(Object obj)
    {
        return obj;
    }

    private static final Logger log = Logger.getLogger(org/yaml/snakeyaml/TypeDescription.getPackage().getName());
    private final Class type;
    private Class impl;
    private final Tag tag;
    private transient Set dumpProperties;
    private transient PropertyUtils propertyUtils;
    private transient boolean delegatesChecked;
    private Map properties;
    protected Set excludes;
    protected String includes[];
    protected BeanAccess beanAccess;

}
