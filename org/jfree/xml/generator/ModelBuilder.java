// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelBuilder.java

package org.jfree.xml.generator;

import java.beans.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;
import org.jfree.util.HashNMap;
import org.jfree.xml.generator.model.ClassDescription;
import org.jfree.xml.generator.model.DescriptionModel;
import org.jfree.xml.generator.model.MappingModel;
import org.jfree.xml.generator.model.MultiplexMappingInfo;
import org.jfree.xml.generator.model.PropertyInfo;
import org.jfree.xml.generator.model.PropertyType;
import org.jfree.xml.generator.model.TypeInfo;
import org.jfree.xml.util.BasicTypeSupport;

// Referenced classes of package org.jfree.xml.generator:
//            SourceCollector

public final class ModelBuilder
{

    public static ModelBuilder getInstance()
    {
        if(instance == null)
            instance = new ModelBuilder();
        return instance;
    }

    private ModelBuilder()
    {
        handlerMapping = new Properties();
    }

    public void addAttributeHandlers(Properties p)
    {
        handlerMapping.putAll(p);
    }

    public DescriptionModel buildModel(SourceCollector c, DescriptionModel model)
    {
        Class classes[] = c.getClasses();
        if(model == null)
            model = new DescriptionModel();
        for(; classes.length != 0; classes = fillModel(classes, model));
        fillSuperClasses(model);
        Class baseClasses[] = findElementTypes(model);
        HashNMap classMap = new HashNMap();
        for(int i = 0; i < baseClasses.length; i++)
        {
            Class base = baseClasses[i];
            for(int j = 0; j < baseClasses.length; j++)
            {
                Class child = baseClasses[j];
                if(!Modifier.isAbstract(child.getModifiers()) && base.isAssignableFrom(child))
                    classMap.add(base, child);
            }

        }

        Iterator keys = classMap.keys();
        do
        {
            if(!keys.hasNext())
                break;
            Class base = (Class)keys.next();
            Class childs[] = (Class[])(Class[])classMap.toArray(base, new Class[0]);
            if(childs.length >= 2)
            {
                boolean isNew = false;
                MultiplexMappingInfo mmi = model.getMappingModel().lookupMultiplexMapping(base);
                ArrayList typeInfoList;
                if(mmi == null)
                {
                    mmi = new MultiplexMappingInfo(base);
                    typeInfoList = new ArrayList();
                    isNew = true;
                } else
                {
                    typeInfoList = new ArrayList(Arrays.asList(mmi.getChildClasses()));
                }
                for(int i = 0; i < childs.length; i++)
                {
                    TypeInfo typeInfo = new TypeInfo(childs[i].getName(), childs[i]);
                    if(!typeInfoList.contains(typeInfo))
                        typeInfoList.add(typeInfo);
                }

                mmi.setChildClasses((TypeInfo[])(TypeInfo[])typeInfoList.toArray(new TypeInfo[0]));
                if(isNew)
                    model.getMappingModel().addMultiplexMapping(mmi);
            }
        } while(true);
        return model;
    }

    private Class[] findElementTypes(DescriptionModel model)
    {
        ArrayList baseClasses = new ArrayList();
        for(int i = 0; i < model.size(); i++)
        {
            ClassDescription cd = model.get(i);
            if(!baseClasses.contains(cd.getObjectClass()))
                baseClasses.add(cd.getObjectClass());
            PropertyInfo properties[] = cd.getProperties();
            for(int p = 0; p < properties.length; p++)
            {
                if(!properties[p].getPropertyType().equals(PropertyType.ELEMENT))
                    continue;
                Class type = properties[p].getType();
                if(!baseClasses.contains(type) && !Modifier.isFinal(type.getModifiers()))
                    baseClasses.add(type);
            }

        }

        return (Class[])(Class[])baseClasses.toArray(new Class[baseClasses.size()]);
    }

    private void fillSuperClasses(DescriptionModel model)
    {
        for(int i = 0; i < model.size(); i++)
        {
            ClassDescription cd = model.get(i);
            Class parent = cd.getObjectClass().getSuperclass();
            if(parent == null)
                continue;
            ClassDescription superCD = model.get(parent);
            if(superCD != null)
                cd.setSuperClass(superCD.getObjectClass());
        }

    }

    private Class[] fillModel(Class classes[], DescriptionModel model)
    {
        ArrayList superClasses = new ArrayList();
        for(int i = 0; i < classes.length; i++)
        {
            Class superClass = classes[i].getSuperclass();
            if(superClass != null)
            {
                if(!(java.lang.Object.class).equals(superClass) && (!contains(classes, superClass) && !superClasses.contains(superClass)))
                    superClasses.add(superClass);
            } else
            {
                superClass = java.lang.Object.class;
            }
            try
            {
                BeanInfo bi = Introspector.getBeanInfo(classes[i], superClass);
                ClassDescription parent = model.get(classes[i]);
                ClassDescription cd = createClassDescription(bi, parent);
                if(cd != null)
                    model.addClassDescription(cd);
            }
            catch(IntrospectionException ie) { }
        }

        return (Class[])(Class[])superClasses.toArray(new Class[0]);
    }

    private ClassDescription createClassDescription(BeanInfo beanInfo, ClassDescription parent)
    {
        PropertyDescriptor props[] = beanInfo.getPropertyDescriptors();
        ArrayList properties = new ArrayList();
        for(int i = 0; i < props.length; i++)
        {
            PropertyDescriptor propertyDescriptor = props[i];
            PropertyInfo pi;
            if(parent != null)
            {
                pi = parent.getProperty(propertyDescriptor.getName());
                if(pi != null)
                {
                    properties.add(pi);
                    continue;
                }
            }
            if(props[i] instanceof IndexedPropertyDescriptor)
                continue;
            pi = createSimplePropertyInfo(props[i]);
            if(pi != null)
                properties.add(pi);
        }

        PropertyInfo propArray[] = (PropertyInfo[])(PropertyInfo[])properties.toArray(new PropertyInfo[properties.size()]);
        ClassDescription cd;
        if(parent != null)
        {
            cd = parent;
        } else
        {
            cd = new ClassDescription(beanInfo.getBeanDescriptor().getBeanClass());
            cd.setDescription(beanInfo.getBeanDescriptor().getShortDescription());
        }
        cd.setProperties(propArray);
        return cd;
    }

    public static boolean isValidMethod(Method method)
    {
        if(method == null)
            return false;
        return Modifier.isPublic(method.getModifiers());
    }

    public PropertyInfo createSimplePropertyInfo(PropertyDescriptor pd)
    {
        boolean readMethod = isValidMethod(pd.getReadMethod());
        boolean writeMethod = isValidMethod(pd.getWriteMethod());
        if(!writeMethod || !readMethod)
            return null;
        PropertyInfo pi = new PropertyInfo(pd.getName(), pd.getPropertyType());
        pi.setConstrained(pd.isConstrained());
        pi.setDescription(pd.getShortDescription());
        pi.setNullable(true);
        pi.setPreserve(false);
        pi.setReadMethodAvailable(readMethod);
        pi.setWriteMethodAvailable(writeMethod);
        pi.setXmlName(pd.getName());
        if(isAttributeProperty(pd.getPropertyType()))
        {
            pi.setPropertyType(PropertyType.ATTRIBUTE);
            pi.setXmlHandler(getHandlerClass(pd.getPropertyType()));
        } else
        {
            pi.setPropertyType(PropertyType.ELEMENT);
        }
        return pi;
    }

    private boolean isAttributeProperty(Class c)
    {
        if(BasicTypeSupport.isBasicDataType(c))
            return true;
        else
            return handlerMapping.containsKey(c.getName());
    }

    private String getHandlerClass(Class c)
    {
        if(BasicTypeSupport.isBasicDataType(c))
        {
            String handler = BasicTypeSupport.getHandlerClass(c);
            if(handler != null)
                return handler;
        }
        return handlerMapping.getProperty(c.getName());
    }

    private boolean contains(Class cAll[], Class c)
    {
        for(int i = 0; i < cAll.length; i++)
            if(cAll[i].equals(c))
                return true;

        return false;
    }

    private static ModelBuilder instance;
    private Properties handlerMapping;
}
