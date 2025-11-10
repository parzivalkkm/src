// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BridgeImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.TypeReference;
import com.sun.xml.bind.marshaller.SAX2DOMEx;
import com.sun.xml.bind.v2.runtime.output.SAXOutput;
import com.sun.xml.bind.v2.runtime.output.XMLStreamWriterOutput;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallerImpl;
import java.io.*;
import javax.xml.bind.*;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.*;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import org.w3c.dom.Node;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            InternalBridge, MarshallerImpl, StAXPostInitAction, DomPostInitAction, 
//            XMLSerializer, Name, JaxBeanInfo, JAXBContextImpl

final class BridgeImpl extends InternalBridge
{

    public BridgeImpl(JAXBContextImpl context, Name tagName, JaxBeanInfo bi, TypeReference typeRef)
    {
        super(context);
        this.tagName = tagName;
        this.bi = bi;
        this.typeRef = typeRef;
    }

    public void marshal(Marshaller _m, Object t, XMLStreamWriter output)
        throws JAXBException
    {
        MarshallerImpl m = (MarshallerImpl)_m;
        m.write(tagName, bi, t, XMLStreamWriterOutput.create(output, context, m.getEscapeHandler()), new StAXPostInitAction(output, m.serializer));
    }

    public void marshal(Marshaller _m, Object t, OutputStream output, NamespaceContext nsContext)
        throws JAXBException
    {
        MarshallerImpl m = (MarshallerImpl)_m;
        Runnable pia = null;
        if(nsContext != null)
            pia = new StAXPostInitAction(nsContext, m.serializer);
        m.write(tagName, bi, t, m.createWriter(output), pia);
    }

    public void marshal(Marshaller _m, Object t, Node output)
        throws JAXBException
    {
        MarshallerImpl m = (MarshallerImpl)_m;
        m.write(tagName, bi, t, new SAXOutput(new SAX2DOMEx(output)), new DomPostInitAction(output, m.serializer));
    }

    public void marshal(Marshaller _m, Object t, ContentHandler contentHandler)
        throws JAXBException
    {
        MarshallerImpl m = (MarshallerImpl)_m;
        m.write(tagName, bi, t, new SAXOutput(contentHandler), null);
    }

    public void marshal(Marshaller _m, Object t, Result result)
        throws JAXBException
    {
        MarshallerImpl m = (MarshallerImpl)_m;
        m.write(tagName, bi, t, m.createXmlOutput(result), m.createPostInitAction(result));
    }

    public Object unmarshal(Unmarshaller _u, XMLStreamReader in)
        throws JAXBException
    {
        UnmarshallerImpl u = (UnmarshallerImpl)_u;
        return ((JAXBElement)u.unmarshal0(in, bi)).getValue();
    }

    public Object unmarshal(Unmarshaller _u, Source in)
        throws JAXBException
    {
        UnmarshallerImpl u = (UnmarshallerImpl)_u;
        return ((JAXBElement)u.unmarshal0(in, bi)).getValue();
    }

    public Object unmarshal(Unmarshaller _u, InputStream in)
        throws JAXBException
    {
        UnmarshallerImpl u = (UnmarshallerImpl)_u;
        return ((JAXBElement)u.unmarshal0(in, bi)).getValue();
    }

    public Object unmarshal(Unmarshaller _u, Node n)
        throws JAXBException
    {
        UnmarshallerImpl u = (UnmarshallerImpl)_u;
        return ((JAXBElement)u.unmarshal0(n, bi)).getValue();
    }

    public TypeReference getTypeReference()
    {
        return typeRef;
    }

    public void marshal(Object value, XMLSerializer out)
        throws IOException, SAXException, XMLStreamException
    {
        out.startElement(tagName, null);
        if(value == null)
            out.writeXsiNilTrue();
        else
            out.childAsXsiType(value, null, bi, false);
        out.endElement();
    }

    private final Name tagName;
    private final JaxBeanInfo bi;
    private final TypeReference typeRef;
}
