// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultModelReader.java

package org.jfree.xml.generator;

import java.beans.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import org.jfree.io.IOUtils;
import org.jfree.xml.generator.model.ClassDescription;
import org.jfree.xml.generator.model.Comments;
import org.jfree.xml.generator.model.DescriptionModel;
import org.jfree.xml.generator.model.IgnoredPropertyInfo;
import org.jfree.xml.generator.model.ManualMappingInfo;
import org.jfree.xml.generator.model.MappingModel;
import org.jfree.xml.generator.model.MultiplexMappingInfo;
import org.jfree.xml.generator.model.PropertyInfo;
import org.jfree.xml.generator.model.PropertyType;
import org.jfree.xml.generator.model.TypeInfo;
import org.jfree.xml.util.AbstractModelReader;
import org.jfree.xml.util.ObjectDescriptionException;

// Referenced classes of package org.jfree.xml.generator:
//            ModelBuilder

public class DefaultModelReader extends AbstractModelReader
{

    public DefaultModelReader()
    {
    }

    public synchronized DescriptionModel load(String file)
        throws IOException, ObjectDescriptionException
    {
        model = new DescriptionModel();
        baseURL = (new File(file)).toURL();
        parseXml(baseURL);
        fillSuperClasses();
        return model;
    }

    protected void fillSuperClasses()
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

    protected boolean startObjectDefinition(String className, String register, boolean ignore)
    {
        Class c = loadClass(className);
        if(c == null)
            return false;
        currentClassDescription = new ClassDescription(c);
        currentClassDescription.setPreserve(ignore);
        currentClassDescription.setRegisterKey(register);
        try
        {
            currentBeanInfo = Introspector.getBeanInfo(c, java.lang.Object.class);
        }
        catch(IntrospectionException ie)
        {
            return false;
        }
        propertyList = new ArrayList();
        constructorList = new ArrayList();
        return true;
    }

    protected void endObjectDefinition()
        throws ObjectDescriptionException
    {
        PropertyInfo pis[] = (PropertyInfo[])(PropertyInfo[])propertyList.toArray(new PropertyInfo[propertyList.size()]);
        currentClassDescription.setProperties(pis);
        TypeInfo tis[] = (TypeInfo[])(TypeInfo[])constructorList.toArray(new TypeInfo[constructorList.size()]);
        currentClassDescription.setConstructorDescription(tis);
        currentClassDescription.setComments(new Comments(getOpenComment(), getCloseComment()));
        currentClassDescription.setSource(source);
        model.addClassDescription(currentClassDescription);
        propertyList = null;
        currentBeanInfo = null;
        currentClassDescription = null;
    }

    protected void handleAttributeDefinition(String name, String attribName, String handlerClass)
        throws ObjectDescriptionException
    {
        PropertyInfo propertyInfo = ModelBuilder.getInstance().createSimplePropertyInfo(getPropertyDescriptor(name));
        if(propertyInfo == null)
        {
            throw new ObjectDescriptionException("Unable to load property " + name);
        } else
        {
            propertyInfo.setComments(new Comments(getOpenComment(), getCloseComment()));
            propertyInfo.setPropertyType(PropertyType.ATTRIBUTE);
            propertyInfo.setXmlName(attribName);
            propertyInfo.setXmlHandler(handlerClass);
            propertyList.add(propertyInfo);
            return;
        }
    }

    protected void handleConstructorDefinition(String tagName, String parameterClass)
        throws ObjectDescriptionException
    {
        Class c = loadClass(parameterClass);
        if(c == null)
        {
            throw new ObjectDescriptionException("Failed to load class " + parameterClass);
        } else
        {
            TypeInfo ti = new TypeInfo(tagName, c);
            ti.setComments(new Comments(getOpenComment(), getCloseComment()));
            constructorList.add(ti);
            return;
        }
    }

    protected void handleElementDefinition(String name, String element)
        throws ObjectDescriptionException
    {
        PropertyInfo propertyInfo = ModelBuilder.getInstance().createSimplePropertyInfo(getPropertyDescriptor(name));
        if(propertyInfo == null)
        {
            throw new ObjectDescriptionException("Unable to load property " + name);
        } else
        {
            propertyInfo.setComments(new Comments(getOpenComment(), getCloseComment()));
            propertyInfo.setPropertyType(PropertyType.ELEMENT);
            propertyInfo.setXmlName(element);
            propertyInfo.setXmlHandler(null);
            propertyList.add(propertyInfo);
            return;
        }
    }

    protected void handleLookupDefinition(String name, String lookupKey)
        throws ObjectDescriptionException
    {
        PropertyInfo propertyInfo = ModelBuilder.getInstance().createSimplePropertyInfo(getPropertyDescriptor(name));
        if(propertyInfo == null)
        {
            throw new ObjectDescriptionException("Unable to load property " + name);
        } else
        {
            propertyInfo.setComments(new Comments(getOpenComment(), getCloseComment()));
            propertyInfo.setPropertyType(PropertyType.LOOKUP);
            propertyInfo.setXmlName(lookupKey);
            propertyInfo.setXmlHandler(null);
            propertyList.add(propertyInfo);
            return;
        }
    }

    protected PropertyDescriptor getPropertyDescriptor(String propertyName)
    {
        PropertyDescriptor pds[] = currentBeanInfo.getPropertyDescriptors();
        for(int i = 0; i < pds.length; i++)
            if(pds[i].getName().equals(propertyName))
                return pds[i];

        return null;
    }

    protected void handleIgnoredProperty(String name)
    {
        IgnoredPropertyInfo propertyInfo = new IgnoredPropertyInfo(name);
        propertyInfo.setComments(new Comments(getOpenComment(), getCloseComment()));
        propertyList.add(propertyInfo);
    }

    protected boolean handleManualMapping(String className, String readHandler, String writeHandler)
        throws ObjectDescriptionException
    {
        ManualMappingInfo manualMappingInfo = new ManualMappingInfo(loadClass(className), loadClass(readHandler), loadClass(writeHandler));
        manualMappingInfo.setComments(new Comments(getOpenComment(), getCloseComment()));
        manualMappingInfo.setSource(source);
        model.getMappingModel().addManualMapping(manualMappingInfo);
        return true;
    }

    protected void startMultiplexMapping(String className, String typeAttr)
    {
        multiplexInfo = new MultiplexMappingInfo(loadClass(className), typeAttr);
        multiplexInfo.setSource(source);
        multiplexTypeInfos = new ArrayList();
    }

    protected void handleMultiplexMapping(String typeName, String className)
        throws ObjectDescriptionException
    {
        TypeInfo info = new TypeInfo(typeName, loadClass(className));
        info.setComments(new Comments(getOpenComment(), getCloseComment()));
        multiplexTypeInfos.add(info);
    }

    protected void endMultiplexMapping()
        throws ObjectDescriptionException
    {
        TypeInfo typeInfos[] = (TypeInfo[])(TypeInfo[])multiplexTypeInfos.toArray(new TypeInfo[multiplexTypeInfos.size()]);
        multiplexInfo.setComments(new Comments(getOpenComment(), getCloseComment()));
        multiplexInfo.setChildClasses(typeInfos);
        model.getMappingModel().addMultiplexMapping(multiplexInfo);
        multiplexInfo = null;
    }

    protected void startIncludeHandling(URL resource)
    {
        source = IOUtils.getInstance().createRelativeURL(resource, baseURL);
        model.addSource(source);
        model.addIncludeComment(source, new Comments(getOpenComment(), getCloseComment()));
    }

    protected void endIncludeHandling()
    {
        source = "";
    }

    protected void startRootDocument()
    {
        source = "";
    }

    protected void endRootDocument()
    {
        model.setModelComments(new Comments(getOpenComment(), getCloseComment()));
    }

    private DescriptionModel model;
    private ClassDescription currentClassDescription;
    private BeanInfo currentBeanInfo;
    private URL baseURL;
    private String source;
    private MultiplexMappingInfo multiplexInfo;
    private ArrayList multiplexTypeInfos;
    private ArrayList propertyList;
    private ArrayList constructorList;
}
