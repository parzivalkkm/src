// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SingleReferenceNodeProperty.java

package com.sun.xml.bind.v2.runtime.property;

import com.sun.xml.bind.api.AccessorException;
import com.sun.xml.bind.v2.ClassFactory;
import com.sun.xml.bind.v2.model.core.PropertyKind;
import com.sun.xml.bind.v2.model.core.WildcardMode;
import com.sun.xml.bind.v2.model.runtime.RuntimeElement;
import com.sun.xml.bind.v2.model.runtime.RuntimeReferencePropertyInfo;
import com.sun.xml.bind.v2.runtime.*;
import com.sun.xml.bind.v2.runtime.reflect.Accessor;
import com.sun.xml.bind.v2.runtime.unmarshaller.ChildLoader;
import com.sun.xml.bind.v2.runtime.unmarshaller.WildcardLoader;
import com.sun.xml.bind.v2.util.QNameMap;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Set;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.annotation.DomHandler;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime.property:
//            PropertyImpl, UnmarshallerChain

final class SingleReferenceNodeProperty extends PropertyImpl
{

    public SingleReferenceNodeProperty(JAXBContextImpl context, RuntimeReferencePropertyInfo prop)
    {
        super(context, prop);
        acc = prop.getAccessor().optimize(context);
        RuntimeElement e;
        for(Iterator iterator = prop.getElements().iterator(); iterator.hasNext(); expectedElements.put(e.getElementName(), context.getOrCreate(e)))
            e = (RuntimeElement)iterator.next();

        if(prop.getWildcard() != null)
        {
            domHandler = (DomHandler)ClassFactory.create((Class)prop.getDOMHandler());
            wcMode = prop.getWildcard();
        } else
        {
            domHandler = null;
            wcMode = null;
        }
    }

    public void reset(Object bean)
        throws AccessorException
    {
        acc.set(bean, null);
    }

    public String getIdValue(Object beanT)
    {
        return null;
    }

    public void serializeBody(Object o, XMLSerializer w, Object outerPeer)
        throws SAXException, AccessorException, IOException, XMLStreamException
    {
        Object v = acc.get(o);
        if(v != null)
            try
            {
                JaxBeanInfo bi = w.grammar.getBeanInfo(v, true);
                if(bi.jaxbType == java/lang/Object && domHandler != null)
                    w.writeDom(v, domHandler, o, fieldName);
                else
                    bi.serializeRoot(v, w);
            }
            catch(JAXBException e)
            {
                w.reportError(fieldName, e);
            }
    }

    public void buildChildElementUnmarshallers(UnmarshallerChain chain, QNameMap handlers)
    {
        com.sun.xml.bind.v2.util.QNameMap.Entry n;
        for(Iterator iterator = expectedElements.entrySet().iterator(); iterator.hasNext(); handlers.put(n.nsUri, n.localName, new ChildLoader(((JaxBeanInfo)n.getValue()).getLoader(chain.context, true), acc)))
            n = (com.sun.xml.bind.v2.util.QNameMap.Entry)iterator.next();

        if(domHandler != null)
            handlers.put(CATCH_ALL, new ChildLoader(new WildcardLoader(domHandler, wcMode), acc));
    }

    public PropertyKind getKind()
    {
        return PropertyKind.REFERENCE;
    }

    public Accessor getElementPropertyAccessor(String nsUri, String localName)
    {
        JaxBeanInfo bi = (JaxBeanInfo)expectedElements.get(nsUri, localName);
        if(bi != null)
        {
            if(bi instanceof ElementBeanInfoImpl)
            {
                ElementBeanInfoImpl ebi = (ElementBeanInfoImpl)bi;
                return new Accessor(ebi) {

                    public Object get(Object bean)
                        throws AccessorException
                    {
                        Object r = acc.get(bean);
                        if(r instanceof JAXBElement)
                            return ((JAXBElement)r).getValue();
                        else
                            return r;
                    }

                    public void set(Object bean, Object value)
                        throws AccessorException
                    {
                        if(value != null)
                            try
                            {
                                value = ebi.createInstanceFromValue(value);
                            }
                            catch(IllegalAccessException e)
                            {
                                throw new AccessorException(e);
                            }
                            catch(InvocationTargetException e)
                            {
                                throw new AccessorException(e);
                            }
                            catch(InstantiationException e)
                            {
                                throw new AccessorException(e);
                            }
                        acc.set(bean, value);
                    }

                    final ElementBeanInfoImpl val$ebi;
                    final SingleReferenceNodeProperty this$0;

            
            {
                this.this$0 = SingleReferenceNodeProperty.this;
                ebi = elementbeaninfoimpl;
                super(valueType);
            }
                }
;
            } else
            {
                return acc;
            }
        } else
        {
            return null;
        }
    }

    private final Accessor acc;
    private final QNameMap expectedElements = new QNameMap();
    private final DomHandler domHandler;
    private final WildcardMode wcMode;

}
