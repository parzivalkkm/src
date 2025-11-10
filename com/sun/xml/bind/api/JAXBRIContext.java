// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBRIContext.java

package com.sun.xml.bind.api;

import com.sun.xml.bind.api.impl.NameConverter;
import com.sun.xml.bind.v2.ContextFactory;
import com.sun.xml.bind.v2.model.annotation.RuntimeAnnotationReader;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.RuntimeTypeInfoSet;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.*;
import javax.xml.bind.*;
import javax.xml.namespace.QName;
import javax.xml.transform.Result;

// Referenced classes of package com.sun.xml.bind.api:
//            Utils, TypeReference, Bridge, BridgeContext, 
//            RawAccessor

public abstract class JAXBRIContext extends JAXBContext
{

    protected JAXBRIContext()
    {
    }

    public static JAXBRIContext newInstance(Class classes[], Collection typeRefs, Map subclassReplacements, String defaultNamespaceRemap, boolean c14nSupport, RuntimeAnnotationReader ar)
        throws JAXBException
    {
        return newInstance(classes, typeRefs, subclassReplacements, defaultNamespaceRemap, c14nSupport, ar, false, false, false, false);
    }

    public static JAXBRIContext newInstance(Class classes[], Collection typeRefs, Map subclassReplacements, String defaultNamespaceRemap, boolean c14nSupport, RuntimeAnnotationReader ar, boolean xmlAccessorFactorySupport, boolean allNillable, 
            boolean retainPropertyInfo, boolean supressAccessorWarnings)
        throws JAXBException
    {
        Map properties = new HashMap();
        if(typeRefs != null)
            properties.put("com.sun.xml.bind.typeReferences", typeRefs);
        if(subclassReplacements != null)
            properties.put("com.sun.xml.bind.subclassReplacements", subclassReplacements);
        if(defaultNamespaceRemap != null)
            properties.put("com.sun.xml.bind.defaultNamespaceRemap", defaultNamespaceRemap);
        if(ar != null)
            properties.put(ANNOTATION_READER, ar);
        properties.put("com.sun.xml.bind.c14n", Boolean.valueOf(c14nSupport));
        properties.put("com.sun.xml.bind.XmlAccessorFactory", Boolean.valueOf(xmlAccessorFactorySupport));
        properties.put("com.sun.xml.bind.treatEverythingNillable", Boolean.valueOf(allNillable));
        properties.put("retainReferenceToInfo", Boolean.valueOf(retainPropertyInfo));
        properties.put("supressAccessorWarnings", Boolean.valueOf(supressAccessorWarnings));
        return (JAXBRIContext)ContextFactory.createContext(classes, properties);
    }

    /**
     * @deprecated Method newInstance is deprecated
     */

    public static JAXBRIContext newInstance(Class classes[], Collection typeRefs, String defaultNamespaceRemap, boolean c14nSupport)
        throws JAXBException
    {
        return newInstance(classes, typeRefs, Collections.emptyMap(), defaultNamespaceRemap, c14nSupport, null);
    }

    public abstract boolean hasSwaRef();

    public abstract QName getElementName(Object obj)
        throws JAXBException;

    public abstract QName getElementName(Class class1)
        throws JAXBException;

    public abstract Bridge createBridge(TypeReference typereference);

    public abstract BridgeContext createBridgeContext();

    public abstract RawAccessor getElementPropertyAccessor(Class class1, String s, String s1)
        throws JAXBException;

    public abstract List getKnownNamespaceURIs();

    public abstract void generateSchema(SchemaOutputResolver schemaoutputresolver)
        throws IOException;

    public abstract QName getTypeName(TypeReference typereference);

    public abstract String getBuildId();

    public abstract void generateEpisode(Result result);

    public abstract RuntimeTypeInfoSet getRuntimeTypeInfoSet();

    public static String mangleNameToVariableName(String localName)
    {
        return NameConverter.standard.toVariableName(localName);
    }

    public static String mangleNameToClassName(String localName)
    {
        return NameConverter.standard.toClassName(localName);
    }

    public static String mangleNameToPropertyName(String localName)
    {
        return NameConverter.standard.toPropertyName(localName);
    }

    public static Type getBaseType(Type type, Class baseType)
    {
        return (Type)Utils.REFLECTION_NAVIGATOR.getBaseClass(type, baseType);
    }

    public static final String DEFAULT_NAMESPACE_REMAP = "com.sun.xml.bind.defaultNamespaceRemap";
    public static final String TYPE_REFERENCES = "com.sun.xml.bind.typeReferences";
    public static final String CANONICALIZATION_SUPPORT = "com.sun.xml.bind.c14n";
    public static final String TREAT_EVERYTHING_NILLABLE = "com.sun.xml.bind.treatEverythingNillable";
    public static final String ANNOTATION_READER = com/sun/xml/bind/v2/model/annotation/RuntimeAnnotationReader.getName();
    public static final String ENABLE_XOP = "com.sun.xml.bind.XOP";
    public static final String SUBCLASS_REPLACEMENTS = "com.sun.xml.bind.subclassReplacements";
    public static final String XMLACCESSORFACTORY_SUPPORT = "com.sun.xml.bind.XmlAccessorFactory";
    public static final String RETAIN_REFERENCE_TO_INFO = "retainReferenceToInfo";
    public static final String SUPRESS_ACCESSOR_WARNINGS = "supressAccessorWarnings";
    public static final String IMPROVED_XSI_TYPE_HANDLING = "com.sun.xml.bind.improvedXsiTypeHandling";
    public static final String DISABLE_XML_SECURITY = "com.sun.xml.bind.disableXmlSecurity";
    public static final String BACKUP_WITH_PARENT_NAMESPACE = "com.sun.xml.bind.backupWithParentNamespace";

}
