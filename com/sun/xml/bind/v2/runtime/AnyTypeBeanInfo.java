// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnyTypeBeanInfo.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.v2.WellKnownNamespace;
import com.sun.xml.bind.v2.model.runtime.RuntimeTypeInfo;
import com.sun.xml.bind.v2.runtime.unmarshaller.DomLoader;
import com.sun.xml.bind.v2.runtime.unmarshaller.Loader;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallingContext;
import com.sun.xml.bind.v2.runtime.unmarshaller.XsiTypeLoader;
import java.io.IOException;
import javax.xml.bind.ValidationEvent;
import javax.xml.bind.annotation.W3CDomHandler;
import javax.xml.bind.helpers.ValidationEventImpl;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            JaxBeanInfo, AttributeAccessor, XMLSerializer, NamespaceContext2, 
//            Messages, JAXBContextImpl, Transducer

final class AnyTypeBeanInfo extends JaxBeanInfo
    implements AttributeAccessor
{

    public AnyTypeBeanInfo(JAXBContextImpl grammar, RuntimeTypeInfo anyTypeInfo)
    {
        super(grammar, anyTypeInfo, java/lang/Object, new QName("http://www.w3.org/2001/XMLSchema", "anyType"), false, true, false);
        nilIncluded = false;
    }

    public String getElementNamespaceURI(Object element)
    {
        throw new UnsupportedOperationException();
    }

    public String getElementLocalName(Object element)
    {
        throw new UnsupportedOperationException();
    }

    public Object createInstance(UnmarshallingContext context)
    {
        throw new UnsupportedOperationException();
    }

    public boolean reset(Object element, UnmarshallingContext context)
    {
        return false;
    }

    public String getId(Object element, XMLSerializer target)
    {
        return null;
    }

    public void serializeBody(Object element, XMLSerializer target)
        throws SAXException, IOException, XMLStreamException
    {
        NodeList childNodes = ((Element)element).getChildNodes();
        int len = childNodes.getLength();
        for(int i = 0; i < len; i++)
        {
            Node child = childNodes.item(i);
            switch(child.getNodeType())
            {
            case 3: // '\003'
            case 4: // '\004'
                target.text(child.getNodeValue(), null);
                break;

            case 1: // '\001'
                target.writeDom((Element)child, domHandler, null, null);
                break;
            }
        }

    }

    public void serializeAttributes(Object element, XMLSerializer target)
        throws SAXException
    {
        NamedNodeMap al = ((Element)element).getAttributes();
        int len = al.getLength();
        for(int i = 0; i < len; i++)
        {
            Attr a = (Attr)al.item(i);
            String uri = a.getNamespaceURI();
            if(uri == null)
                uri = "";
            String local = a.getLocalName();
            String name = a.getName();
            if(local == null)
                local = name;
            if(uri.equals("http://www.w3.org/2001/XMLSchema-instance") && "nil".equals(local))
                isNilIncluded = true;
            if(!name.startsWith("xmlns"))
                target.attribute(uri, local, a.getValue());
        }

    }

    public void serializeRoot(Object element, XMLSerializer target)
        throws SAXException
    {
        target.reportError(new ValidationEventImpl(1, Messages.UNABLE_TO_MARSHAL_NON_ELEMENT.format(new Object[] {
            element.getClass().getName()
        }), null, null));
    }

    public void serializeURIs(Object element, XMLSerializer target)
    {
        NamedNodeMap al = ((Element)element).getAttributes();
        int len = al.getLength();
        NamespaceContext2 context = target.getNamespaceContext();
        for(int i = 0; i < len; i++)
        {
            Attr a = (Attr)al.item(i);
            if("xmlns".equals(a.getPrefix()))
            {
                context.force(a.getValue(), a.getLocalName());
                continue;
            }
            if("xmlns".equals(a.getName()))
            {
                if(element instanceof Element)
                    context.declareNamespace(a.getValue(), null, false);
                else
                    context.force(a.getValue(), "");
                continue;
            }
            String nsUri = a.getNamespaceURI();
            if(nsUri != null && nsUri.length() > 0)
                context.declareNamespace(nsUri, a.getPrefix(), true);
        }

    }

    public Transducer getTransducer()
    {
        return null;
    }

    public Loader getLoader(JAXBContextImpl context, boolean typeSubstitutionCapable)
    {
        if(typeSubstitutionCapable)
            return substLoader;
        else
            return domLoader;
    }

    private boolean nilIncluded;
    private static final W3CDomHandler domHandler;
    private static final DomLoader domLoader;
    private final XsiTypeLoader substLoader = new XsiTypeLoader(this);

    static 
    {
        domHandler = new W3CDomHandler();
        domLoader = new DomLoader(domHandler);
    }
}
