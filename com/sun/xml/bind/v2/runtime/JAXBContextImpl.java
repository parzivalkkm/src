// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JAXBContextImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.istack.Pool;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.api.Bridge;
import com.sun.xml.bind.api.BridgeContext;
import com.sun.xml.bind.api.CompositeStructure;
import com.sun.xml.bind.api.ErrorListener;
import com.sun.xml.bind.api.JAXBRIContext;
import com.sun.xml.bind.api.RawAccessor;
import com.sun.xml.bind.api.TypeReference;
import com.sun.xml.bind.unmarshaller.DOMScanner;
import com.sun.xml.bind.util.Which;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.model.annotation.RuntimeAnnotationReader;
import com.sun.xml.bind.v2.model.annotation.RuntimeInlineAnnotationReader;
import com.sun.xml.bind.v2.model.core.Adapter;
import com.sun.xml.bind.v2.model.core.NonElement;
import com.sun.xml.bind.v2.model.core.Ref;
import com.sun.xml.bind.v2.model.impl.RuntimeBuiltinLeafInfoImpl;
import com.sun.xml.bind.v2.model.impl.RuntimeModelBuilder;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.RuntimeArrayInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeBuiltinLeafInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeClassInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeElementInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeEnumLeafInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeLeafInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeTypeInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimeTypeInfoSet;
import com.sun.xml.bind.v2.runtime.output.Encoded;
import com.sun.xml.bind.v2.runtime.property.AttributeProperty;
import com.sun.xml.bind.v2.runtime.property.Property;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.TransducedAccessor;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.TagName;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallerImpl;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import com.sun.xml.bind.v2.schemagen.XmlSchemaGenerator;
import com.sun.xml.bind.v2.util.EditDistance;
import com.sun.xml.bind.v2.util.QNameMap;
import com.sun.xml.bind.v2.util.XmlFactory;
import com.sun.xml.txw2.output.ResultFactory;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.xml.bind.Binder;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.JAXBIntrospector;
import javax.xml.bind.Marshaller;
import javax.xml.bind.SchemaOutputResolver;
import javax.xml.bind.Unmarshaller;
import javax.xml.bind.Validator;
import javax.xml.bind.annotation.XmlAttachmentRef;
import javax.xml.bind.annotation.XmlList;
import javax.xml.bind.annotation.XmlSchema;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.sax.SAXTransformerFactory;
import javax.xml.transform.sax.TransformerHandler;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            NameBuilder, LeafBeanInfoImpl, ElementBeanInfoImpl, CompositeStructureBeanInfo, 
//            JaxBeanInfo, SwaRefAdapter, BridgeImpl, ValueListBeanInfoImpl, 
//            BridgeAdapter, IllegalAnnotationsException, ClassBeanInfoImpl, ArrayBeanInfoImpl, 
//            AnyTypeBeanInfo, MarshallerImpl, BinderImpl, BridgeContextImpl, 
//            Name, InternalBridge, RuntimeUtil, Messages, 
//            NameList

public final class JAXBContextImpl extends JAXBRIContext
{
    public static class JAXBContextBuilder
    {

        public JAXBContextBuilder setRetainPropertyInfo(boolean val)
        {
            retainPropertyInfo = val;
            return this;
        }

        public JAXBContextBuilder setSupressAccessorWarnings(boolean val)
        {
            supressAccessorWarnings = val;
            return this;
        }

        public JAXBContextBuilder setC14NSupport(boolean val)
        {
            c14nSupport = val;
            return this;
        }

        public JAXBContextBuilder setXmlAccessorFactorySupport(boolean val)
        {
            xmlAccessorFactorySupport = val;
            return this;
        }

        public JAXBContextBuilder setDefaultNsUri(String val)
        {
            defaultNsUri = val;
            return this;
        }

        public JAXBContextBuilder setAllNillable(boolean val)
        {
            allNillable = val;
            return this;
        }

        public JAXBContextBuilder setClasses(Class val[])
        {
            classes = val;
            return this;
        }

        public JAXBContextBuilder setAnnotationReader(RuntimeAnnotationReader val)
        {
            annotationReader = val;
            return this;
        }

        public JAXBContextBuilder setSubclassReplacements(Map val)
        {
            subclassReplacements = val;
            return this;
        }

        public JAXBContextBuilder setTypeRefs(Collection val)
        {
            typeRefs = val;
            return this;
        }

        public JAXBContextBuilder setImprovedXsiTypeHandling(boolean val)
        {
            improvedXsiTypeHandling = val;
            return this;
        }

        public JAXBContextBuilder setDisableSecurityProcessing(boolean val)
        {
            disableSecurityProcessing = val;
            return this;
        }

        public JAXBContextBuilder setBackupWithParentNamespace(Boolean backupWithParentNamespace)
        {
            this.backupWithParentNamespace = backupWithParentNamespace;
            return this;
        }

        public JAXBContextImpl build()
            throws JAXBException
        {
            if(defaultNsUri == null)
                defaultNsUri = "";
            if(subclassReplacements == null)
                subclassReplacements = Collections.emptyMap();
            if(annotationReader == null)
                annotationReader = new RuntimeInlineAnnotationReader();
            if(typeRefs == null)
                typeRefs = Collections.emptyList();
            return new JAXBContextImpl(this);
        }

        private boolean retainPropertyInfo;
        private boolean supressAccessorWarnings;
        private String defaultNsUri;
        private RuntimeAnnotationReader annotationReader;
        private Map subclassReplacements;
        private boolean c14nSupport;
        private Class classes[];
        private Collection typeRefs;
        private boolean xmlAccessorFactorySupport;
        private boolean allNillable;
        private boolean improvedXsiTypeHandling;
        private boolean disableSecurityProcessing;
        private Boolean backupWithParentNamespace;














        public JAXBContextBuilder()
        {
            retainPropertyInfo = false;
            supressAccessorWarnings = false;
            defaultNsUri = "";
            annotationReader = new RuntimeInlineAnnotationReader();
            subclassReplacements = Collections.emptyMap();
            c14nSupport = false;
            xmlAccessorFactorySupport = false;
            improvedXsiTypeHandling = true;
            disableSecurityProcessing = true;
            backupWithParentNamespace = null;
        }

        public JAXBContextBuilder(JAXBContextImpl baseImpl)
        {
            retainPropertyInfo = false;
            supressAccessorWarnings = false;
            defaultNsUri = "";
            annotationReader = new RuntimeInlineAnnotationReader();
            subclassReplacements = Collections.emptyMap();
            c14nSupport = false;
            xmlAccessorFactorySupport = false;
            improvedXsiTypeHandling = true;
            disableSecurityProcessing = true;
            backupWithParentNamespace = null;
            supressAccessorWarnings = baseImpl.supressAccessorWarnings;
            retainPropertyInfo = baseImpl.retainPropertyInfo;
            defaultNsUri = baseImpl.defaultNsUri;
            annotationReader = baseImpl.annotationReader;
            subclassReplacements = baseImpl.subclassReplacements;
            c14nSupport = baseImpl.c14nSupport;
            classes = baseImpl.classes;
            typeRefs = baseImpl.bridges.keySet();
            xmlAccessorFactorySupport = baseImpl.xmlAccessorFactorySupport;
            allNillable = baseImpl.allNillable;
            disableSecurityProcessing = baseImpl.disableSecurityProcessing;
            backupWithParentNamespace = baseImpl.backupWithParentNamespace;
        }
    }


    public Set getXmlNsSet()
    {
        return xmlNsSet;
    }

    private JAXBContextImpl(JAXBContextBuilder builder)
        throws JAXBException
    {
        bridges = new LinkedHashMap();
        rootMap = new QNameMap();
        typeMap = new HashMap();
        beanInfoMap = new LinkedHashMap();
        beanInfos = new LinkedHashMap();
        elements = new LinkedHashMap();
        marshallerPool = new com.sun.istack.Pool.Impl() {

            protected Marshaller create()
            {
                return createMarshaller();
            }

            protected volatile Object create()
            {
                return create();
            }

            final JAXBContextImpl this$0;

            
            {
                this.this$0 = JAXBContextImpl.this;
                super();
            }
        }
;
        unmarshallerPool = new com.sun.istack.Pool.Impl() {

            protected Unmarshaller create()
            {
                return createUnmarshaller();
            }

            protected volatile Object create()
            {
                return create();
            }

            final JAXBContextImpl this$0;

            
            {
                this.this$0 = JAXBContextImpl.this;
                super();
            }
        }
;
        nameBuilder = new NameBuilder();
        xmlNsSet = null;
        backupWithParentNamespace = null;
        defaultNsUri = builder.defaultNsUri;
        retainPropertyInfo = builder.retainPropertyInfo;
        annotationReader = builder.annotationReader;
        subclassReplacements = builder.subclassReplacements;
        c14nSupport = builder.c14nSupport;
        classes = builder.classes;
        xmlAccessorFactorySupport = builder.xmlAccessorFactorySupport;
        allNillable = builder.allNillable;
        supressAccessorWarnings = builder.supressAccessorWarnings;
        improvedXsiTypeHandling = builder.improvedXsiTypeHandling;
        disableSecurityProcessing = builder.disableSecurityProcessing;
        backupWithParentNamespace = builder.backupWithParentNamespace;
        Collection typeRefs = builder.typeRefs;
        boolean fastB;
        try
        {
            fastB = Boolean.getBoolean((new StringBuilder()).append(com/sun/xml/bind/v2/runtime/JAXBContextImpl.getName()).append(".fastBoot").toString());
        }
        catch(SecurityException e)
        {
            fastB = false;
        }
        fastBoot = fastB;
        RuntimeTypeInfoSet typeSet = getTypeInfoSet();
        elements.put(null, new LinkedHashMap());
        for(Iterator iterator = RuntimeBuiltinLeafInfoImpl.builtinBeanInfos.iterator(); iterator.hasNext();)
        {
            RuntimeBuiltinLeafInfo leaf = (RuntimeBuiltinLeafInfo)iterator.next();
            LeafBeanInfoImpl bi = new LeafBeanInfoImpl(this, leaf);
            beanInfoMap.put(leaf.getClazz(), bi);
            Iterator iterator3 = bi.getTypeNames().iterator();
            while(iterator3.hasNext()) 
            {
                QName t = (QName)iterator3.next();
                typeMap.put(t, bi);
            }
        }

        Navigator nav = typeSet.enums().values().iterator();
        do
        {
            if(!nav.hasNext())
                break;
            RuntimeEnumLeafInfo e = (RuntimeEnumLeafInfo)nav.next();
            JaxBeanInfo bi = getOrCreate(e);
            QName qn;
            for(Iterator iterator4 = bi.getTypeNames().iterator(); iterator4.hasNext(); typeMap.put(qn, bi))
                qn = (QName)iterator4.next();

            if(e.isElement())
                rootMap.put(e.getElementName(), bi);
        } while(true);
        for(nav = typeSet.arrays().values().iterator(); nav.hasNext();)
        {
            RuntimeArrayInfo a = (RuntimeArrayInfo)nav.next();
            JaxBeanInfo ai = getOrCreate(a);
            Iterator iterator5 = ai.getTypeNames().iterator();
            while(iterator5.hasNext()) 
            {
                QName qn = (QName)iterator5.next();
                typeMap.put(qn, ai);
            }
        }

        for(nav = typeSet.beans().entrySet().iterator(); nav.hasNext();)
        {
            java.util.Map.Entry e = (java.util.Map.Entry)nav.next();
            ClassBeanInfoImpl bi = getOrCreate((RuntimeClassInfo)e.getValue());
            XmlSchema xs = (XmlSchema)annotationReader.getPackageAnnotation(javax/xml/bind/annotation/XmlSchema, e.getKey(), null);
            if(xs != null && xs.xmlns() != null && xs.xmlns().length > 0)
            {
                if(xmlNsSet == null)
                    xmlNsSet = new HashSet();
                xmlNsSet.addAll(Arrays.asList(xs.xmlns()));
            }
            if(bi.isElement())
                rootMap.put(((RuntimeClassInfo)e.getValue()).getElementName(), bi);
            Iterator iterator6 = bi.getTypeNames().iterator();
            while(iterator6.hasNext()) 
            {
                QName qn = (QName)iterator6.next();
                typeMap.put(qn, bi);
            }
        }

        RuntimeElementInfo n;
        ElementBeanInfoImpl bi;
        Map m;
        for(nav = typeSet.getAllElements().iterator(); nav.hasNext(); m.put(n.getElementName(), bi))
        {
            n = (RuntimeElementInfo)nav.next();
            bi = getOrCreate(n);
            if(n.getScope() == null)
                rootMap.put(n.getElementName(), bi);
            RuntimeClassInfo scope = n.getScope();
            Class scopeClazz = scope != null ? (Class)scope.getClazz() : null;
            m = (Map)elements.get(scopeClazz);
            if(m == null)
            {
                m = new LinkedHashMap();
                elements.put(scopeClazz, m);
            }
        }

        beanInfoMap.put(javax/xml/bind/JAXBElement, new ElementBeanInfoImpl(this));
        beanInfoMap.put(com/sun/xml/bind/api/CompositeStructure, new CompositeStructureBeanInfo(this));
        getOrCreate(typeSet.getAnyTypeInfo());
        JaxBeanInfo bi;
        for(nav = beanInfos.values().iterator(); nav.hasNext(); bi.link(this))
            bi = (JaxBeanInfo)nav.next();

        java.util.Map.Entry e;
        for(nav = RuntimeUtil.primitiveToBox.entrySet().iterator(); nav.hasNext(); beanInfoMap.put(e.getKey(), beanInfoMap.get(e.getValue())))
            e = (java.util.Map.Entry)nav.next();

        nav = typeSet.getNavigator();
        TypeReference tr;
        InternalBridge bridge;
        for(Iterator iterator1 = typeRefs.iterator(); iterator1.hasNext(); bridges.put(tr, bridge))
        {
            tr = (TypeReference)iterator1.next();
            XmlJavaTypeAdapter xjta = (XmlJavaTypeAdapter)tr.get(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter);
            Adapter a = null;
            XmlList xl = (XmlList)tr.get(javax/xml/bind/annotation/XmlList);
            Class erasedType = (Class)nav.erasure(tr.type);
            if(xjta != null)
                a = new Adapter(xjta.value(), nav);
            if(tr.get(javax/xml/bind/annotation/XmlAttachmentRef) != null)
            {
                a = new Adapter(com/sun/xml/bind/v2/runtime/SwaRefAdapter, nav);
                hasSwaRef = true;
            }
            if(a != null)
                erasedType = (Class)nav.erasure(a.defaultType);
            Name name = nameBuilder.createElementName(tr.tagName);
            if(xl == null)
                bridge = new BridgeImpl(this, name, getBeanInfo(erasedType, true), tr);
            else
                bridge = new BridgeImpl(this, name, new ValueListBeanInfoImpl(this, erasedType), tr);
            if(a != null)
                bridge = new BridgeAdapter(bridge, (Class)a.adapterType);
        }

        nameList = nameBuilder.conclude();
        JaxBeanInfo bi;
        for(Iterator iterator2 = beanInfos.values().iterator(); iterator2.hasNext(); bi.wrapUp())
            bi = (JaxBeanInfo)iterator2.next();

        nameBuilder = null;
        beanInfos = null;
    }

    public boolean hasSwaRef()
    {
        return hasSwaRef;
    }

    public RuntimeTypeInfoSet getRuntimeTypeInfoSet()
    {
        try
        {
            return getTypeInfoSet();
        }
        catch(IllegalAnnotationsException e)
        {
            throw new AssertionError(e);
        }
    }

    public RuntimeTypeInfoSet getTypeInfoSet()
        throws IllegalAnnotationsException
    {
        if(typeInfoSetCache != null)
        {
            RuntimeTypeInfoSet r = (RuntimeTypeInfoSet)typeInfoSetCache.get();
            if(r != null)
                return r;
        }
        RuntimeModelBuilder builder = new RuntimeModelBuilder(this, annotationReader, subclassReplacements, defaultNsUri);
        IllegalAnnotationsException.Builder errorHandler = new IllegalAnnotationsException.Builder();
        builder.setErrorHandler(errorHandler);
        Class aclass[] = classes;
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class c = aclass[j];
            if(c != com/sun/xml/bind/api/CompositeStructure)
                builder.getTypeInfo(new Ref(c));
        }

        hasSwaRef |= builder.hasSwaRef;
        RuntimeTypeInfoSet r = builder.link();
        errorHandler.check();
        if(!$assertionsDisabled && r == null)
        {
            throw new AssertionError("if no error was reported, the link must be a success");
        } else
        {
            typeInfoSetCache = new WeakReference(r);
            return r;
        }
    }

    public ElementBeanInfoImpl getElement(Class scope, QName name)
    {
        Map m = (Map)elements.get(scope);
        if(m != null)
        {
            ElementBeanInfoImpl bi = (ElementBeanInfoImpl)m.get(name);
            if(bi != null)
                return bi;
        }
        m = (Map)elements.get(null);
        return (ElementBeanInfoImpl)m.get(name);
    }

    private ElementBeanInfoImpl getOrCreate(RuntimeElementInfo rei)
    {
        JaxBeanInfo bi = (JaxBeanInfo)beanInfos.get(rei);
        if(bi != null)
            return (ElementBeanInfoImpl)bi;
        else
            return new ElementBeanInfoImpl(this, rei);
    }

    protected JaxBeanInfo getOrCreate(RuntimeEnumLeafInfo eli)
    {
        JaxBeanInfo bi = (JaxBeanInfo)beanInfos.get(eli);
        if(bi != null)
        {
            return bi;
        } else
        {
            bi = new LeafBeanInfoImpl(this, eli);
            beanInfoMap.put(bi.jaxbType, bi);
            return bi;
        }
    }

    protected ClassBeanInfoImpl getOrCreate(RuntimeClassInfo ci)
    {
        ClassBeanInfoImpl bi = (ClassBeanInfoImpl)beanInfos.get(ci);
        if(bi != null)
        {
            return bi;
        } else
        {
            bi = new ClassBeanInfoImpl(this, ci);
            beanInfoMap.put(bi.jaxbType, bi);
            return bi;
        }
    }

    protected JaxBeanInfo getOrCreate(RuntimeArrayInfo ai)
    {
        JaxBeanInfo abi = (JaxBeanInfo)beanInfos.get(ai);
        if(abi != null)
        {
            return abi;
        } else
        {
            abi = new ArrayBeanInfoImpl(this, ai);
            beanInfoMap.put(ai.getType(), abi);
            return abi;
        }
    }

    public JaxBeanInfo getOrCreate(RuntimeTypeInfo e)
    {
        if(e instanceof RuntimeElementInfo)
            return getOrCreate((RuntimeElementInfo)e);
        if(e instanceof RuntimeClassInfo)
            return getOrCreate((RuntimeClassInfo)e);
        if(e instanceof RuntimeLeafInfo)
        {
            JaxBeanInfo bi = (JaxBeanInfo)beanInfos.get(e);
            if(!$assertionsDisabled && bi == null)
                throw new AssertionError();
            else
                return bi;
        }
        if(e instanceof RuntimeArrayInfo)
            return getOrCreate((RuntimeArrayInfo)e);
        if(e.getType() == java/lang/Object)
        {
            JaxBeanInfo bi = (JaxBeanInfo)beanInfoMap.get(java/lang/Object);
            if(bi == null)
            {
                bi = new AnyTypeBeanInfo(this, e);
                beanInfoMap.put(java/lang/Object, bi);
            }
            return bi;
        } else
        {
            throw new IllegalArgumentException();
        }
    }

    public final JaxBeanInfo getBeanInfo(Object o)
    {
        for(Class c = o.getClass(); c != java/lang/Object; c = c.getSuperclass())
        {
            JaxBeanInfo bi = (JaxBeanInfo)beanInfoMap.get(c);
            if(bi != null)
                return bi;
        }

        if(o instanceof Element)
            return (JaxBeanInfo)beanInfoMap.get(java/lang/Object);
        Class aclass[] = o.getClass().getInterfaces();
        int i = aclass.length;
        for(int j = 0; j < i; j++)
        {
            Class c = aclass[j];
            JaxBeanInfo bi = (JaxBeanInfo)beanInfoMap.get(c);
            if(bi != null)
                return bi;
        }

        return null;
    }

    public final JaxBeanInfo getBeanInfo(Object o, boolean fatal)
        throws JAXBException
    {
        JaxBeanInfo bi = getBeanInfo(o);
        if(bi != null)
            return bi;
        if(fatal)
        {
            if(o instanceof Document)
                throw new JAXBException(Messages.ELEMENT_NEEDED_BUT_FOUND_DOCUMENT.format(new Object[] {
                    o.getClass()
                }));
            else
                throw new JAXBException(Messages.UNKNOWN_CLASS.format(new Object[] {
                    o.getClass()
                }));
        } else
        {
            return null;
        }
    }

    public final JaxBeanInfo getBeanInfo(Class clazz)
    {
        return (JaxBeanInfo)beanInfoMap.get(clazz);
    }

    public final JaxBeanInfo getBeanInfo(Class clazz, boolean fatal)
        throws JAXBException
    {
        JaxBeanInfo bi = getBeanInfo(clazz);
        if(bi != null)
            return bi;
        if(fatal)
            throw new JAXBException((new StringBuilder()).append(clazz.getName()).append(" is not known to this context").toString());
        else
            return null;
    }

    public final Loader selectRootLoader(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName tag)
    {
        JaxBeanInfo beanInfo = (JaxBeanInfo)rootMap.get(tag.uri, tag.local);
        if(beanInfo == null)
            return null;
        else
            return beanInfo.getLoader(this, true);
    }

    public JaxBeanInfo getGlobalType(QName name)
    {
        return (JaxBeanInfo)typeMap.get(name);
    }

    public String getNearestTypeName(QName name)
    {
        String all[] = new String[typeMap.size()];
        int i = 0;
        for(Iterator iterator = typeMap.keySet().iterator(); iterator.hasNext();)
        {
            QName qn = (QName)iterator.next();
            if(qn.getLocalPart().equals(name.getLocalPart()))
                return qn.toString();
            all[i++] = qn.toString();
        }

        String nearest = EditDistance.findNearest(name.toString(), all);
        if(EditDistance.editDistance(nearest, name.toString()) > 10)
            return null;
        else
            return nearest;
    }

    public Set getValidRootNames()
    {
        Set r = new TreeSet(QNAME_COMPARATOR);
        com.sun.xml.bind.v2.util.QNameMap.Entry e;
        for(Iterator iterator = rootMap.entrySet().iterator(); iterator.hasNext(); r.add(e.createQName()))
            e = (com.sun.xml.bind.v2.util.QNameMap.Entry)iterator.next();

        return r;
    }

    public synchronized Encoded[] getUTF8NameTable()
    {
        if(utf8nameTable == null)
        {
            Encoded x[] = new Encoded[nameList.localNames.length];
            for(int i = 0; i < x.length; i++)
            {
                Encoded e = new Encoded(nameList.localNames[i]);
                e.compact();
                x[i] = e;
            }

            utf8nameTable = x;
        }
        return utf8nameTable;
    }

    public int getNumberOfLocalNames()
    {
        return nameList.localNames.length;
    }

    public int getNumberOfElementNames()
    {
        return nameList.numberOfElementNames;
    }

    public int getNumberOfAttributeNames()
    {
        return nameList.numberOfAttributeNames;
    }

    static Transformer createTransformer(boolean disableSecureProcessing)
    {
        try
        {
            SAXTransformerFactory tf = (SAXTransformerFactory)XmlFactory.createTransformerFactory(disableSecureProcessing);
            return tf.newTransformer();
        }
        catch(TransformerConfigurationException e)
        {
            throw new Error(e);
        }
    }

    public static TransformerHandler createTransformerHandler(boolean disableSecureProcessing)
    {
        try
        {
            SAXTransformerFactory tf = (SAXTransformerFactory)XmlFactory.createTransformerFactory(disableSecureProcessing);
            return tf.newTransformerHandler();
        }
        catch(TransformerConfigurationException e)
        {
            throw new Error(e);
        }
    }

    static Document createDom(boolean disableSecurityProcessing)
    {
        /*<invalid signature>*/java.lang.Object local = com/sun/xml/bind/v2/runtime/JAXBContextImpl;
        JVM INSTR monitorenter ;
        if(db == null)
            try
            {
                DocumentBuilderFactory dbf = XmlFactory.createDocumentBuilderFactory(disableSecurityProcessing);
                db = dbf.newDocumentBuilder();
            }
            catch(ParserConfigurationException e)
            {
                throw new FactoryConfigurationError(e);
            }
        return db.newDocument();
        Exception exception;
        exception;
        throw exception;
    }

    public MarshallerImpl createMarshaller()
    {
        return new MarshallerImpl(this, null);
    }

    public UnmarshallerImpl createUnmarshaller()
    {
        return new UnmarshallerImpl(this, null);
    }

    public Validator createValidator()
    {
        throw new UnsupportedOperationException(Messages.NOT_IMPLEMENTED_IN_2_0.format(new Object[0]));
    }

    public JAXBIntrospector createJAXBIntrospector()
    {
        return new JAXBIntrospector() {

            public boolean isElement(Object object)
            {
                return getElementName(object) != null;
            }

            public QName getElementName(Object jaxbElement)
            {
                try
                {
                    return JAXBContextImpl.this.getElementName(jaxbElement);
                }
                catch(JAXBException e)
                {
                    return null;
                }
            }

            final JAXBContextImpl this$0;

            
            {
                this.this$0 = JAXBContextImpl.this;
                super();
            }
        }
;
    }

    private NonElement getXmlType(RuntimeTypeInfoSet tis, TypeReference tr)
    {
        if(tr == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            XmlJavaTypeAdapter xjta = (XmlJavaTypeAdapter)tr.get(javax/xml/bind/annotation/adapters/XmlJavaTypeAdapter);
            XmlList xl = (XmlList)tr.get(javax/xml/bind/annotation/XmlList);
            Ref ref = new Ref(annotationReader, tis.getNavigator(), tr.type, xjta, xl);
            return tis.getTypeInfo(ref);
        }
    }

    public void generateEpisode(Result output)
    {
        if(output == null)
        {
            throw new IllegalArgumentException();
        } else
        {
            createSchemaGenerator().writeEpisodeFile(ResultFactory.createSerializer(output));
            return;
        }
    }

    public void generateSchema(SchemaOutputResolver outputResolver)
        throws IOException
    {
        if(outputResolver == null)
            throw new IOException(Messages.NULL_OUTPUT_RESOLVER.format(new Object[0]));
        final SAXParseException e[] = new SAXParseException[1];
        final SAXParseException w[] = new SAXParseException[1];
        createSchemaGenerator().write(outputResolver, new ErrorListener() {

            public void error(SAXParseException exception)
            {
                e[0] = exception;
            }

            public void fatalError(SAXParseException exception)
            {
                e[0] = exception;
            }

            public void warning(SAXParseException exception)
            {
                w[0] = exception;
            }

            public void info(SAXParseException saxparseexception)
            {
            }

            final SAXParseException val$e[];
            final SAXParseException val$w[];
            final JAXBContextImpl this$0;

            
            {
                this.this$0 = JAXBContextImpl.this;
                e = asaxparseexception;
                w = asaxparseexception1;
                super();
            }
        }
);
        if(e[0] != null)
        {
            IOException x = new IOException(Messages.FAILED_TO_GENERATE_SCHEMA.format(new Object[0]));
            x.initCause(e[0]);
            throw x;
        }
        if(w[0] != null)
        {
            IOException x = new IOException(Messages.ERROR_PROCESSING_SCHEMA.format(new Object[0]));
            x.initCause(w[0]);
            throw x;
        } else
        {
            return;
        }
    }

    private XmlSchemaGenerator createSchemaGenerator()
    {
        RuntimeTypeInfoSet tis;
        try
        {
            tis = getTypeInfoSet();
        }
        catch(IllegalAnnotationsException e)
        {
            throw new AssertionError(e);
        }
        XmlSchemaGenerator xsdgen = new XmlSchemaGenerator(tis.getNavigator(), tis);
        Set rootTagNames = new HashSet();
        RuntimeElementInfo ei;
        for(Iterator iterator = tis.getAllElements().iterator(); iterator.hasNext(); rootTagNames.add(ei.getElementName()))
            ei = (RuntimeElementInfo)iterator.next();

        Iterator iterator1 = tis.beans().values().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            RuntimeClassInfo ci = (RuntimeClassInfo)iterator1.next();
            if(ci.isElement())
                rootTagNames.add(ci.asElement().getElementName());
        } while(true);
        iterator1 = bridges.keySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            TypeReference tr = (TypeReference)iterator1.next();
            if(!rootTagNames.contains(tr.tagName))
                if(tr.type == Void.TYPE || tr.type == java/lang/Void)
                    xsdgen.add(tr.tagName, false, null);
                else
                if(tr.type != com/sun/xml/bind/api/CompositeStructure)
                {
                    NonElement typeInfo = getXmlType(tis, tr);
                    xsdgen.add(tr.tagName, !tis.getNavigator().isPrimitive(tr.type), typeInfo);
                }
        } while(true);
        return xsdgen;
    }

    public QName getTypeName(TypeReference tr)
    {
        try
        {
            NonElement xt = getXmlType(getTypeInfoSet(), tr);
            if(xt == null)
                throw new IllegalArgumentException();
            else
                return xt.getTypeName();
        }
        catch(IllegalAnnotationsException e)
        {
            throw new AssertionError(e);
        }
    }

    public Binder createBinder(Class domType)
    {
        if(domType == org/w3c/dom/Node)
            return createBinder();
        else
            return super.createBinder(domType);
    }

    public Binder createBinder()
    {
        return new BinderImpl(this, new DOMScanner());
    }

    public QName getElementName(Object o)
        throws JAXBException
    {
        JaxBeanInfo bi = getBeanInfo(o, true);
        if(!bi.isElement())
            return null;
        else
            return new QName(bi.getElementNamespaceURI(o), bi.getElementLocalName(o));
    }

    public QName getElementName(Class o)
        throws JAXBException
    {
        JaxBeanInfo bi = getBeanInfo(o, true);
        if(!bi.isElement())
            return null;
        else
            return new QName(bi.getElementNamespaceURI(o), bi.getElementLocalName(o));
    }

    public Bridge createBridge(TypeReference ref)
    {
        return (Bridge)bridges.get(ref);
    }

    public BridgeContext createBridgeContext()
    {
        return new BridgeContextImpl(this);
    }

    public RawAccessor getElementPropertyAccessor(Class wrapperBean, String nsUri, String localName)
        throws JAXBException
    {
        JaxBeanInfo bi = getBeanInfo(wrapperBean, true);
        if(!(bi instanceof ClassBeanInfoImpl))
            throw new JAXBException((new StringBuilder()).append(wrapperBean).append(" is not a bean").toString());
        for(ClassBeanInfoImpl cb = (ClassBeanInfoImpl)bi; cb != null; cb = cb.superClazz)
        {
            Property aproperty[] = cb.properties;
            int i = aproperty.length;
            for(int j = 0; j < i; j++)
            {
                Property p = aproperty[j];
                final Accessor acc = p.getElementPropertyAccessor(nsUri, localName);
                if(acc != null)
                    return new RawAccessor() {

                        public Object get(Object bean)
                            throws AccessorException
                        {
                            return acc.getUnadapted(bean);
                        }

                        public void set(Object bean, Object value)
                            throws AccessorException
                        {
                            acc.setUnadapted(bean, value);
                        }

                        final Accessor val$acc;
                        final JAXBContextImpl this$0;

            
            {
                this.this$0 = JAXBContextImpl.this;
                acc = accessor;
                super();
            }
                    }
;
            }

        }

        throw new JAXBException((new StringBuilder()).append(new QName(nsUri, localName)).append(" is not a valid property on ").append(wrapperBean).toString());
    }

    public List getKnownNamespaceURIs()
    {
        return Arrays.asList(nameList.namespaceURIs);
    }

    public String getBuildId()
    {
        Package pkg = getClass().getPackage();
        if(pkg == null)
            return null;
        else
            return pkg.getImplementationVersion();
    }

    public String toString()
    {
        StringBuilder buf = new StringBuilder((new StringBuilder()).append(Which.which(getClass())).append(" Build-Id: ").append(getBuildId()).toString());
        buf.append("\nClasses known to this context:\n");
        Set names = new TreeSet();
        Class key;
        for(Iterator iterator = beanInfoMap.keySet().iterator(); iterator.hasNext(); names.add(key.getName()))
            key = (Class)iterator.next();

        String name;
        for(Iterator iterator1 = names.iterator(); iterator1.hasNext(); buf.append("  ").append(name).append('\n'))
            name = (String)iterator1.next();

        return buf.toString();
    }

    public String getXMIMEContentType(Object o)
    {
        JaxBeanInfo bi = getBeanInfo(o);
        if(!(bi instanceof ClassBeanInfoImpl))
            return null;
        ClassBeanInfoImpl cb = (ClassBeanInfoImpl)bi;
        Property aproperty[] = cb.properties;
        int i = aproperty.length;
        for(int j = 0; j < i; j++)
        {
            Property p = aproperty[j];
            if(!(p instanceof AttributeProperty))
                continue;
            AttributeProperty ap = (AttributeProperty)p;
            if(!ap.attName.equals("http://www.w3.org/2005/05/xmlmime", "contentType"))
                continue;
            try
            {
                return (String)ap.xacc.print(o);
            }
            catch(AccessorException e)
            {
                return null;
            }
            catch(SAXException e)
            {
                return null;
            }
            catch(ClassCastException e)
            {
                return null;
            }
        }

        return null;
    }

    public JAXBContextImpl createAugmented(Class clazz)
        throws JAXBException
    {
        Class newList[] = new Class[classes.length + 1];
        System.arraycopy(classes, 0, newList, 0, classes.length);
        newList[classes.length] = clazz;
        JAXBContextBuilder builder = new JAXBContextBuilder(this);
        builder.setClasses(newList);
        return builder.build();
    }

    public volatile Marshaller createMarshaller()
        throws JAXBException
    {
        return createMarshaller();
    }

    public volatile Unmarshaller createUnmarshaller()
        throws JAXBException
    {
        return createUnmarshaller();
    }


    private final Map bridges;
    private static DocumentBuilder db;
    private final QNameMap rootMap;
    private final HashMap typeMap;
    private final Map beanInfoMap;
    protected Map beanInfos;
    private final Map elements;
    public final Pool marshallerPool;
    public final Pool unmarshallerPool;
    public NameBuilder nameBuilder;
    public final NameList nameList;
    private final String defaultNsUri;
    private final Class classes[];
    protected final boolean c14nSupport;
    public final boolean xmlAccessorFactorySupport;
    public final boolean allNillable;
    public final boolean retainPropertyInfo;
    public final boolean supressAccessorWarnings;
    public final boolean improvedXsiTypeHandling;
    public final boolean disableSecurityProcessing;
    private WeakReference typeInfoSetCache;
    private RuntimeAnnotationReader annotationReader;
    private boolean hasSwaRef;
    private final Map subclassReplacements;
    public final boolean fastBoot;
    private Set xmlNsSet;
    public Boolean backupWithParentNamespace;
    private Encoded utf8nameTable[];
    private static final Comparator QNAME_COMPARATOR = new Comparator() {

        public int compare(QName lhs, QName rhs)
        {
            int r = lhs.getLocalPart().compareTo(rhs.getLocalPart());
            if(r != 0)
                return r;
            else
                return lhs.getNamespaceURI().compareTo(rhs.getNamespaceURI());
        }

        public volatile int compare(Object obj, Object obj1)
        {
            return compare((QName)obj, (QName)obj1);
        }

    }
;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/runtime/JAXBContextImpl.desiredAssertionStatus();






}
