// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContextFactory.java

package com.sun.xml.bind.v2;

import com.sun.istack.FinalArrayList;
import com.sun.xml.bind.Util;
import com.sun.xml.bind.api.JAXBRIContext;
import com.sun.xml.bind.v2.model.annotation.RuntimeAnnotationReader;
import com.sun.xml.bind.v2.runtime.JAXBContextImpl;
import com.sun.xml.bind.v2.util.TypeCast;
import java.io.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;

// Referenced classes of package com.sun.xml.bind.v2:
//            Messages

public class ContextFactory
{

    public ContextFactory()
    {
    }

    public static JAXBContext createContext(Class classes[], Map properties)
        throws JAXBException
    {
        if(properties == null)
            properties = Collections.emptyMap();
        else
            properties = new HashMap(properties);
        String defaultNsUri = (String)getPropertyValue(properties, "com.sun.xml.bind.defaultNamespaceRemap", java/lang/String);
        Boolean c14nSupport = (Boolean)getPropertyValue(properties, "com.sun.xml.bind.c14n", java/lang/Boolean);
        if(c14nSupport == null)
            c14nSupport = Boolean.valueOf(false);
        Boolean disablesecurityProcessing = (Boolean)getPropertyValue(properties, "com.sun.xml.bind.disableXmlSecurity", java/lang/Boolean);
        if(disablesecurityProcessing == null)
            disablesecurityProcessing = Boolean.valueOf(false);
        Boolean allNillable = (Boolean)getPropertyValue(properties, "com.sun.xml.bind.treatEverythingNillable", java/lang/Boolean);
        if(allNillable == null)
            allNillable = Boolean.valueOf(false);
        Boolean retainPropertyInfo = (Boolean)getPropertyValue(properties, "retainReferenceToInfo", java/lang/Boolean);
        if(retainPropertyInfo == null)
            retainPropertyInfo = Boolean.valueOf(false);
        Boolean supressAccessorWarnings = (Boolean)getPropertyValue(properties, "supressAccessorWarnings", java/lang/Boolean);
        if(supressAccessorWarnings == null)
            supressAccessorWarnings = Boolean.valueOf(false);
        Boolean improvedXsiTypeHandling = (Boolean)getPropertyValue(properties, "com.sun.xml.bind.improvedXsiTypeHandling", java/lang/Boolean);
        if(improvedXsiTypeHandling == null)
        {
            String improvedXsiSystemProperty = Util.getSystemProperty("com.sun.xml.bind.improvedXsiTypeHandling");
            if(improvedXsiSystemProperty == null)
                improvedXsiTypeHandling = Boolean.valueOf(true);
            else
                improvedXsiTypeHandling = Boolean.valueOf(improvedXsiSystemProperty);
        }
        Boolean xmlAccessorFactorySupport = (Boolean)getPropertyValue(properties, "com.sun.xml.bind.XmlAccessorFactory", java/lang/Boolean);
        if(xmlAccessorFactorySupport == null)
        {
            xmlAccessorFactorySupport = Boolean.valueOf(false);
            Util.getClassLogger().log(Level.FINE, "Property com.sun.xml.bind.XmlAccessorFactoryis not active.  Using JAXB's implementation");
        }
        Boolean backupWithParentNamespace = (Boolean)getPropertyValue(properties, "com.sun.xml.bind.backupWithParentNamespace", java/lang/Boolean);
        RuntimeAnnotationReader ar = (RuntimeAnnotationReader)getPropertyValue(properties, JAXBRIContext.ANNOTATION_READER, com/sun/xml/bind/v2/model/annotation/RuntimeAnnotationReader);
        Collection tr = (Collection)getPropertyValue(properties, "com.sun.xml.bind.typeReferences", java/util/Collection);
        if(tr == null)
            tr = Collections.emptyList();
        Map subclassReplacements;
        try
        {
            subclassReplacements = TypeCast.checkedCast((Map)getPropertyValue(properties, "com.sun.xml.bind.subclassReplacements", java/util/Map), java/lang/Class, java/lang/Class);
        }
        catch(ClassCastException e)
        {
            throw new JAXBException(Messages.INVALID_TYPE_IN_MAP.format(new Object[0]), e);
        }
        if(!properties.isEmpty())
        {
            throw new JAXBException(Messages.UNSUPPORTED_PROPERTY.format(new Object[] {
                properties.keySet().iterator().next()
            }));
        } else
        {
            com.sun.xml.bind.v2.runtime.JAXBContextImpl.JAXBContextBuilder builder = new com.sun.xml.bind.v2.runtime.JAXBContextImpl.JAXBContextBuilder();
            builder.setClasses(classes);
            builder.setTypeRefs(tr);
            builder.setSubclassReplacements(subclassReplacements);
            builder.setDefaultNsUri(defaultNsUri);
            builder.setC14NSupport(c14nSupport.booleanValue());
            builder.setAnnotationReader(ar);
            builder.setXmlAccessorFactorySupport(xmlAccessorFactorySupport.booleanValue());
            builder.setAllNillable(allNillable.booleanValue());
            builder.setRetainPropertyInfo(retainPropertyInfo.booleanValue());
            builder.setSupressAccessorWarnings(supressAccessorWarnings.booleanValue());
            builder.setImprovedXsiTypeHandling(improvedXsiTypeHandling.booleanValue());
            builder.setDisableSecurityProcessing(disablesecurityProcessing.booleanValue());
            builder.setBackupWithParentNamespace(backupWithParentNamespace);
            return builder.build();
        }
    }

    private static Object getPropertyValue(Map properties, String keyName, Class type)
        throws JAXBException
    {
        Object o = properties.get(keyName);
        if(o == null)
            return null;
        properties.remove(keyName);
        if(!type.isInstance(o))
            throw new JAXBException(Messages.INVALID_PROPERTY_VALUE.format(new Object[] {
                keyName, o
            }));
        else
            return type.cast(o);
    }

    /**
     * @deprecated Method createContext is deprecated
     */

    public static JAXBRIContext createContext(Class classes[], Collection typeRefs, Map subclassReplacements, String defaultNsUri, boolean c14nSupport, RuntimeAnnotationReader ar, boolean xmlAccessorFactorySupport, boolean allNillable, 
            boolean retainPropertyInfo)
        throws JAXBException
    {
        return createContext(classes, typeRefs, subclassReplacements, defaultNsUri, c14nSupport, ar, xmlAccessorFactorySupport, allNillable, retainPropertyInfo, false);
    }

    /**
     * @deprecated Method createContext is deprecated
     */

    public static JAXBRIContext createContext(Class classes[], Collection typeRefs, Map subclassReplacements, String defaultNsUri, boolean c14nSupport, RuntimeAnnotationReader ar, boolean xmlAccessorFactorySupport, boolean allNillable, 
            boolean retainPropertyInfo, boolean improvedXsiTypeHandling)
        throws JAXBException
    {
        com.sun.xml.bind.v2.runtime.JAXBContextImpl.JAXBContextBuilder builder = new com.sun.xml.bind.v2.runtime.JAXBContextImpl.JAXBContextBuilder();
        builder.setClasses(classes);
        builder.setTypeRefs(typeRefs);
        builder.setSubclassReplacements(subclassReplacements);
        builder.setDefaultNsUri(defaultNsUri);
        builder.setC14NSupport(c14nSupport);
        builder.setAnnotationReader(ar);
        builder.setXmlAccessorFactorySupport(xmlAccessorFactorySupport);
        builder.setAllNillable(allNillable);
        builder.setRetainPropertyInfo(retainPropertyInfo);
        builder.setImprovedXsiTypeHandling(improvedXsiTypeHandling);
        return builder.build();
    }

    public static JAXBContext createContext(String contextPath, ClassLoader classLoader, Map properties)
        throws JAXBException
    {
        FinalArrayList classes = new FinalArrayList();
        for(StringTokenizer tokens = new StringTokenizer(contextPath, ":"); tokens.hasMoreTokens();)
        {
            boolean foundJaxbIndex;
            boolean foundObjectFactory = foundJaxbIndex = false;
            String pkg = tokens.nextToken();
            try
            {
                Class o = classLoader.loadClass((new StringBuilder()).append(pkg).append(".ObjectFactory").toString());
                classes.add(o);
                foundObjectFactory = true;
            }
            catch(ClassNotFoundException classnotfoundexception) { }
            List indexedClasses;
            try
            {
                indexedClasses = loadIndexedClasses(pkg, classLoader);
            }
            catch(IOException e)
            {
                throw new JAXBException(e);
            }
            if(indexedClasses != null)
            {
                classes.addAll(indexedClasses);
                foundJaxbIndex = true;
            }
            if(!foundObjectFactory && !foundJaxbIndex)
                throw new JAXBException(Messages.BROKEN_CONTEXTPATH.format(new Object[] {
                    pkg
                }));
        }

        return createContext((Class[])classes.toArray(new Class[classes.size()]), properties);
    }

    private static List loadIndexedClasses(String pkg, ClassLoader classLoader)
        throws IOException, JAXBException
    {
        String resource;
        BufferedReader in;
        resource = (new StringBuilder()).append(pkg.replace('.', '/')).append("/jaxb.index").toString();
        InputStream resourceAsStream = classLoader.getResourceAsStream(resource);
        if(resourceAsStream == null)
            return null;
        in = new BufferedReader(new InputStreamReader(resourceAsStream, "UTF-8"));
        FinalArrayList finalarraylist;
        FinalArrayList classes = new FinalArrayList();
        for(String className = in.readLine(); className != null;)
        {
            className = className.trim();
            if(className.startsWith("#") || className.length() == 0)
            {
                className = in.readLine();
            } else
            {
                if(className.endsWith(".class"))
                    throw new JAXBException(Messages.ILLEGAL_ENTRY.format(new Object[] {
                        className
                    }));
                try
                {
                    classes.add(classLoader.loadClass((new StringBuilder()).append(pkg).append('.').append(className).toString()));
                }
                catch(ClassNotFoundException e)
                {
                    throw new JAXBException(Messages.ERROR_LOADING_CLASS.format(new Object[] {
                        className, resource
                    }), e);
                }
                className = in.readLine();
            }
        }

        finalarraylist = classes;
        in.close();
        return finalarraylist;
        Exception exception;
        exception;
        in.close();
        throw exception;
    }

    public static final String USE_JAXB_PROPERTIES = "_useJAXBProperties";
}
