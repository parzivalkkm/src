// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassBeanInfoImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.istack.FinalArrayList;
import com.sun.xml.bind.Util;
import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.ClassFactory;
import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.model.core.ID;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.RuntimeClassInfo;
import com.sun.xml.bind.v2.model.runtime.RuntimePropertyInfo;
import com.sun.xml.bind.v2.runtime.property.AttributeProperty;
import com.sun.xml.bind.v2.runtime.property.Property;
import com.sun.xml.bind.v2.runtime.property.PropertyFactory;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.StructureLoader;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import com.sun.xml.bind.v2.runtime.unmarshaller.XsiTypeLoader;
import java.io.IOException;
import java.lang.reflect.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.helpers.ValidationEventImpl;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.LocatorImpl;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            JaxBeanInfo, AttributeAccessor, JAXBContextImpl, XMLSerializer, 
//            NameBuilder, Name, Messages, Utils, 
//            Transducer

public final class ClassBeanInfoImpl extends JaxBeanInfo
    implements AttributeAccessor
{

    ClassBeanInfoImpl(JAXBContextImpl owner, RuntimeClassInfo ci)
    {
        super(owner, ci, (Class)ci.getClazz(), ci.getTypeName(), ci.isElement(), false, true);
        retainPropertyInfo = false;
        this.ci = ci;
        inheritedAttWildcard = ci.getAttributeWildcard();
        xducer = ci.getTransducer();
        factoryMethod = ci.getFactoryMethod();
        retainPropertyInfo = owner.retainPropertyInfo;
        if(factoryMethod != null)
        {
            int classMod = factoryMethod.getDeclaringClass().getModifiers();
            if(!Modifier.isPublic(classMod) || !Modifier.isPublic(factoryMethod.getModifiers()))
                try
                {
                    factoryMethod.setAccessible(true);
                }
                catch(SecurityException e)
                {
                    logger.log(Level.FINE, (new StringBuilder()).append("Unable to make the method of ").append(factoryMethod).append(" accessible").toString(), e);
                    throw e;
                }
        }
        if(ci.getBaseClass() == null)
            superClazz = null;
        else
            superClazz = owner.getOrCreate(ci.getBaseClass());
        if(superClazz != null && superClazz.xmlLocatorField != null)
            xmlLocatorField = superClazz.xmlLocatorField;
        else
            xmlLocatorField = ci.getLocatorField();
        Collection ps = ci.getProperties();
        properties = new Property[ps.size()];
        int idx = 0;
        boolean elementOnly = true;
        Property p;
        for(Iterator iterator = ps.iterator(); iterator.hasNext(); checkOverrideProperties(p))
        {
            RuntimePropertyInfo info = (RuntimePropertyInfo)iterator.next();
            p = PropertyFactory.create(owner, info);
            if(info.id() == ID.ID)
                idProperty = p;
            properties[idx++] = p;
            elementOnly &= info.elementOnlyContent();
        }

        hasElementOnlyContentModel(elementOnly);
        if(ci.isElement())
            tagName = owner.nameBuilder.createElementName(ci.getElementName());
        else
            tagName = null;
        setLifecycleFlags();
    }

    private void checkOverrideProperties(Property p)
    {
        ClassBeanInfoImpl bi = this;
        do
        {
            if((bi = bi.superClazz) == null)
                break;
            Property props[] = bi.properties;
            if(props == null)
                break;
            Property aproperty[] = props;
            int i = aproperty.length;
            int j = 0;
            while(j < i) 
            {
                Property superProperty = aproperty[j];
                if(superProperty != null)
                {
                    String spName = superProperty.getFieldName();
                    if(spName != null && spName.equals(p.getFieldName()))
                        superProperty.setHiddenByOverride(true);
                }
                j++;
            }
        } while(true);
    }

    protected void link(JAXBContextImpl grammar)
    {
        if(uriProperties != null)
            return;
        super.link(grammar);
        if(superClazz != null)
            superClazz.link(grammar);
        getLoader(grammar, true);
        if(superClazz != null)
        {
            if(idProperty == null)
                idProperty = superClazz.idProperty;
            if(!superClazz.hasElementOnlyContentModel())
                hasElementOnlyContentModel(false);
        }
        List attProps = new FinalArrayList();
        List uriProps = new FinalArrayList();
        for(ClassBeanInfoImpl bi = this; bi != null; bi = bi.superClazz)
        {
            for(int i = 0; i < bi.properties.length; i++)
            {
                Property p = bi.properties[i];
                if(p instanceof AttributeProperty)
                    attProps.add((AttributeProperty)p);
                if(p.hasSerializeURIAction())
                    uriProps.add(p);
            }

        }

        if(grammar.c14nSupport)
            Collections.sort(attProps);
        if(attProps.isEmpty())
            attributeProperties = EMPTY_PROPERTIES;
        else
            attributeProperties = (AttributeProperty[])attProps.toArray(new AttributeProperty[attProps.size()]);
        if(uriProps.isEmpty())
            uriProperties = EMPTY_PROPERTIES;
        else
            uriProperties = (Property[])uriProps.toArray(new Property[uriProps.size()]);
    }

    public void wrapUp()
    {
        Property aproperty[] = properties;
        int i = aproperty.length;
        for(int j = 0; j < i; j++)
        {
            Property p = aproperty[j];
            p.wrapUp();
        }

        ci = null;
        super.wrapUp();
    }

    public String getElementNamespaceURI(Object bean)
    {
        return tagName.nsUri;
    }

    public String getElementLocalName(Object bean)
    {
        return tagName.localName;
    }

    public Object createInstance(UnmarshallingContext context)
        throws IllegalAccessException, InvocationTargetException, InstantiationException, SAXException
    {
        Object bean = null;
        if(factoryMethod == null)
        {
            bean = ClassFactory.create0(jaxbType);
        } else
        {
            Object o = ClassFactory.create(factoryMethod);
            if(jaxbType.isInstance(o))
                bean = o;
            else
                throw new InstantiationException("The factory method didn't return a correct object");
        }
        if(xmlLocatorField != null)
            try
            {
                xmlLocatorField.set(bean, new LocatorImpl(context.getLocator()));
            }
            catch(AccessorException e)
            {
                context.handleError(e);
            }
        return bean;
    }

    public boolean reset(Object bean, UnmarshallingContext context)
        throws SAXException
    {
        try
        {
            if(superClazz != null)
                superClazz.reset(bean, context);
            Property aproperty[] = properties;
            int i = aproperty.length;
            for(int j = 0; j < i; j++)
            {
                Property p = aproperty[j];
                p.reset(bean);
            }

            return true;
        }
        catch(AccessorException e)
        {
            context.handleError(e);
        }
        return false;
    }

    public String getId(Object bean, XMLSerializer target)
        throws SAXException
    {
        if(idProperty != null)
            try
            {
                return idProperty.getIdValue(bean);
            }
            catch(AccessorException e)
            {
                target.reportError(null, e);
            }
        return null;
    }

    public void serializeRoot(Object bean, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        if(tagName == null)
        {
            Class beanClass = bean.getClass();
            String message;
            if(beanClass.isAnnotationPresent(javax/xml/bind/annotation/XmlRootElement))
                message = Messages.UNABLE_TO_MARSHAL_UNBOUND_CLASS.format(new Object[] {
                    beanClass.getName()
                });
            else
                message = Messages.UNABLE_TO_MARSHAL_NON_ELEMENT.format(new Object[] {
                    beanClass.getName()
                });
            target.reportError(new ValidationEventImpl(1, message, null, null));
        } else
        {
            target.startElement(tagName, bean);
            target.childAsSoleContent(bean, null);
            target.endElement();
            if(retainPropertyInfo)
                target.currentProperty.remove();
        }
    }

    public void serializeBody(Object bean, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        if(superClazz != null)
            superClazz.serializeBody(bean, target);
        try
        {
            Property aproperty[] = properties;
            int i = aproperty.length;
            for(int j = 0; j < i; j++)
            {
                Property p = aproperty[j];
                if(retainPropertyInfo)
                    target.currentProperty.set(p);
                boolean isThereAnOverridingProperty = p.isHiddenByOverride();
                if(!isThereAnOverridingProperty || bean.getClass().equals(jaxbType))
                    p.serializeBody(bean, target, null);
                else
                if(isThereAnOverridingProperty)
                {
                    Class beanClass = bean.getClass();
                    if(Utils.REFLECTION_NAVIGATOR.getDeclaredField(beanClass, p.getFieldName()) == null)
                        p.serializeBody(bean, target, null);
                }
            }

        }
        catch(AccessorException e)
        {
            target.reportError(null, e);
        }
    }

    public void serializeAttributes(Object bean, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        AttributeProperty aattributeproperty[] = attributeProperties;
        int i = aattributeproperty.length;
        for(int j = 0; j < i; j++)
        {
            AttributeProperty p = aattributeproperty[j];
            try
            {
                if(retainPropertyInfo)
                {
                    Property parentProperty = target.getCurrentProperty();
                    target.currentProperty.set(p);
                    p.serializeAttributes(bean, target);
                    target.currentProperty.set(parentProperty);
                } else
                {
                    p.serializeAttributes(bean, target);
                }
                if(p.attName.equals("http://www.w3.org/2001/XMLSchema-instance", "nil"))
                    isNilIncluded = true;
            }
            catch(AccessorException e)
            {
                target.reportError(null, e);
            }
        }

        try
        {
            if(inheritedAttWildcard != null)
            {
                Map map = (Map)inheritedAttWildcard.get(bean);
                target.attWildcardAsAttributes(map, null);
            }
        }
        catch(AccessorException e)
        {
            target.reportError(null, e);
        }
    }

    public void serializeURIs(Object bean, XMLSerializer target)
        throws SAXException
    {
        try
        {
            if(retainPropertyInfo)
            {
                Property parentProperty = target.getCurrentProperty();
                Property aproperty1[] = uriProperties;
                int j = aproperty1.length;
                for(int l = 0; l < j; l++)
                {
                    Property p = aproperty1[l];
                    target.currentProperty.set(p);
                    p.serializeURIs(bean, target);
                }

                target.currentProperty.set(parentProperty);
            } else
            {
                Property aproperty[] = uriProperties;
                int i = aproperty.length;
                for(int k = 0; k < i; k++)
                {
                    Property p = aproperty[k];
                    p.serializeURIs(bean, target);
                }

            }
            if(inheritedAttWildcard != null)
            {
                Map map = (Map)inheritedAttWildcard.get(bean);
                target.attWildcardAsURIs(map, null);
            }
        }
        catch(AccessorException e)
        {
            target.reportError(null, e);
        }
    }

    public Loader getLoader(JAXBContextImpl context, boolean typeSubstitutionCapable)
    {
        if(loader == null)
        {
            StructureLoader sl = new StructureLoader(this);
            loader = sl;
            if(ci.hasSubClasses())
                loaderWithTypeSubst = new XsiTypeLoader(this);
            else
                loaderWithTypeSubst = loader;
            sl.init(context, this, ci.getAttributeWildcard());
        }
        if(typeSubstitutionCapable)
            return loaderWithTypeSubst;
        else
            return loader;
    }

    public Transducer getTransducer()
    {
        return xducer;
    }

    public final Property properties[];
    private Property idProperty;
    private Loader loader;
    private Loader loaderWithTypeSubst;
    private RuntimeClassInfo ci;
    private final Accessor inheritedAttWildcard;
    private final Transducer xducer;
    public final ClassBeanInfoImpl superClazz;
    private final Accessor xmlLocatorField;
    private final Name tagName;
    private boolean retainPropertyInfo;
    private AttributeProperty attributeProperties[];
    private Property uriProperties[];
    private final Method factoryMethod;
    private static final AttributeProperty EMPTY_PROPERTIES[] = new AttributeProperty[0];
    private static final Logger logger = Util.getClassLogger();

}
