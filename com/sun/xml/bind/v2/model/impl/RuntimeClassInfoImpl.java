// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RuntimeClassInfoImpl.java

package com.sun.xml.bind.v2.model.impl;

import com.sun.xml.bind.*;
import com.sun.xml.bind.annotation.XmlLocation;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.ClassFactory;
import com.sun.xml.bind.v2.model.annotation.AnnotationReader;
import com.sun.xml.bind.v2.model.annotation.Locatable;
import com.sun.xml.bind.v2.model.core.*;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.*;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.reflect.TransducedAccessor;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.Iterator;
import java.util.List;
import javax.xml.bind.JAXBException;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.model.impl:
//            ClassInfoImpl, RuntimeModelBuilder, RuntimeReferencePropertyInfoImpl, RuntimeAttributePropertyInfoImpl, 
//            RuntimeValuePropertyInfoImpl, RuntimeElementPropertyInfoImpl, RuntimeMapPropertyInfoImpl, Messages, 
//            ModelBuilder, PropertySeed, ReferencePropertyInfoImpl, AttributePropertyInfoImpl, 
//            ValuePropertyInfoImpl, ElementPropertyInfoImpl, MapPropertyInfoImpl

class RuntimeClassInfoImpl extends ClassInfoImpl
    implements RuntimeClassInfo, RuntimeElement
{
    private static final class TransducerImpl
        implements Transducer
    {

        public boolean useNamespace()
        {
            return xacc.useNamespace();
        }

        public void declareNamespace(Object bean, XMLSerializer w)
            throws AccessorException
        {
            try
            {
                xacc.declareNamespace(bean, w);
            }
            catch(SAXException e)
            {
                throw new AccessorException(e);
            }
        }

        public CharSequence print(Object o)
            throws AccessorException
        {
            try
            {
                CharSequence value = xacc.print(o);
                if(value == null)
                    throw new AccessorException(Messages.THERE_MUST_BE_VALUE_IN_XMLVALUE.format(new Object[] {
                        o
                    }));
                else
                    return value;
            }
            catch(SAXException e)
            {
                throw new AccessorException(e);
            }
        }

        public Object parse(CharSequence lexical)
            throws AccessorException, SAXException
        {
            UnmarshallingContext ctxt = UnmarshallingContext.getInstance();
            Object inst;
            if(ctxt != null)
                inst = ctxt.createInstance(ownerClass);
            else
                inst = ClassFactory.create(ownerClass);
            xacc.parse(inst, lexical);
            return inst;
        }

        public void writeText(XMLSerializer w, Object o, String fieldName)
            throws IOException, SAXException, XMLStreamException, AccessorException
        {
            if(!xacc.hasValue(o))
            {
                throw new AccessorException(Messages.THERE_MUST_BE_VALUE_IN_XMLVALUE.format(new Object[] {
                    o
                }));
            } else
            {
                xacc.writeText(w, o, fieldName);
                return;
            }
        }

        public void writeLeafElement(XMLSerializer w, Name tagName, Object o, String fieldName)
            throws IOException, SAXException, XMLStreamException, AccessorException
        {
            if(!xacc.hasValue(o))
            {
                throw new AccessorException(Messages.THERE_MUST_BE_VALUE_IN_XMLVALUE.format(new Object[] {
                    o
                }));
            } else
            {
                xacc.writeLeafElement(w, tagName, o, fieldName);
                return;
            }
        }

        public QName getTypeName(Object instance)
        {
            return null;
        }

        private final TransducedAccessor xacc;
        private final Class ownerClass;

        public TransducerImpl(Class ownerClass, TransducedAccessor xacc)
        {
            this.xacc = xacc;
            this.ownerClass = ownerClass;
        }
    }

    static final class RuntimePropertySeed
        implements PropertySeed
    {

        public String getName()
        {
            return core.getName();
        }

        public Annotation readAnnotation(Class annotationType)
        {
            return core.readAnnotation(annotationType);
        }

        public boolean hasAnnotation(Class annotationType)
        {
            return core.hasAnnotation(annotationType);
        }

        public Type getRawType()
        {
            return (Type)core.getRawType();
        }

        public Location getLocation()
        {
            return core.getLocation();
        }

        public Locatable getUpstream()
        {
            return core.getUpstream();
        }

        public Accessor getAccessor()
        {
            return acc;
        }

        public volatile Object getRawType()
        {
            return getRawType();
        }

        private final Accessor acc;
        private final PropertySeed core;

        public RuntimePropertySeed(PropertySeed core, Accessor acc)
        {
            this.core = core;
            this.acc = acc;
        }
    }


    public RuntimeClassInfoImpl(RuntimeModelBuilder modelBuilder, Locatable upstream, Class clazz)
    {
        super(modelBuilder, upstream, clazz);
        supressAccessorWarnings = false;
        computedTransducer = false;
        xducer = null;
        accessorFactory = createAccessorFactory(clazz);
    }

    protected AccessorFactory createAccessorFactory(Class clazz)
    {
        AccessorFactory accFactory = null;
        JAXBContextImpl context = ((RuntimeModelBuilder)builder).context;
        if(context != null)
        {
            supressAccessorWarnings = context.supressAccessorWarnings;
            if(context.xmlAccessorFactorySupport)
            {
                XmlAccessorFactory factoryAnn = findXmlAccessorFactoryAnnotation(clazz);
                if(factoryAnn != null)
                    try
                    {
                        accFactory = (AccessorFactory)factoryAnn.value().newInstance();
                    }
                    catch(InstantiationException e)
                    {
                        builder.reportError(new IllegalAnnotationException(Messages.ACCESSORFACTORY_INSTANTIATION_EXCEPTION.format(new Object[] {
                            factoryAnn.getClass().getName(), nav().getClassName(clazz)
                        }), this));
                    }
                    catch(IllegalAccessException e)
                    {
                        builder.reportError(new IllegalAnnotationException(Messages.ACCESSORFACTORY_ACCESS_EXCEPTION.format(new Object[] {
                            factoryAnn.getClass().getName(), nav().getClassName(clazz)
                        }), this));
                    }
            }
        }
        if(accFactory == null)
            accFactory = AccessorFactoryImpl.getInstance();
        return accFactory;
    }

    protected XmlAccessorFactory findXmlAccessorFactoryAnnotation(Class clazz)
    {
        XmlAccessorFactory factoryAnn = (XmlAccessorFactory)reader().getClassAnnotation(com/sun/xml/bind/XmlAccessorFactory, clazz, this);
        if(factoryAnn == null)
            factoryAnn = (XmlAccessorFactory)reader().getPackageAnnotation(com/sun/xml/bind/XmlAccessorFactory, clazz, this);
        return factoryAnn;
    }

    public Method getFactoryMethod()
    {
        return super.getFactoryMethod();
    }

    public final RuntimeClassInfoImpl getBaseClass()
    {
        return (RuntimeClassInfoImpl)super.getBaseClass();
    }

    protected ReferencePropertyInfoImpl createReferenceProperty(PropertySeed seed)
    {
        return new RuntimeReferencePropertyInfoImpl(this, seed);
    }

    protected AttributePropertyInfoImpl createAttributeProperty(PropertySeed seed)
    {
        return new RuntimeAttributePropertyInfoImpl(this, seed);
    }

    protected ValuePropertyInfoImpl createValueProperty(PropertySeed seed)
    {
        return new RuntimeValuePropertyInfoImpl(this, seed);
    }

    protected ElementPropertyInfoImpl createElementProperty(PropertySeed seed)
    {
        return new RuntimeElementPropertyInfoImpl(this, seed);
    }

    protected MapPropertyInfoImpl createMapProperty(PropertySeed seed)
    {
        return new RuntimeMapPropertyInfoImpl(this, seed);
    }

    public List getProperties()
    {
        return super.getProperties();
    }

    public RuntimePropertyInfo getProperty(String name)
    {
        return (RuntimePropertyInfo)super.getProperty(name);
    }

    public void link()
    {
        getTransducer();
        super.link();
    }

    public Accessor getAttributeWildcard()
    {
        for(RuntimeClassInfoImpl c = this; c != null; c = c.getBaseClass())
            if(c.attributeWildcard != null)
            {
                if(c.attributeWildcardAccessor == null)
                    c.attributeWildcardAccessor = c.createAttributeWildcardAccessor();
                return c.attributeWildcardAccessor;
            }

        return null;
    }

    public Transducer getTransducer()
    {
        if(!computedTransducer)
        {
            computedTransducer = true;
            xducer = calcTransducer();
        }
        return xducer;
    }

    private Transducer calcTransducer()
    {
        RuntimeValuePropertyInfo valuep = null;
        if(hasAttributeWildcard())
            return null;
        for(RuntimeClassInfoImpl ci = this; ci != null; ci = ci.getBaseClass())
        {
            for(Iterator iterator = ci.getProperties().iterator(); iterator.hasNext();)
            {
                RuntimePropertyInfo pi = (RuntimePropertyInfo)iterator.next();
                if(pi.kind() == PropertyKind.VALUE)
                    valuep = (RuntimeValuePropertyInfo)pi;
                else
                    return null;
            }

        }

        if(valuep == null)
            return null;
        if(!valuep.getTarget().isSimpleType())
            return null;
        else
            return new TransducerImpl((Class)getClazz(), TransducedAccessor.get(((RuntimeModelBuilder)builder).context, valuep));
    }

    private Accessor createAttributeWildcardAccessor()
    {
        if(!$assertionsDisabled && attributeWildcard == null)
            throw new AssertionError();
        else
            return ((RuntimePropertySeed)attributeWildcard).getAccessor();
    }

    protected RuntimePropertySeed createFieldSeed(Field field)
    {
        boolean readOnly = Modifier.isStatic(field.getModifiers());
        Accessor acc;
        try
        {
            if(supressAccessorWarnings)
                acc = ((InternalAccessorFactory)accessorFactory).createFieldAccessor((Class)clazz, field, readOnly, supressAccessorWarnings);
            else
                acc = accessorFactory.createFieldAccessor((Class)clazz, field, readOnly);
        }
        catch(JAXBException e)
        {
            builder.reportError(new IllegalAnnotationException(Messages.CUSTOM_ACCESSORFACTORY_FIELD_ERROR.format(new Object[] {
                nav().getClassName(clazz), e.toString()
            }), this));
            acc = Accessor.getErrorInstance();
        }
        return new RuntimePropertySeed(super.createFieldSeed(field), acc);
    }

    public RuntimePropertySeed createAccessorSeed(Method getter, Method setter)
    {
        Accessor acc;
        try
        {
            acc = accessorFactory.createPropertyAccessor((Class)clazz, getter, setter);
        }
        catch(JAXBException e)
        {
            builder.reportError(new IllegalAnnotationException(Messages.CUSTOM_ACCESSORFACTORY_PROPERTY_ERROR.format(new Object[] {
                nav().getClassName(clazz), e.toString()
            }), this));
            acc = Accessor.getErrorInstance();
        }
        return new RuntimePropertySeed(super.createAccessorSeed(getter, setter), acc);
    }

    protected void checkFieldXmlLocation(Field f)
    {
        if(reader().hasFieldAnnotation(com/sun/xml/bind/annotation/XmlLocation, f))
            xmlLocationAccessor = new com.sun.xml.bind.v2.runtime.reflect.Accessor.FieldReflection(f);
    }

    public Accessor getLocatorField()
    {
        return xmlLocationAccessor;
    }

    public volatile PropertySeed createAccessorSeed(Object obj, Object obj1)
    {
        return createAccessorSeed((Method)obj, (Method)obj1);
    }

    protected volatile PropertySeed createFieldSeed(Object obj)
    {
        return createFieldSeed((Field)obj);
    }

    protected volatile void checkFieldXmlLocation(Object obj)
    {
        checkFieldXmlLocation((Field)obj);
    }

    public volatile PropertyInfo getProperty(String s)
    {
        return getProperty(s);
    }

    public volatile ClassInfoImpl getBaseClass()
    {
        return getBaseClass();
    }

    public volatile ClassInfo getBaseClass()
    {
        return getBaseClass();
    }

    public volatile RuntimeClassInfo getBaseClass()
    {
        return getBaseClass();
    }

    private Accessor xmlLocationAccessor;
    private AccessorFactory accessorFactory;
    private boolean supressAccessorWarnings;
    private Accessor attributeWildcardAccessor;
    private boolean computedTransducer;
    private Transducer xducer;
    static final boolean $assertionsDisabled = !com/sun/xml/bind/v2/model/impl/RuntimeClassInfoImpl.desiredAssertionStatus();

}
