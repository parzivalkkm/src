// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElementBeanInfoImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.nav.Navigator;
import com.sun.xml.bind.v2.model.runtime.*;
import com.sun.xml.bind.v2.runtime.property.Property;
import com.sun.xml.bind.v2.runtime.property.PropertyFactory;
import com.sun.xml.bind.v2.runtime.property.UnmarshallerChain;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.unmarshaller.ChildLoader;
import com.sun.xml.bind.v2.runtime.unmarshaller.Discarder;
import com.sun.xml.bind.v2.runtime.unmarshaller.Intercepter;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.TagName;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            JaxBeanInfo, JAXBContextImpl, Utils, XMLSerializer, 
//            Transducer

public final class ElementBeanInfoImpl extends JaxBeanInfo
{
    private final class IntercepterLoader extends Loader
        implements Intercepter
    {

        public final void startElement(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, TagName ea)
            throws SAXException
        {
            state.setLoader(core);
            state.setIntercepter(this);
            UnmarshallingContext context = state.getContext();
            Object child = context.getOuterPeer();
            if(child != null && jaxbType != child.getClass())
                child = null;
            if(child != null)
                reset((JAXBElement)child, context);
            if(child == null)
                child = context.createInstance(ElementBeanInfoImpl.this);
            fireBeforeUnmarshal(ElementBeanInfoImpl.this, child, state);
            context.recordOuterPeer(child);
            com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State p = state.getPrev();
            p.setBackup(p.getTarget());
            p.setTarget(child);
            core.startElement(state, ea);
        }

        public Object intercept(com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext.State state, Object o)
            throws SAXException
        {
            JAXBElement e = (JAXBElement)state.getTarget();
            state.setTarget(state.getBackup());
            state.setBackup(null);
            if(state.isNil())
            {
                e.setNil(true);
                state.setNil(false);
            }
            if(o != null)
                e.setValue(o);
            fireAfterUnmarshal(ElementBeanInfoImpl.this, e, state);
            return e;
        }

        private final Loader core;
        final ElementBeanInfoImpl this$0;

        public IntercepterLoader(Loader core)
        {
            this$0 = ElementBeanInfoImpl.this;
            super();
            this.core = core;
        }
    }


    ElementBeanInfoImpl(JAXBContextImpl grammar, RuntimeElementInfo rei)
    {
        super(grammar, rei, rei.getType(), true, false, true);
        property = PropertyFactory.create(grammar, rei.getProperty());
        tagName = rei.getElementName();
        expectedType = (Class)Utils.REFLECTION_NAVIGATOR.erasure(rei.getContentInMemoryType());
        scope = ((Class) (rei.getScope() != null ? (Class)rei.getScope().getClazz() : javax/xml/bind/JAXBElement$GlobalScope));
        Class type = (Class)Utils.REFLECTION_NAVIGATOR.erasure(rei.getType());
        if(type == javax/xml/bind/JAXBElement)
            constructor = null;
        else
            try
            {
                constructor = type.getConstructor(new Class[] {
                    expectedType
                });
            }
            catch(NoSuchMethodException e)
            {
                NoSuchMethodError x = new NoSuchMethodError((new StringBuilder()).append("Failed to find the constructor for ").append(type).append(" with ").append(expectedType).toString());
                x.initCause(e);
                throw x;
            }
    }

    protected ElementBeanInfoImpl(final JAXBContextImpl grammar)
    {
        super(grammar, null, javax/xml/bind/JAXBElement, true, false, true);
        tagName = null;
        expectedType = null;
        scope = null;
        constructor = null;
        property = new Property() {

            public void reset(JAXBElement o)
            {
                throw new UnsupportedOperationException();
            }

            public void serializeBody(JAXBElement e, XMLSerializer target, Object outerPeer)
                throws SAXException, IOException, XMLStreamException
            {
                Class scope = e.getScope();
                if(e.isGlobalScope())
                    scope = null;
                QName n = e.getName();
                ElementBeanInfoImpl bi = grammar.getElement(scope, n);
                if(bi == null)
                {
                    JaxBeanInfo tbi;
                    try
                    {
                        tbi = grammar.getBeanInfo(e.getDeclaredType(), true);
                    }
                    catch(JAXBException x)
                    {
                        target.reportError(null, x);
                        return;
                    }
                    Object value = e.getValue();
                    target.startElement(n.getNamespaceURI(), n.getLocalPart(), n.getPrefix(), null);
                    if(value == null)
                        target.writeXsiNilTrue();
                    else
                        target.childAsXsiType(value, "value", tbi, false);
                    target.endElement();
                } else
                {
                    try
                    {
                        bi.property.serializeBody(e, target, e);
                    }
                    catch(AccessorException x)
                    {
                        target.reportError(null, x);
                    }
                }
            }

            public void serializeURIs(JAXBElement jaxbelement, XMLSerializer xmlserializer)
            {
            }

            public boolean hasSerializeURIAction()
            {
                return false;
            }

            public String getIdValue(JAXBElement o)
            {
                return null;
            }

            public PropertyKind getKind()
            {
                return PropertyKind.ELEMENT;
            }

            public void buildChildElementUnmarshallers(UnmarshallerChain unmarshallerchain, QNameMap qnamemap)
            {
            }

            public Accessor getElementPropertyAccessor(String nsUri, String localName)
            {
                throw new UnsupportedOperationException();
            }

            public void wrapUp()
            {
            }

            public RuntimePropertyInfo getInfo()
            {
                return property.getInfo();
            }

            public boolean isHiddenByOverride()
            {
                return false;
            }

            public void setHiddenByOverride(boolean hidden)
            {
                throw new UnsupportedOperationException("Not supported on jaxbelements.");
            }

            public String getFieldName()
            {
                return null;
            }

            public volatile String getIdValue(Object obj)
                throws AccessorException, SAXException
            {
                return getIdValue((JAXBElement)obj);
            }

            public volatile void serializeURIs(Object obj, XMLSerializer xmlserializer)
                throws SAXException, AccessorException
            {
                serializeURIs((JAXBElement)obj, xmlserializer);
            }

            public volatile void serializeBody(Object obj, XMLSerializer xmlserializer, Object obj1)
                throws SAXException, AccessorException, IOException, XMLStreamException
            {
                serializeBody((JAXBElement)obj, xmlserializer, obj1);
            }

            public volatile void reset(Object obj)
                throws AccessorException
            {
                reset((JAXBElement)obj);
            }

            final JAXBContextImpl val$grammar;
            final ElementBeanInfoImpl this$0;

            
            {
                this.this$0 = ElementBeanInfoImpl.this;
                grammar = jaxbcontextimpl;
                super();
            }
        }
;
    }

    public String getElementNamespaceURI(JAXBElement e)
    {
        return e.getName().getNamespaceURI();
    }

    public String getElementLocalName(JAXBElement e)
    {
        return e.getName().getLocalPart();
    }

    public Loader getLoader(JAXBContextImpl context, boolean typeSubstitutionCapable)
    {
        if(loader == null)
        {
            UnmarshallerChain c = new UnmarshallerChain(context);
            QNameMap result = new QNameMap();
            property.buildChildElementUnmarshallers(c, result);
            if(result.size() == 1)
                loader = new IntercepterLoader(((ChildLoader)result.getOne().getValue()).loader);
            else
                loader = Discarder.INSTANCE;
        }
        return loader;
    }

    public final JAXBElement createInstance(UnmarshallingContext context)
        throws IllegalAccessException, InvocationTargetException, InstantiationException
    {
        return createInstanceFromValue(null);
    }

    public final JAXBElement createInstanceFromValue(Object o)
        throws IllegalAccessException, InvocationTargetException, InstantiationException
    {
        if(constructor == null)
            return new JAXBElement(tagName, expectedType, scope, o);
        else
            return (JAXBElement)constructor.newInstance(new Object[] {
                o
            });
    }

    public boolean reset(JAXBElement e, UnmarshallingContext context)
    {
        e.setValue(null);
        return true;
    }

    public String getId(JAXBElement e, XMLSerializer target)
    {
        Object o = e.getValue();
        if(o instanceof String)
            return (String)o;
        else
            return null;
    }

    public void serializeBody(JAXBElement element, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        try
        {
            property.serializeBody(element, target, null);
        }
        catch(AccessorException x)
        {
            target.reportError(null, x);
        }
    }

    public void serializeRoot(JAXBElement e, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        serializeBody(e, target);
    }

    public void serializeAttributes(JAXBElement jaxbelement, XMLSerializer xmlserializer)
    {
    }

    public void serializeURIs(JAXBElement jaxbelement, XMLSerializer xmlserializer)
    {
    }

    public final Transducer getTransducer()
    {
        return null;
    }

    public void wrapUp()
    {
        super.wrapUp();
        property.wrapUp();
    }

    public void link(JAXBContextImpl grammar)
    {
        super.link(grammar);
        getLoader(grammar, true);
    }

    public volatile void serializeURIs(Object obj, XMLSerializer xmlserializer)
        throws SAXException
    {
        serializeURIs((JAXBElement)obj, xmlserializer);
    }

    public volatile void serializeRoot(Object obj, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException
    {
        serializeRoot((JAXBElement)obj, xmlserializer);
    }

    public volatile void serializeAttributes(Object obj, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException
    {
        serializeAttributes((JAXBElement)obj, xmlserializer);
    }

    public volatile void serializeBody(Object obj, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException
    {
        serializeBody((JAXBElement)obj, xmlserializer);
    }

    public volatile String getId(Object obj, XMLSerializer xmlserializer)
        throws SAXException
    {
        return getId((JAXBElement)obj, xmlserializer);
    }

    public volatile boolean reset(Object obj, UnmarshallingContext unmarshallingcontext)
        throws SAXException
    {
        return reset((JAXBElement)obj, unmarshallingcontext);
    }

    public volatile Object createInstance(UnmarshallingContext unmarshallingcontext)
        throws IllegalAccessException, InvocationTargetException, InstantiationException, SAXException
    {
        return createInstance(unmarshallingcontext);
    }

    public volatile String getElementLocalName(Object obj)
    {
        return getElementLocalName((JAXBElement)obj);
    }

    public volatile String getElementNamespaceURI(Object obj)
    {
        return getElementNamespaceURI((JAXBElement)obj);
    }

    private Loader loader;
    private final Property property;
    private final QName tagName;
    public final Class expectedType;
    private final Class scope;
    private final Constructor constructor;

}
