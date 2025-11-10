// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompositeStructureBeanInfo.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.CompositeStructure;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.helpers.ValidationEventImpl;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            JaxBeanInfo, InternalBridge, Messages, XMLSerializer, 
//            JAXBContextImpl, Transducer

public class CompositeStructureBeanInfo extends JaxBeanInfo
{

    public CompositeStructureBeanInfo(JAXBContextImpl context)
    {
        super(context, null, com/sun/xml/bind/api/CompositeStructure, false, true, false);
    }

    public String getElementNamespaceURI(CompositeStructure o)
    {
        throw new UnsupportedOperationException();
    }

    public String getElementLocalName(CompositeStructure o)
    {
        throw new UnsupportedOperationException();
    }

    public CompositeStructure createInstance(UnmarshallingContext context)
        throws IllegalAccessException, InvocationTargetException, InstantiationException, SAXException
    {
        throw new UnsupportedOperationException();
    }

    public boolean reset(CompositeStructure o, UnmarshallingContext context)
        throws SAXException
    {
        throw new UnsupportedOperationException();
    }

    public String getId(CompositeStructure o, XMLSerializer target)
        throws SAXException
    {
        return null;
    }

    public Loader getLoader(JAXBContextImpl context, boolean typeSubstitutionCapable)
    {
        throw new UnsupportedOperationException();
    }

    public void serializeRoot(CompositeStructure o, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        target.reportError(new ValidationEventImpl(1, Messages.UNABLE_TO_MARSHAL_NON_ELEMENT.format(new Object[] {
            o.getClass().getName()
        }), null, null));
    }

    public void serializeURIs(CompositeStructure compositestructure, XMLSerializer xmlserializer)
        throws SAXException
    {
    }

    public void serializeAttributes(CompositeStructure compositestructure, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException
    {
    }

    public void serializeBody(CompositeStructure o, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        int len = o.bridges.length;
        for(int i = 0; i < len; i++)
        {
            Object value = o.values[i];
            InternalBridge bi = (InternalBridge)o.bridges[i];
            bi.marshal(value, target);
        }

    }

    public Transducer getTransducer()
    {
        return null;
    }

    public volatile void serializeURIs(Object obj, XMLSerializer xmlserializer)
        throws SAXException
    {
        serializeURIs((CompositeStructure)obj, xmlserializer);
    }

    public volatile void serializeRoot(Object obj, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException
    {
        serializeRoot((CompositeStructure)obj, xmlserializer);
    }

    public volatile void serializeAttributes(Object obj, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException
    {
        serializeAttributes((CompositeStructure)obj, xmlserializer);
    }

    public volatile void serializeBody(Object obj, XMLSerializer xmlserializer)
        throws SAXException, IOException, XMLStreamException
    {
        serializeBody((CompositeStructure)obj, xmlserializer);
    }

    public volatile String getId(Object obj, XMLSerializer xmlserializer)
        throws SAXException
    {
        return getId((CompositeStructure)obj, xmlserializer);
    }

    public volatile boolean reset(Object obj, UnmarshallingContext unmarshallingcontext)
        throws SAXException
    {
        return reset((CompositeStructure)obj, unmarshallingcontext);
    }

    public volatile Object createInstance(UnmarshallingContext unmarshallingcontext)
        throws IllegalAccessException, InvocationTargetException, InstantiationException, SAXException
    {
        return createInstance(unmarshallingcontext);
    }

    public volatile String getElementLocalName(Object obj)
    {
        return getElementLocalName((CompositeStructure)obj);
    }

    public volatile String getElementNamespaceURI(Object obj)
    {
        return getElementNamespaceURI((CompositeStructure)obj);
    }
}
